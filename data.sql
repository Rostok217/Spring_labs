INSERT INTO study_group(name) SELECT 'ІА-43' WHERE NOT EXISTS (SELECT 1 FROM seed_marker);
INSERT INTO study_group(name) SELECT 'ІМ-44' WHERE NOT EXISTS (SELECT 1 FROM seed_marker);
INSERT INTO study_group(name) SELECT 'ІС-41' WHERE NOT EXISTS (SELECT 1 FROM seed_marker);
INSERT INTO student(first_name,last_name,group_id) SELECT 'Ростислав','Плисюк',id FROM study_group WHERE name='ІА-43' AND NOT EXISTS (SELECT 1 FROM seed_marker);
INSERT INTO student(first_name,last_name,group_id) SELECT 'Дарія','Тетерук',id FROM study_group WHERE name='ІМ-44' AND NOT EXISTS (SELECT 1 FROM seed_marker);
INSERT INTO student(first_name,last_name,group_id) SELECT 'Анна','Стяглюк',id FROM study_group WHERE name='ІС-41' AND NOT EXISTS (SELECT 1 FROM seed_marker);
MERGE INTO seed_marker KEY(id) VALUES (1);
