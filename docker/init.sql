CREATE TABLE Carro (
        id SERIAL PRIMARY KEY,
        marca VARCHAR(50) NOT NULL,
        modelo VARCHAR(50) NOT NULL,
        anio INT NOT NULL,
        precio DECIMAL(10,2) NOT NULL
);

INSERT INTO Carro (marca, modelo, anio, precio) VALUES
        ('Toyota', 'Corolla', 2022, 20000.00),
        ('Ford', 'Mustang', 2021, 35000.50),
        ('Honda', 'Civic', 2023, 22000.75);
