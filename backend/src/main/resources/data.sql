INSERT INTO attractions (id, name, description, category, city, score, kid_friendly, senior_friendly)
VALUES
  (1, '上海迪士尼', '亲子娱乐主题乐园', '乐园', '上海', 4.8, true, false),
  (2, '西湖', '经典自然风景区', '自然风光', '杭州', 4.7, true, true),
  (3, '故宫', '历史文化地标', '人文历史', '北京', 4.9, false, true),
  (4, '长隆海洋王国', '适合家庭出游', '乐园', '珠海', 4.6, true, false);

INSERT INTO ratings (id, user_id, attraction_id, score)
VALUES
  (1, 1, 1, 5.0),
  (2, 1, 2, 4.0),
  (3, 2, 2, 5.0),
  (4, 2, 3, 4.5),
  (5, 3, 1, 4.0),
  (6, 3, 4, 4.5);
