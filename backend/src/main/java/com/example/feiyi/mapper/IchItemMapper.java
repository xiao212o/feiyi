package com.example.feiyi.mapper;

import com.example.feiyi.entity.IchItem;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;

@Mapper
public interface IchItemMapper {
    List<IchItem> findAll();
    IchItem findById(Long id);
    void insert(IchItem ichItem);
    void update(IchItem ichItem);
    void delete(Long id);
}