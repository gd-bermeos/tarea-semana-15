# Programa: Agenda de contactos con diccionario

# Crear diccionario vacío
contactos = {}

# Agregar contactos
print("=== REGISTRO DE CONTACTOS ===")
for i in range(3):
    nombre = input("Ingrese el nombre del contacto: ")
    telefono = input("Ingrese el número telefónico: ")
    contactos[nombre] = telefono

# Mostrar contactos guardados
print("\n=== LISTA DE CONTACTOS ===")
for nombre, telefono in contactos.items():
    print(nombre, ":", telefono)

# Buscar contacto
buscar = input("\nIngrese el nombre del contacto que desea buscar: ")

if buscar in contactos:
    print("Número encontrado:", contactos[buscar])
else:
    print("Contacto no existe")

# Eliminar contacto
eliminar = input("\nIngrese el nombre del contacto que desea eliminar: ")

if eliminar in contactos:
    del contactos[eliminar]
    print("Contacto eliminado correctamente")
else:
    print("El contacto no existe")

# Mostrar lista actualizada
print("\n=== CONTACTOS ACTUALIZADOS ===")
for nombre, telefono in contactos.items():
    print(nombre, ":", telefono)