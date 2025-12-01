--- virtusa database

use Virtusa;

--- Employ table

Create Table Employ
(
   Empno INT Primary Key,
   empname varchar(30) NOT NULL,
   Gender ENUM('MALE','FEMALE'),
   Dept varchar(30),
   Desig varchar(30),
   Basic Numeric(9,2)
);
alter table Employ rename column Name To empname;
DESC Employ;

select * from Employ;

Insert into Employ(Empno,Name,Gender,Dept,Desig,Basic)
values(1,'Lokesh','MALE','Java','Expert',88323),
(2,'Shaili','FEMALE','Sql','Dba',88653),
(3,'SaiKarthik','MALE','Java','Manager',99999),
(4,'Junaid','MALE','Sql','Expert',98323),
(5,'Indu','FEMALE','Java','Expert',88222),(6,'Meghana','FEMALE','Java','Expert',99899);

select * from Employ;

--- Agent table

use Virtusa;

Create Table Agent( agent_id INT primary key, 
agent_name varchar(30), 
city varchar(30), 
gender ENUM('MALE','FEMALE'), 
martial_status INT, 
premium Numeric(9,2)
); 

Insert into Agent (agent_id, agent_name, city, gender, martial_status, premium) values (1, 'Aman', 'Delhi', 'MALE', 0,56654.44),
 (2, 'Sougata', 'Kolkata', 'MALE', 1,56643.33),
 (3, 'Sarbani', 'Kolkata', 'FEMALE', 0,66433.55), 
 (4, 'Chandana', 'Hyderabad', 'FEMALE', 0,66334.44);
 
 desc Agent;
 
 drop table Agent;
 
 
 --- Login table
 
 create table login
(
   userName varchar(30) primary key,
   passCode varchar(30)
);

Insert into login(UserName,PassCode) 
values('Meghana','Lingam'),('Gopal','Lingam'),
('Anusri','Kamidri'),('Akshitha','Merugu'),('Lokesh','Punwani'),('Junaid','Islam'),('Shaili','Sunku');


select count(*) cnt from login
where userName='Meghana' AND passCode='Lingam';