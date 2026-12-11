-- phpMyAdmin SQL Dump
-- Servidor: 127.0.0.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- 1. Creación y selección de la Base de Datos
--
CREATE DATABASE IF NOT EXISTS `tienda_gajo` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_spanish_ci;
USE `tienda_gajo`;

-- --------------------------------------------------------

--
-- 2. Estructura y datos de la tabla `tipo_instrumento`
--
CREATE TABLE IF NOT EXISTS `tipo_instrumento` (
  `id_tipo` int(11) NOT NULL,
  `nombre` varchar(50) NOT NULL,
  PRIMARY KEY (`id_tipo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

INSERT INTO `tipo_instrumento` (`id_tipo`, `nombre`) VALUES
(1, 'Acústica'),
(2, 'Eléctrica')
ON DUPLICATE KEY UPDATE `nombre` = VALUES(`nombre`);

-- --------------------------------------------------------

--
-- 3. Estructura y datos de la tabla `proveedor`
--
CREATE TABLE IF NOT EXISTS `proveedor` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `nombre` varchar(100) NOT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

INSERT INTO `proveedor` (`id`, `nombre`) VALUES
(1, 'Fender Distribución'),
(2, 'Yamaha Music'),
(3, 'Importadora ProAudio')
ON DUPLICATE KEY UPDATE `nombre` = VALUES(`nombre`);

-- --------------------------------------------------------

--
-- 4. Estructura y datos de la tabla `guitarra_tienda`
--
CREATE TABLE IF NOT EXISTS `guitarra_tienda` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `id_tipo` int(11) NOT NULL,
  `id_proveedor` int(11) NOT NULL,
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
  `requiere_calibracion` tinyint(1) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `uq_guitarra_codigo` (`codigo`),
  KEY `fk_guitarra_tipo` (`id_tipo`),
  KEY `fk_guitarra_proveedor` (`id_proveedor`),
  CONSTRAINT `fk_guitarra_tipo` FOREIGN KEY (`id_tipo`) REFERENCES `tipo_instrumento` (`id_tipo`),
  CONSTRAINT `fk_guitarra_proveedor` FOREIGN KEY (`id_proveedor`) REFERENCES `proveedor` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_spanish_ci;

INSERT INTO `guitarra_tienda` (`id`, `id_tipo`, `id_proveedor`, `codigo`, `marca`, `modelo`, `anio_fabricacion`, `precio_base`, `estado`, `tipo_caja`, `material_tapa`, `cantidad_capsulas`, `tipo_puente`, `requiere_calibracion`) VALUES
(1, 1, 2, 'AC-1004', 'Yamaha', 'CG122MZ', 2026, 180000, 'Disponible', 'Electroacústica', 'Caoba', NULL, NULL, NULL),
(2, 2, 1, 'EL-1001', 'Fender', 'Player Stratocaster', 2023, 650000, 'Disponible', NULL, NULL, 3, 'Trémolo', 1)
ON DUPLICATE KEY UPDATE `codigo` = VALUES(`codigo`);

COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
