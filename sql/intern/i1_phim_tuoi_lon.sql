SELECT title, age_rating, duration_min
FROM movies
WHERE age_rating IN ('T16', 'T18')
ORDER BY CASE age_rating WHEN 'T18' THEN 2 WHEN 'T16' THEN 1 END DESC, title ASC;