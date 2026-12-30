# Write your MySQL query statement below
select c.name as customers from customers c
left join orders o 
    on c.id = o.customerId
where o.id is null;

-- SELECT c.name AS Customers
-- FROM Customers c
-- LEFT JOIN Orders o
--     ON c.id = o.customerId
-- WHERE o.id IS NULL;