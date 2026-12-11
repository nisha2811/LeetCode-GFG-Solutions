# Write your MySQL query statement below
select s.name from salesperson s
where s.sales_id not in(
    select s1.sales_id from salesperson s1
    join orders o on s1.sales_id = o.sales_id
    join company c on o.com_id = c.com_id 
    where c.name = "RED"
);