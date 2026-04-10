package org.acme.service;

import jakarta.enterprise.context.ApplicationScoped;
import org.acme.model.Spesa;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

@ApplicationScoped
public class SpesaService {

    private final List<Spesa> spese = Collections.synchronizedList(new ArrayList<>());
    private final AtomicLong idGenerator = new AtomicLong(1);

    public List<Spesa> getAllSpese() {
        return new ArrayList<>(spese);
    }

    public Optional<Spesa> getSpesaById(Long id) {
        synchronized (spese) {
            return spese.stream().filter(s -> s.getId().equals(id)).findFirst();
        }
    }

    public Spesa addSpesa(Spesa spesa) {
        if (spesa.getId() == null) {
            spesa.setId(idGenerator.getAndIncrement());
        } else if (spesa.getId() >= idGenerator.get()) {
            idGenerator.set(spesa.getId() + 1);
        }
        
        // assicuriamoci che l'importo non sia null prima di salvare
        if (spesa.getImporto() == null) {
            spesa.setImporto(BigDecimal.ZERO);
        }

        spese.add(spesa);
        return spesa;
    }

    public boolean deleteSpesa(Long id) {
        return spese.removeIf(s -> s.getId().equals(id));
    }

    public BigDecimal getTotal() {
        synchronized (spese) {
            return spese.stream()
                    .map(Spesa::getImporto)
                    .filter(importo -> importo != null)
                    .reduce(BigDecimal.ZERO, BigDecimal::add);
        }
    }
}
