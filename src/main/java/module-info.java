module cl.duoc.huellitas {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    opens cl.duoc.huellitas to javafx.fxml;
    opens cl.duoc.huellitas.controller to javafx.fxml;

    exports cl.duoc.huellitas;
    exports cl.duoc.huellitas.model;
    exports cl.duoc.huellitas.conexion;
    exports cl.duoc.huellitas.dao;
    exports cl.duoc.huellitas.repository;
    exports cl.duoc.huellitas.util;
    exports cl.duoc.huellitas.controller;

}