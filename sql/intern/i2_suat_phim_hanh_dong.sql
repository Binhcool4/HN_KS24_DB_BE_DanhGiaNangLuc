-- I2. Suất chiếu phim hành động từ 04/12 đến 06/12 (xem đề). Viết MỘT câu SELECT bên dưới, kết thúc bằng dấu ;
select s.id, s.movie_id, s.show_time, m.title, m.age_limit, m.genre
from showtimes s
join movies m on s.movie_id = m.id
where m.genre = 'Action'
  and s.show_time >= '2026-12-04 00:00:00'
  and s.show_time < '2026-12-06 00:00:00'
order by s.show_time asc;