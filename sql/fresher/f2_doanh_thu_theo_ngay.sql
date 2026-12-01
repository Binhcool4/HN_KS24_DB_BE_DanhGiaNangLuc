-- F2. Doanh thu theo ngày chiếu (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
SELECT DATE(s.show_time) AS show_date, SUM(b.price) AS total_revenue
FROM bookings b
JOIN showtimes s ON b.showtime_id = s.id
WHERE b.status = 'CONFIRMED'
GROUP BY DATE(s.show_time)
ORDER BY show_date ASC;
