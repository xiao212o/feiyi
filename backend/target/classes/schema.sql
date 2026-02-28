create table if not exists sys_user
(
    id           bigint primary key auto_increment,
    username     varchar(50)  not null unique,
    password     varchar(100) not null,
    nickname     varchar(50),
    role         varchar(20)  not null,
    create_time  datetime,
    update_time  datetime
);

create table if not exists ich_item
(
    id             bigint primary key auto_increment,
    name           varchar(100) not null,
    category_id    bigint       not null,
    region_id      bigint       not null,
    level          varchar(20)  not null,
    thumbnail_url  varchar(255),
    video_url      varchar(255),
    brief          text,
    detail         text,
    inheritor      varchar(100),
    view_count     int          default 0,
    create_time    datetime,
    update_time    datetime
);