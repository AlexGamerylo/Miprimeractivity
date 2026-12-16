# Registro de personas en Android

Área/Categoría: Lenguajes de Programación | Periodo: 2026-2 | Estado: Completado

## Equipo de trabajo

- [Jeremy Llerena](https://github.com/AlexGamerylo)

## Capturas / Demo

![Búsqueda por Id y listado de personas guardadas en SQLite](docs/screenshots/main.png)

## Funcionalidad

- [x] Formulario, conexión a SQLite y tabla dinámica [Commit](https://github.com/AlexGamerylo/registro-personas-android/commit/2738338)
- [x] CRUD en la pantalla principal y listado en tabla [Commit](https://github.com/AlexGamerylo/registro-personas-android/commit/18878e1)
- [x] Eliminar registros y métodos auxiliares [Commit](https://github.com/AlexGamerylo/registro-personas-android/commit/0678a21)

## Tecnologías

`Java` | `Android SDK` | `SQLite` | `Gradle`

## Ejecución

```bash
git clone https://github.com/AlexGamerylo/registro-personas-android.git
# abrir la carpeta en Android Studio
# ejecutar en un emulador o celular con Android 7.0 (API 24) o superior
./gradlew installDebug
```

## Métricas de Progreso

| Indicador | Valor |
|---|---|
| Commits totales | 10 |
| Issues/PRs fusionados | 2/2 issues · 3/3 PRs |
| Cobertura de pruebas | 0 % |
| Última actualización | 2026-12-16 |

## Retrospectiva y Aprendizajes

- **Habilidades desarrolladas:** crear activities, enlazar botones con métodos y guardar datos en SQLite.
- **Qué funcionó bien:** centralizar la base de datos en `FeedReaderDbHelper` y el esquema en `FeedReaderContract`.
- **Qué se podría mejorar:** validar campos vacíos antes de guardar y usar un `RecyclerView` para el listado.
- **Conceptos técnicos clave aplicados:** lenguaje compilado a bytecode (Java), programación orientada a objetos y eventos.
