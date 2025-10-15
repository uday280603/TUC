package com.ro.TUC.service.impl;

import com.ro.TUC.Repositories.BatchRepository;
import com.ro.TUC.model.Batch;
import com.ro.TUC.service.BatchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BatchServiceImpl implements BatchService {
    @Autowired
    private BatchRepository batchRepository;

    public List<Batch> findAll() { return batchRepository.findAll(); }
    public Batch save(Batch b) { return batchRepository.save(b); }
    public Batch findById(Long id){
        return batchRepository.findById(id).orElse(null);
    }
    public void deleteById(Long id){ batchRepository.deleteById(id); }
}