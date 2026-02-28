package com.example.feiyi.service;

import com.example.feiyi.entity.IchItem;
import com.example.feiyi.mapper.IchItemMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class IchItemService {
    @Autowired
    private IchItemMapper ichItemMapper;
    
    public List<IchItem> findAll() {
        return ichItemMapper.findAll();
    }
    
    public IchItem findById(Long id) {
        return ichItemMapper.findById(id);
    }
    
    public void save(IchItem ichItem) {
        if (ichItem.getId() == null) {
            ichItemMapper.insert(ichItem);
        } else {
            ichItemMapper.update(ichItem);
        }
    }
    
    public void delete(Long id) {
        ichItemMapper.delete(id);
    }
}