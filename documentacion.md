# Calculadora — Entorno de desarrollo

Documentación del entorno de desarrollo Linux y del mantenimiento de la aplicación `Calculadora`.

## Índice

**Parte 1 — Máquina virtual**

1. [Recursos de la máquina](#1-recursos-de-la-máquina)
2. [Creación de la máquina en VirtualBox](#2-creación-de-la-máquina-en-virtualbox)
3. [Instalación de Ubuntu](#3-instalación-de-ubuntu)
4. [Actualización del sistema](#4-actualización-del-sistema)
5. [Guest Additions](#5-guest-additions)
6. [Herramientas de desarrollo](#6-herramientas-de-desarrollo)
7. [Instantáneas](#7-instantáneas)
8. [Disco adicional y particiones](#8-disco-adicional-y-particiones)
9. [Incidencias del entorno](#9-incidencias-del-entorno)

**Parte 2 — GitHub y aplicación**

10. [Repositorio y ramas](#10-repositorio-y-ramas)
11. [Depuración de la calculadora](#11-depuración-de-la-calculadora)
12. [Pruebas](#12-pruebas)

---

# Parte 1 — Máquina virtual

## 1. Recursos de la máquina

| Recurso | Valor | Motivo |
|---|---|---|
| RAM | 4 GB | Mínimo recomendado para Ubuntu Desktop; suficiente para VS Code y Maven. |
| CPU | 2 núcleos | Escritorio fluido sin restar demasiado al equipo anfitrión. |
| Disco principal | 40 GB, VDI dinámico | El sistema con las herramientas ocupa unos 8 GB; el resto queda de margen. Al ser dinámico solo ocupa lo que se usa. |
| Disco secundario | 5 GB, VDI | Solo para la práctica de particiones. |
| Red | NAT | Acceso a Internet para instalar paquetes, sin exponer la máquina a la red. |

## 2. Creación de la máquina en VirtualBox

1. Descargar la ISO de **Ubuntu Desktop 26.04 LTS**.
2. **Máquina → Nueva**:
   - Nombre: `Risototo`
   - Tipo: Linux / Ubuntu (64-bit)
   - Marcar **Omitir instalación desatendida**.
3. Asignar 4096 MB de RAM y 2 CPU.
4. Crear un disco VDI de 40 GB reservado dinámicamente (controlador SATA).
5. Comprobar en **Configuración → Sistema** que la unidad óptica está antes que el disco duro en el orden de arranque.

## 3. Instalación de Ubuntu

1. Arrancar la máquina y elegir **Try or Install Ubuntu**.
2. Idioma **Español**, teclado **Spanish (Spain)**.
3. Instalación interactiva con las aplicaciones por defecto e instalación de software de terceros.
4. **Borrar disco e instalar Ubuntu** (solo afecta al disco virtual).
5. Crear el usuario `user`, equipo `Risototo`, zona horaria Madrid.
6. Reiniciar y retirar la ISO: **Dispositivos → Unidades ópticas → Eliminar disco**.

## 4. Actualización del sistema

```bash
sudo apt update
sudo apt upgrade -y
sudo apt autoremove -y
sudo reboot
```

## 5. Guest Additions

Permiten ajustar la resolución, compartir portapapeles y usar carpetas compartidas.

```bash
sudo apt install -y build-essential dkms linux-headers-$(uname -r)
```

1. **Dispositivos → Insertar imagen de CD de las Guest Additions**.
2. Ejecutar el instalador y reiniciar:

   ```bash
   sudo /media/$USER/VBox_GAs_*/VBoxLinuxAdditions.run
   sudo reboot
   ```

3. En **Configuración → General → Avanzado**: portapapeles y arrastrar y soltar en **Bidireccional**.
4. En **Configuración → Carpetas compartidas**: añadir una carpeta con **Automontar** y dar permiso al usuario:

   ```bash
   sudo usermod -aG vboxsf $USER
   ```

   La carpeta aparece en `/media/sf_<nombre>`.

## 6. Herramientas de desarrollo

```bash
sudo apt install -y git openjdk-21-jdk maven
sudo snap install code --classic
```

Comprobación:

```bash
java -version
mvn -version
git --version
```

![Git version](imgs/06-git-version.jpg)


Versiones instaladas: OpenJDK 21.0.13 y Maven 3.9.12. El proyecto compila para Java 17, compatible con el JDK 21.

## 7. Instantáneas

| Instantánea | Estado guardado |
|---|---|
| `Entorno listo` | Sistema actualizado, Guest Additions y herramientas instaladas. |
| `Antes de discos` | Justo antes de añadir el disco secundario. |

- **Crear:** vista **Instantáneas → Tomar**.
- **Restaurar:** con la máquina apagada, seleccionar la instantánea y pulsar **Restaurar**.

Las instantáneas se guardan dentro de la carpeta de la máquina. Como copia externa se exporta la máquina a `.ova` (**Archivo → Exportar servicio virtualizado**).

![Instantáneas y discos](imgs/07-instantaneas-y-discos.jpg)

## 8. Disco adicional y particiones

1. Con la máquina apagada: **Configuración → Almacenamiento → SATA → Añadir disco duro** → nuevo VDI de 5 GB.
2. Identificar el disco nuevo con `lsblk` (aparece como `/dev/sdb`, sin particiones).
3. Crear las particiones:

   ```bash
   sudo fdisk /dev/sdb
   ```

   | Orden | Acción |
   |---|---|
   | `n`, `p`, `1`, Intro, `+2G` | Partición 1 de 2 GiB (Linux) |
   | `n`, `p`, `2`, Intro, Intro | Partición 2 con el espacio restante (3 GiB) |
   | `t`, `2`, `b` | Tipo de la partición 2: W95 FAT32 |
   | `p` | Mostrar la tabla |
   | `w` | Guardar y salir |

4. Dar formato y montar:

   ```bash
   sudo mkfs.ext4 /dev/sdb1
   sudo mkfs.vfat -F 32 /dev/sdb2
   sudo mkdir -p /mnt/linux /mnt/fat32
   sudo mount /dev/sdb1 /mnt/linux
   sudo mount /dev/sdb2 /mnt/fat32
   lsblk -f
   ```

| Partición | Tamaño | Sistema de archivos |
|---|---|---|
| `/dev/sdb1` | 2 GiB | ext4 |
| `/dev/sdb2` | 3 GiB | FAT32 |

**ext4** es el sistema nativo de Linux: tiene *journaling*, permisos y admite archivos grandes. **FAT32** lo reconocen todos los sistemas operativos, pero no tiene permisos y limita los archivos a 4 GB.

![Particiones con fdisk](imgs/08-particiones-fdisk.jpg)

## 9. Incidencias del entorno

| # | Incidencia | Causa | Solución |
|---|---|---|---|
| 1 | Pantalla negra al arrancar la ISO (error `vmwgfx`). | Controlador gráfico VMSVGA con aceleración 3D. | Cambiar a **VBoxSVGA** y desactivar la aceleración 3D en **Configuración → Pantalla**. |
| 2 | El sistema dejó de funcionar tras crear particiones (`apt` y `mkfs` daban "comando no encontrado"). | Se particionó el disco del sistema (`/dev/sda`) en lugar del disco nuevo (`/dev/sdb`). | Reinstalar la máquina. Prevención: comprobar los discos con `lsblk` y tomar una instantánea antes. |
| 3 | La máquina virtual desapareció del equipo. | Los archivos de la VM estaban en un perfil de usuario que no conserva los datos. | Reinstalar la máquina. Prevención: guardar una exportación `.ova` fuera del equipo. |
| 4 | No se podía iniciar sesión en el equipo anfitrión. | El administrador del sistema cambió los usuarios. | Trabajar con otro usuario hasta recuperar el acceso. |
| 5 | Pérdida de capturas y archivos al cerrar sesión. | El usuario disponible usaba un perfil temporal. | Guardar las evidencias fuera del equipo (nube, USB o móvil). |
| 6 | Al restaurar la copia `.ova` se recuperó un estado antiguo. | La exportación guardada no era la última. | Rehacer la configuración posterior. Prevención: exportar el `.ova` al final de cada sesión, con la fecha en el nombre. |
| 7 | La máquina no arrancaba en muchas ocasiones. | Relacionado con las incidencias 1, 3 y 6. | Revisar el error de VirtualBox, comprobar los discos y el controlador gráfico, o restaurar una instantánea. |

---

# Parte 2 — GitHub y aplicación

## 10. Repositorio y ramas

- Repositorio de partida: [`smontes-profe/EDD-SIR-BrokenCode`](https://github.com/smontes-profe/EDD-SIR-BrokenCode).
- Fork de trabajo: [`elenaxf08/EDD-SIR-risotto`](https://github.com/elenaxf08/EDD-SIR-risotto).
- Git se usa desde el control de código fuente de Visual Studio Code.

| Rama | Uso |
|---|---|
| `main` | Versión estable. |
| `develop` | Integración del trabajo terminado. |
| `features` | Depuración y refactorización de la calculadora. |
| `readme` | Documentación. |

Flujo de trabajo: cada tarea se desarrolla en su rama y se integra en `develop` mediante un **pull request**. Cuando `develop` está estable, se integra en `main`.


**Nota:** la carpeta `target/` la genera Maven y no debe estar en el repositorio. Provoca errores al cambiar de rama (*"untracked working tree files would be overwritten by checkout"*). Se debe añadir `target/` al `.gitignore` y eliminarla del repositorio con `git rm -r --cached target`.

## 11. Depuración de la calculadora

### Errores corregidos

| Id | Función | Error | Corrección |
|---|---|---|---|
| INC-01 | Seno | Usaba grados como radianes (`seno(30)` = -0,988). | `Math.toRadians()` |
| INC-02 | Coseno | Usaba `3.14` en vez de π. | `Math.toRadians()` |
| INC-03 | Fahrenheit → Celsius | Precedencia de operadores (`212 °F` = 194,2 °C). | `(f - 32) * 5/9` |
| INC-04 | Dividir | Dividir entre 0 devolvía 0. | Mensaje de error y `Double.NaN` |
| INC-05 | Raíz cuadrada | Con negativos cambiaba el signo (`√-4` = 2). | Mensaje de error y `Double.NaN` |
| INC-06 | Conversiones | Factores redondeados; ida y vuelta no daba el mismo valor. | Factores `0.621371` y `2.20462` |
| INC-07 | Menú | Si se escribía una letra, el programa se cerraba. | `try/catch` y método `leerNumero()` |
| INC-08 | General | Valores mágicos (`88`, `-999`). | Eliminados |

### Refactorización

- Un método por operación (`sumar`, `restar`, `dividir`, `seno`, `fahrenheitACelsius`…), en lugar del método único `calcular()`.
- `switch` en el menú en lugar de la cadena de `if`.
- `main` solo llama a `menu()`.
- Nombres de variables descriptivos.

### Depuración en VS Code

- Puntos de ruptura con clic junto al número de línea.
- Ejecución con **Ejecutar → Iniciar depuración** (`F5`).
- Inspección de valores en los paneles **Variables** e **Inspección**.

## 12. Pruebas

Las pruebas unitarias usan **JUnit 5** (incluido en el `pom.xml`) y se ubican en `src/test/java/es/daw/calculadora/CalculadoraTest.java`.

```bash
mvn test
```

Los decimales se comparan con margen (`assertEquals(0.5, Calculadora.seno(30), 1e-9)`) y los errores con `assertTrue(Double.isNaN(...))`.

### Casos de prueba

| Id | Método | Entrada | Esperado | Resultado |
|---|---|---|---|---|
<<<<<<< HEAD
| CP-01 | `sumar` | 2, 3 | 5 | ✅ |
| CP-02 | `restar` | 5, 3 | 2 | ✅ |
| CP-03 | `multiplicar` | 4, 2.5 | 10 | ✅ |
| CP-04 | `dividir` | 10, 4 | 2.5 | ✅ |
| CP-05 | `dividir` | 5, 0 | NaN | ✅ |
| CP-06 | `potencia` | 2, 10 | 1024 | ✅ |
| CP-07 | `raizCuadrada` | 16 | 4 | ✅ |
| CP-08 | `raizCuadrada` | -4 | NaN | ✅ |
| CP-09 | `seno` | 30 | 0.5 | ✅ |
| CP-10 | `coseno` | 60 | 0.5 | ✅ |
| CP-11 | `celsiusAFahrenheit` | 100 | 212 | ✅ |
| CP-12 | `fahrenheitACelsius` | 212 | 100 | ✅ |
| CP-13 | `kilometrosAMillas` | 10 | 6.21371 | ✅ |
| CP-14 | `millasAKilometros` | 6.21371 | 10 | ✅ |
| CP-15 | `kilogramosALibras` | 1 | 2.20462 | ✅ |
| CP-16 | `librasAKilogramos` | 2.20462 | 1 | ✅ |

### Pruebas manuales

| Id | Acción | Esperado | Resultado |
|---|---|---|---|
| CM-01 | Escribir letras en el menú | Mensaje de error y el menú continúa | ✅ |
| CM-02 | Opción `99` | "Opcion no valida" | ✅ |
| CM-03 | Opción `13`, valor `1` | 2.20462 libras | ✅ |
| CM-04 | Opción `0` | El programa termina | ✅ |
---

## 13. Incidencias

| # | Incidencia | Causa | Solución |
|---|---|---|---|
| 1 | Pull request en repositorio base erróneo ya que se realizó en el del profesor y no en nuestro fork. | Distracción. | Eliminación pull request inicial, cambiar de repositorio base al nuestro y volver a realizarlo. |
| 2 | Error al querer entrar en una rama en concreto y al hacer pull | Duplicación de nombre de ramas aunque la primera letra sea mayúscula o minúscula. | Creación de una rama local que apunta a una de las ramas duplicadas. |

## 14. Imagenes dentro de VM

| 1 | TEST DEL CONSTRUCTOR EN VM | IMG EN VM |
![Test de constructor](imgs/Test%20constructor.jpg)

| 2 | PRIMEROS TEST DEL CODIGO | IMG EN VM |
![Primeros test de calculadora en VM](imgs/Primeros%20test%20desde%20la%20maquina%20virtual.jpg)

## JAVADOC

Codigo de generación de documentación del programa

```bash
javadoc -d docs -encoding UTF-8 -charset UTF-8 -docencoding UTF-8 -sourcepath src\main\java -subpackages es.daw.calculadora
```
## INCIDENCIA JAVADOC

Javadoc no está en el PATH, hemos tenido que crearlo a mano con un comando
```bash
$env:Path += ";C:\Program Files\Java\jdk-21\bin"
```

![Incidencia JAVADOC](imgs/incidencia%20javadoc.PNG)

Una vez echo el comando funciona correctamente