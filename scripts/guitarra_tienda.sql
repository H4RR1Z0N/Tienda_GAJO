-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 06-12-2026 a las 04:30:54
-- Versión del servidor: 10.11.16-MariaDB
-- Versión de PHP: 8.5.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `tienda_gajo`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `guitarra_tienda`
--

CREATE TABLE `guitarra_tienda` (
  `id` int(11) NOT NULL,
  `id_tipo` int(11) NOT NULL,
  `codigo` varchar(20) NOT NULL,
  `marca` varchar(80) NOT NULL,
  `modelo` varchar(80) NOT NULL,
  `anio_fabricacion` int(11) NOT NULL,
  `precio_base` double NOT NULL,
  `estado` varchar(30) NOT NULL,
  `tipo_caja` varchar(30) DEFAULT NULL,
  `material_tapa` varchar(30) DEFAULT NULL,
  `cantidad_capsulas` int(11) DEFAULT NULL,
  `tipo_puente` varchar(30) DEFAULT NULL,
  `requiere_calibracion` tinyint(1) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

--
-- Volcado de datos para la tabla `guitarra_tienda`
--

INSERT INTO `guitarra_tienda` (`id`, `id_tipo`, `codigo`, `marca`, `modelo`, `anio_fabricacion`, `precio_base`, `estado`, `tipo_caja`, `material_tapa`, `cantidad_capsulas`, `tipo_puente`, `requiere_calibracion`) VALUES
(1, 1, 'AC-1004', 'fender', 'CG122MZ', 2026, 180000, 'Disponible', 'Electroacústica', 'Caoba', NULL, NULL, NULL),
(2, 2, 'EL-1001', 'Fender', 'Player Stratocaster', 2023, 650000, 'Disponible', NULL, NULL, 3, 'Trémolo', 1);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `guitarra_tienda`
--
ALTER TABLE `guitarra_tienda`
  ADD PRIMARY KEY (`id`),
  ADD UNIQUE KEY `uq_guitarra_codigo` (`codigo`),
  ADD KEY `fk_guitarra_tipo` (`id_tipo`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `guitarra_tienda`
--
ALTER TABLE `guitarra_tienda`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=3;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `guitarra_tienda`
--
ALTER TABLE `guitarra_tienda`
  ADD CONSTRAINT `fk_guitarra_tipo` FOREIGN KEY (`id_tipo`) REFERENCES `tipo_instrumento` (`id_tipo`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
