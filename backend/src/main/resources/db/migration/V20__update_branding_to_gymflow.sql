-- Update default gym and admin user branding to GymFlow
UPDATE gyms
SET name = 'GymFlow'
WHERE name = 'Legion Asd';

UPDATE staff_users
SET first_name = 'GymFlow'
WHERE first_name = 'Legion';
