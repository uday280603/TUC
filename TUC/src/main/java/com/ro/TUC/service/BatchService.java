package com.ro.TUC.service;

import com.ro.TUC.model.Batch;
import java.util.List;


public interface BatchService {
    List<Batch> findAll();
    Batch save(Batch batch);
    Batch findById(Long id);
    void deleteById(Long id);
}