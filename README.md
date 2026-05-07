
# Pre-entrega

Para esta entrega realicé un sistema con arquitectura por capas (UI-Negocio-Acceso) con acceso a datos simulado. Haciendo uso a su vez de clases modelo para asegurar la integridad del sistema.



## Clases

- Producto: Representa al producto.
- Pedido: Representa al pedido.
- LineaPedido: Representa un registro de pedido (producto y cantidad), se agrega a Pedido, por lo que no posee capas.
- App: Se ejecutan las UI que ofrece dicha capa de Producto y Pedido.



## Capas


- UI: Es en donde se hacen validaciones básicas de inputs (gracias al validador), y en donde se atrapan las excepciones de capas superiores. ->
- BLL: Es en donde se evalua la validez de los datos ingresados en cada campo referente al modelo y los transmite de capa en capa. ->
- DAL: Es en donde se accede directamente a la "db" referente al modelo.

