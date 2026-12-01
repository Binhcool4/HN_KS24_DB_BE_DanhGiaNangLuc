-- I3. Vé đã xác nhận của các suất ngày 05/12/2026 (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
SELECT b.id, b.showtime_id, b.seat_number, b.status, s.show_time, m.title
FROM bookings b
JOIN showtimes s ON b.showtime_id = s.id
JOIN movies m ON s.movie_id = m.id
WHERE s.show_time >= '2026-12-05 00:00:00'
  AND s.show_time < '2026-12-06 00:00:00'
  AND b.status = 'CONFIRMED'
ORDER BY s.show_time ASC, b.seat_number ASC;