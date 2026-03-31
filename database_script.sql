// Cấu hình Database Script cho MSSQL
/*
CREATE DATABASE PortalDB;
GO
USE PortalDB;
GO

-- Hibernate sẽ tự động tạo bảng nếu dùng ddl-auto=update
-- Nếu tạo thủ công:
CREATE TABLE Groups (
    id INT PRIMARY KEY IDENTITY(1,1),
    name NVARCHAR(255) UNIQUE NOT NULL,
    create_date DATE
);

CREATE TABLE Accounts (
    id INT PRIMARY KEY IDENTITY(1,1),
    username NVARCHAR(100) UNIQUE NOT NULL,
    full_name NVARCHAR(255),
    email NVARCHAR(255),
    password NVARCHAR(255)
);

CREATE TABLE Account_Group (
    account_id INT REFERENCES Accounts(id),
    group_id INT REFERENCES Groups(id),
    PRIMARY KEY (account_id, group_id)
);
*/
