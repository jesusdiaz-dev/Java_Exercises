Lo que ya cubriste bien ( hasta ejercicio 8)

filter + map ✅
groupingBy (simple y con counting) ✅
Optional básico ✅
sorted + Comparator (incluso con desempate, muy bien) ✅
Collectors.toMap con estrategia de merge ✅
map + toSet ✅
partitioningBy ✅

### Ejercicio 1 — filter + map
Obtené una lista con los nombres de todos los socios cuyo plan sea "Premium".

### Ejercicio 2 — groupingBy
Agrupá los turnos por nombre de clase, obteniendo un Map<String, List<Turno>>.

### Ejercicio 3 — groupingBy + counting
A partir de esa misma lista de turnos, contá cuántos turnos hay por clase (un Map<String, Long>).

### Ejercicio 4 — Optional
Escribí un método buscarSocioPorId(List<Socio> socios, int id) que devuelva un Optional<Socio>, sin usar .get() a ciegas en el caller.

### Ejercicio 5 — sorted + Comparator
A partir de la lista de turnos, obtené una lista ordenada por horario (de más próximo a más lejano). Si dos turnos caen en el mismo horario, desempatá por nombre de clase.

### Ejercicio 6 — Collectors.toMap
Construí un Map<Integer, String> que asocie el id de cada socio con su nombre, a partir de la lista de socios. Contemplá qué pasa si hay ids duplicados (definí una estrategia de merge).

### Ejercicio 7 — map , toSet
Cada Clase tiene un Profesor y cada Profesor una especialidad. A partir de una lista de clases, obtené el conjunto (sin duplicados) de todas las especialidades que se dictan en el gimnasio.

### Ejercicio 8 — partitioningBy
Dividí la lista de socios en dos grupos según sean del plan "Premium" o no, usando partitioningBy, y obtené un Map<Boolean, List<Socio>>.

### Ejercicio 9 — reduce
Calculá la duración total (en minutos) de todos los turnos del día usando reduce. Después resolvé el mismo problema con Collectors.summingInt y compará legibilidad.
(reduce es el que más se salta en la práctica, pero es clave para entender el patrón acumulador de streams).

### Ejercicio 10 — flatMap
Cada Profesor puede dictar varias Clase. A partir de una List<Profesor>, obtené una lista plana (List<Clase>) de todas las clases del gimnasio, sin duplicar profesores. Este es el que más problemas trae a nivel Jr porque exige pensar en streams-de-streams.

### Ejercicio 11 — Method references explícitos
Tomá 3 de los ejercicios anteriores (por ejemplo el 1, el 5 y el 7) y reescribí las lambdas como method references donde sea posible (Socio::getNombre, Turno::getHorario, etc.). Identificá en qué casos NO se puede usar method reference y por qué.

### Ejercicio 12 — Optional encadenado
Dado un Socio que puede tener un Optional<Profesor> profesorFavorito, y ese profesor puede tener un Optional<String> telefono, escribí un método que devuelva el teléfono del profesor favorito o "Sin datos" si falta cualquier eslabón — usando .map() y .flatMap() encadenados, sin ningún if.

### Ejercicio 13 — Records como DTO
Convertí Socio en un record SocioDTO(int id, String nombre, String plan). Escribí un método que transforme List<Socio> (entidad) en List<SocioDTO> usando streams. Esto es literalmente lo que vas a hacer todo el tiempo en Fase 2 al separar entity de DTO.

### Ejercicio 14 (opcional, integrador) — Collectors.joining
Generá un string tipo "Yoga (3), Spinning (5), Funcional (2)" a partir del Map del ejercicio 3, usando joining con separador.



## NOTAS: 

Ejercicio 10: recibe List<Profesor> y List<Clase>, porque en el modelo actual Clase apunta a un Profesor (no al revés), así que vas a necesitar agrupar clases por profesor antes de aplanar.

Ejercicio 12: recibe Socio socio, pero dejé una nota en el comentario — el enunciado pide que Socio tenga un Optional<Profesor> profesorFavorito y Profesor un Optional<String> telefono, campos que no existen todavía en los records. Vas a tener que agregarlos vos como parte de resolver el ejercicio.