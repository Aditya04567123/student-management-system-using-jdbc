create database student_management;
use student_management;
create table students (id int primary key auto_increment,name varchar(100),age int,course varchar(100),marks double);
insert into students (name, age, course, marks)
values ('Aditya', 22, 'Computer Science', 85.5),('Rahul', 21, 'IT', 78.0),('Sneha', 23, 'Electronics', 88.2);
sELECT * fROM students;
update students set marks = 90
where id = 1;
delete from students
where id = 2;
select * from students
where name like '%Adi%';
select * from students
where marks > 80;
select count(*) from students;

