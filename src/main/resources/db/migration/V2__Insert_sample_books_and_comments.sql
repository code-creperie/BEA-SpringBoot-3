-- Populate the 'books' table with modern software engineering and AI books.
-- IDs are assumed to be auto-incrementing starting from 1.
INSERT INTO books (name, description)
VALUES
  ('Modern Web Engineering with Spring Boot: Build Robust Java-Based Web Applications Using MVC Architecture and Engineering Principles', 'This book written by Raúl Mazo and Gabriel Camargo guides developers on building robust, Java-based web applications with the Spring Boot framework. You will learn to engineer solutions that are scalable, maintainable, and won''t wake you up with a server alert at 3 AM.'), -- Assumes ID 1
  ('Mastering Web Architecture with Laravel: Professional Development with MVC Patterns and Modern Engineering Principles', 'This book written by Raúl Mazo and Gabriel Camargo details how to master web architecture for professional development using the Laravel framework. It''s your chance to build applications with the elegance Laravel promises, backed by the solid engineering that prevents them from becoming a beautiful mess.'), -- Assumes ID 2
  ('Engineering Modern Web Apps with Next.js: Full-Stack Architecture with Modern Patterns and Engineering Principles for React Developers', 'This book written by Raúl Mazo and Gabriel Camargo serves as a guide for React developers on engineering full-stack web applications with Next.js. Now you will be able to build powerful full-stack apps without getting lost in a jungle of configuration files!'), -- Assumes ID 3
  ('Inteligencia Artificial Simbólica: De la Lógica al Razonamiento Automatizado', 'This book written in Spanish by Raúl Mazo traces the path of symbolic AI, from its foundations in formal logic to the development of automated reasoning systems. It’s a comprehensive guide to building intelligent agents that actually understand the rules before they play the game.'); -- Assumes ID 4

-- Sample comments for the technical books
INSERT INTO comments (author, comment_text, book_id)
VALUES
  ('JavaDevPro', 'Finally, a practical guide to Spring Boot that respects engineering principles. A must-read!', 1),
  ('CodeNinja', 'Helped me solve a major scalability issue in my project. Highly recommended.', 1),
  ('NewbieCoder', 'A bit dense for beginners, but incredibly valuable.', 1),
  ('PHPGuru', 'Captures the essence of Laravel development. The section on MVC patterns is gold.', 2),
  ('WebAppArchitect', 'This isn''t just about code, it''s about building sustainable applications. Great book!', 2),
  ('ArtisanFan', 'I thought I knew Laravel, but this book taught me so much more.', 2),
  ('ReactFanatic', 'The perfect bridge from React to full-stack Next.js. Clear and concise.', 3),
  ('FrontEndWizard', 'No more configuration nightmares! This book streamlines the whole process.', 3),
  ('JS_Explorer', 'Great insights into modern architecture for React developers.', 3),
  ('LogicMaster', 'Un excelente recorrido por la historia y la práctica de la IA simbólica. Muy completo.', 4),
  ('AI_Researcher', 'A refreshing look at non-ML AI!', 4),
  ('CognitiveSci', 'It''s a challenging read, but it fundamentally changed how I view intelligent systems.', 4);