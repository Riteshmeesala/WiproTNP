CREATE TABLE employee (
    employee_id INTEGER PRIMARY KEY,
    first_name VARCHAR(30),
    last_name VARCHAR(30),
    email VARCHAR(50),
    hire_date DATE,
    job_id VARCHAR(20),
    salary NUMERIC(10,2)
);
INSERT INTO employee
(employee_id, first_name, last_name, email, hire_date, job_id, salary)
VALUES
(101, 'Steven', 'King', 'SKING', '2020-06-17', 'AD_PRES', 24000),
(102, 'Neena', 'Kochhar', 'NKOCHHAR', '2021-09-21', 'AD_VP', 17000),
(103, 'Lex', 'De Haan', 'LDEHAAN', '2022-01-13', 'AD_VP', 17000);
select * from employee;
 SELECT current_user;
-----------------------------------------------------
 *select statement*

 CREATE TABLE departments (
    department_id INT PRIMARY KEY,
    department_name VARCHAR(50),
    manager_id INT,
    location_id INT
);


INSERT INTO departments
VALUES
(10,'Administration',200,1700),
(20,'Marketing',201,1800),
(30,'IT',202,1700),
(40,'Finance',203,1600);


SELECT * FROM departments;


SELECT employee_id,
       last_name,
       job_id,
       hire_date AS STARTDATE
FROM employee;


SELECT DISTINCT job_id
FROM employee;


SELECT employee_id AS "Emp #",
       last_name AS "Employee",
       job_id AS "Job",
       hire_date AS "Hire Date"
FROM employee;