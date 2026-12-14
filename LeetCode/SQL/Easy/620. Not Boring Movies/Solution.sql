# Write your MySQL query statement below
SELECT * FROM Cinema
WHERE id % 2 <> 0.00 AND description != 'boring'
ORDER BY Id DESC;