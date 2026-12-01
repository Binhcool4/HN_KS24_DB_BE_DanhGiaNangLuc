-- F3. Phòng có nhiều suất chiếu (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
SELECT r.id AS room_id, r.name AS room_name, COUNT(s.id) AS showtime_count
FROM rooms r
JOIN showtimes s ON r.id = s.room_id
GROUP BY r.id, r.name
HAVING COUNT(s.id) > 1
ORDER BY showtime_count DESC;