package com.example.feiyi.entity;

import lombok.Data;
import java.util.Date;

@Data
public class IchItem {
    private Long id;
    private String name;
    private Long categoryId;
    private Long regionId;
    private String level;
    private String thumbnailUrl;
    private String videoUrl;
    private String brief;
    private String detail;
    private String inheritor;
    private Integer viewCount;
    private Date createTime;
    private Date updateTime;
}