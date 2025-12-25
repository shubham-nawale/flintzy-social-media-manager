-- MySQL dump 10.13  Distrib 8.0.34, for Win64 (x86_64)
--
-- Host: localhost    Database: flintzy_db
-- ------------------------------------------------------
-- Server version	8.0.34

-- Table structure for table `facebook_pages`

-- CREATE DATABASE flintzy_db;
-- USE flintzy_db;

DROP TABLE IF EXISTS `facebook_pages`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `facebook_pages` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `page_access_token` varchar(1000) NOT NULL,
  `page_id` varchar(255) NOT NULL,
  `page_name` varchar(255) NOT NULL,
  `social_account_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UKoo5nxehofoipki8txcoswo19y` (`page_id`),
  KEY `FKcxww3c9mnwh3shkgsms5dspbj` (`social_account_id`),
  CONSTRAINT `FKcxww3c9mnwh3shkgsms5dspbj` FOREIGN KEY (`social_account_id`) REFERENCES `social_accounts` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `facebook_pages`
--

LOCK TABLES `facebook_pages` WRITE;
/*!40000 ALTER TABLE `facebook_pages` DISABLE KEYS */;
INSERT INTO `facebook_pages` VALUES (1,'EAARBjfYXf3YBQfCewN7svnKIH1nY9OzZAqqbDLZA9Qf5eW1FUTRrt6tpzNB5vgX7u8v5HU6d0ZBGSNo9bUPNxRFTqBaO05b62GpwhK2frk86e7kxB3SCmuAYI59gKUbZA3aZA4T7MaeqZBazvujxwqHwjjRcR0N6KILA0XZBWnP2NAm84UWFdVss0ZBQkATo1W2P9i6DL5bWf8rYHCZBG8QX7H7MDfIU05p6TUS7a0CXvGUPMn9JY8nqZB5eF3lOde','968057239717005','Flintzy Test Page',1);
/*!40000 ALTER TABLE `facebook_pages` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `social_accounts`
--

DROP TABLE IF EXISTS `social_accounts`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `social_accounts` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `created_at` datetime(6) DEFAULT NULL,
  `platform` enum('FACEBOOK') NOT NULL,
  `token_expires_at` datetime(6) DEFAULT NULL,
  `user_access_token` varchar(1000) NOT NULL,
  `user_id` bigint NOT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK1vs03ibsoe4pqtpw4vkyrdtqs` (`user_id`,`platform`),
  CONSTRAINT `FK6rmxxiton5yuvu7ph2hcq2xn7` FOREIGN KEY (`user_id`) REFERENCES `users` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `social_accounts`
--

LOCK TABLES `social_accounts` WRITE;
/*!40000 ALTER TABLE `social_accounts` DISABLE KEYS */;
INSERT INTO `social_accounts` VALUES (1,'2025-12-25 15:19:25.261230','FACEBOOK',NULL,'EAARBjfYXf3YBQa7d6tUGJyACCzmZAt7ZAkZAqKqCj0aIAzLd90C0L0uKKkS8WNSlMK24FVcRe5TrQRjiTuhs0I1tWp385KuPiWwtZClfct9aDZAkCev4ADOCuhxRPqkxZArS5itw303sPcS7idTHHoAZAXQrnM5zovvBHhWpn6kg1Cknz0e792fdvje0m2IUiC10ROo6dCPchOHFI8065iX0TALtiOmNno9emJP3ZBrHZCL0KpZCNWwZA0PcK9q7ZBcUpkoHgPOlJ7lekArJtWUbp88d47mceDzr9QZDZD',1);
/*!40000 ALTER TABLE `social_accounts` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `email` varchar(255) DEFAULT NULL,
  `name` varchar(255) DEFAULT NULL,
  `provider` varchar(255) DEFAULT NULL,
  `provider_user_id` varchar(255) DEFAULT NULL,
  `created_at` datetime(6) DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `UK6dotkott2kjsp8vw4d0m25fb7` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'shu.nawale@gmail.com','Shubham nawale','GOOGLE','117214306238145838525','2025-12-24 21:54:31.043580');
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-12-25 18:35:16
