delete from sys_user where username in ('admin', 'user1');

insert into sys_user (username, password, nickname, role, create_time, update_time)
values ('admin', '$2a$10$PAxmfvPzRMrXqwzfQkBb6.6Jp4lFiAP5fao14rnFoHk9pzoelwQnu', '管理员', 'ADMIN', now(), now()),
       ('user1', '$2a$10$PAxmfvPzRMrXqwzfQkBb6.6Jp4lFiAP5fao14rnFoHk9pzoelwQnu', '普通用户', 'USER', now(), now());
-- 上面两个用户的原始密码都是: 123456

insert into ich_item (name, category_id, region_id, level, thumbnail_url, video_url, brief, detail, inheritor, view_count, create_time, update_time)
values ('粤剧', 1, 1, '国家级', '', '', '粤剧是广东地区传统戏剧形式之一。', '粤剧起源于岭南地区...', '某某传承人', 0, now(), now()),
       ('潮汕英歌舞', 2, 2, '省级', '', '', '英歌舞是潮汕地区极具特色的民间舞蹈。', '英歌舞历史悠久...', '某某传承人', 0, now(), now());