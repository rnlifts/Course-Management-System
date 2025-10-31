-- phpMyAdmin SQL Dump
-- version 5.2.0
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Feb 11, 2024 at 08:34 AM
-- Server version: 10.4.25-MariaDB
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `cms_database`
--

-- --------------------------------------------------------

--
-- Table structure for table `courses`
--

CREATE TABLE `courses` (
  `course_id` int(11) NOT NULL,
  `course_name` varchar(255) NOT NULL,
  `level` int(5) NOT NULL,
  `type` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `courses`
--

INSERT INTO `courses` (`course_id`, `course_name`, `level`, `type`) VALUES
(1, 'Web', 1, 'IT'),
(2, 'Python', 1, 'IT'),
(3, 'Java', 1, 'IT'),
(4, 'Math', 2, 'IT'),
(5, 'C+', 2, 'IT'),
(6, 'AI', 2, 'IT'),
(7, 'Cloud', 3, 'IT'),
(8, 'JS', 3, 'IT'),
(47, 'Buisness', 2, 'Management'),
(48, 'Economics', 3, 'Management'),
(55, 'marketing', 1, 'Management');

-- --------------------------------------------------------

--
-- Table structure for table `instructors`
--

CREATE TABLE `instructors` (
  `instructor_id` int(11) NOT NULL,
  `instructor_name` varchar(255) NOT NULL,
  `subject` varchar(50) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `instructors`
--

INSERT INTO `instructors` (`instructor_id`, `instructor_name`, `subject`) VALUES
(5, 'Sara', 'Buisness'),
(6, 'Aara', 'Economics'),
(7, 'Aren', 'Java'),
(8, 'Keren', 'Math'),
(9, 'Kumkum', 'AI'),
(10, 'Sara', 'Cloud'),
(11, 'Jeshmi', 'JS'),
(20, 'A', 'Web'),
(22, 'bcbc', 'Python'),
(54, 'Tara', 'Marketing');

-- --------------------------------------------------------

--
-- Table structure for table `students`
--

CREATE TABLE `students` (
  `student_id` int(11) NOT NULL,
  `student_name` varchar(255) NOT NULL,
  `course` varchar(255) NOT NULL,
  `module` varchar(255) NOT NULL,
  `Grade` varchar(255) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `students`
--

INSERT INTO `students` (`student_id`, `student_name`, `course`, `module`, `Grade`) VALUES
(2847, 'iamrn', 'IT', 'C+', '50'),
(36717, 'shyambhai', 'IT', 'C+', NULL),
(41053, 'arjun', 'IT', 'C+', NULL),
(60917, 'Gita', 'Management', 'Buisness', NULL),
(88591, 'srijan', 'Management', 'AI', NULL);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `id` int(11) NOT NULL,
  `username` varchar(255) NOT NULL,
  `password` varchar(255) NOT NULL,
  `role` varchar(50) NOT NULL,
  `courses` varchar(50) NOT NULL,
  `level` int(5) NOT NULL,
  `std_id` int(11) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`id`, `username`, `password`, `role`, `courses`, `level`, `std_id`) VALUES
(28, 'fssds', 'sds', 'Teacher', '', 1, 8645),
(29, 'abac', 'sasa', 'Teacher', '', 1, 27446),
(39, 'iamrn', 'hello', 'Student', 'IT', 2, 2847),
(41, 'as', 'hello', 'Teacher', '', 1, 0),
(42, 'srijan', 'hello', 'Student', 'IT', 2, 88591),
(43, 'ram', 'hello', 'Teacher', '', 1, 0),
(48, 'shyambhai', 'hello', 'Student', 'IT', 2, 36717),
(52, 'arjun', 'hello', 'Student', 'IT', 2, 41053),
(53, 'Gita', 'hello', 'Student', 'Management', 2, 60917),
(54, 'Tara', 'hello', 'Teacher', '', 1, 0),
(55, 'Taramam', 'hello', 'Admin', '', 1, 0);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `courses`
--
ALTER TABLE `courses`
  ADD PRIMARY KEY (`course_id`);

--
-- Indexes for table `instructors`
--
ALTER TABLE `instructors`
  ADD PRIMARY KEY (`instructor_id`);

--
-- Indexes for table `students`
--
ALTER TABLE `students`
  ADD PRIMARY KEY (`student_id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `students`
--
ALTER TABLE `students`
  MODIFY `student_id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=88592;

--
-- AUTO_INCREMENT for table `users`
--
ALTER TABLE `users`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=56;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
