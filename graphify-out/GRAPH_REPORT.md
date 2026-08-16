# Graph Report - .  (2026-07-26)

## Corpus Check
- cluster-only mode — file stats not available

## Summary
- 57 nodes · 60 edges · 9 communities (2 shown, 7 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 1 edges (avg confidence: 0.8)
- Token cost: 0 input · 0 output

## Community Hubs (Navigation)
- Estudiante
- Persona
- Trabajador
- ColeccionPesona
- VentanaClass
- EstudianteAsistente
- .toString
- .toString

## God Nodes (most connected - your core abstractions)
1. `Persona` - 16 edges
2. `Estudiante` - 11 edges
3. `ColeccionPesona` - 9 edges
4. `Trabajador` - 8 edges
5. `EstudianteAsistente` - 6 edges
6. `VentanaClass` - 4 edges
7. `main()` - 2 edges

## Surprising Connections (you probably didn't know these)
- `ColeccionPesona` --references--> `Persona`  [EXTRACTED]
  src/ColeccionPesona.java → src/Persona.java
- `Estudiante` --inherits--> `Persona`  [EXTRACTED]
  src/Estudiante.java → src/Persona.java
- `EstudianteAsistente` --inherits--> `Estudiante`  [EXTRACTED]
  src/EstudianteAsistente.java → src/Estudiante.java
- `Trabajador` --inherits--> `Persona`  [EXTRACTED]
  src/Trabajador.java → src/Persona.java

## Import Cycles
- None detected.

## Communities (9 total, 7 thin omitted)

### Community 4 - "VentanaClass"
Cohesion: 0.38
Nodes (3): JFrame, main(), VentanaClass

## Knowledge Gaps
- **7 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Persona` connect `Persona` to `Estudiante`, `.toString`, `Trabajador`, `ColeccionPesona`?**
  _High betweenness centrality (0.551) - this node is a cross-community bridge._
- **Why does `Estudiante` connect `Estudiante` to `Persona`, `EstudianteAsistente`?**
  _High betweenness centrality (0.405) - this node is a cross-community bridge._
- **Why does `Trabajador` connect `Trabajador` to `Persona`?**
  _High betweenness centrality (0.220) - this node is a cross-community bridge._