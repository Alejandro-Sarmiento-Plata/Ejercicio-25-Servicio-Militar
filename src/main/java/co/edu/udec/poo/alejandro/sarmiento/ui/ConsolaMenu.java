package co.edu.udec.poo.alejandro.sarmiento.ui;

import co.edu.udec.poo.alejandro.sarmiento.domain.model.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsolaMenu {
    private final Scanner scanner = new Scanner(System.in);
    private final List<CuerpoMilitar> cuerpos = new ArrayList<>();
    private final List<Cuartel> cuarteles = new ArrayList<>();
    private final List<UnidadMilitar> unidades = new ArrayList<>();
    private final List<Rango> rangos = new ArrayList<>();
    private final List<Soldado> soldados = new ArrayList<>();
    private final List<Labor> labores = new ArrayList<>();
    private final List<ProgramaEntrenamiento> programas = new ArrayList<>();
    private final List<Insumo> insumos = new ArrayList<>();
    private final List<MovimientoInventario> movimientos = new ArrayList<>();

    public ConsolaMenu() {
        cargarDatosIniciales();
    }

    private void cargarDatosIniciales() {
        CuerpoMilitar ejercito = new CuerpoMilitar("CM-01", "Ejército Nacional", "Fuerza terrestre de defensa");
        CuerpoMilitar fuerzaAerea = new CuerpoMilitar("CM-02", "Fuerza Aérea", "Defensa del espacio aéreo");
        cuerpos.add(ejercito);
        cuerpos.add(fuerzaAerea);

        Rango general = new Rango("R-01", "General", "Alto mando", "4 Soles", "Oficial", 5, "Mérito y antigüedad", ejercito);
        Rango capitan = new Rango("R-02", "Capitán", "Oficial intermedio", "3 Barras", "Oficial", 4, "Curso de ascenso", ejercito);
        Rango raso = new Rango("R-03", "Soldado Raso", "Servicio básico", "Sin insignia", "Recluta", 1, "Tiempo de servicio", ejercito);
        capitan.setRangoSuperior(general);
        raso.setRangoSuperior(capitan);
        rangos.add(general);
        rangos.add(capitan);
        rangos.add(raso);

        Cuartel cuartelNorte = new Cuartel("CU-01", "Cantón Militar Norte", "Km 5 Vía al Mar");
        cuarteles.add(cuartelNorte);

        UnidadMilitar batallon1 = new UnidadMilitar("UN-01", "Batallón de Infantería N° 1", "Batallón",
                LocalDate.of(1995, 7, 20), "Cartagena", "Defensa costera", "Proteger la soberanía", ejercito);
        unidades.add(batallon1);
        cuartelNorte.alojarUnidad(batallon1);

        DocumentoIdentidad doc1 = new DocumentoIdentidad("1045678901", "CC", LocalDate.of(2015, 5, 10), "Cartagena", "O+");
        Soldado soldado1 = new Soldado("SOL-001", "Carlos", "Andrés", "Pérez", "Gómez",
                LocalDate.of(1997, 3, 15), "Masculino", 1.78, 76.5, "Manga Calle 25",
                "3001234567", "carlos.perez@mil.co", LocalDate.of(2018, 1, 15), doc1, ejercito, capitan);
        soldado1.agregarContactoEmergencia(new ContactoEmergencia("45678912", "María Gómez", "Femenino", "maria@mail.com", "3109876543", LocalDate.of(1972, 8, 20), "Madre"));
        soldado1.agregarContactoEmergencia(new ContactoEmergencia("73123456", "Jorge Pérez", "Masculino", "jorge@mail.com", "3112223344", LocalDate.of(1970, 2, 11), "Padre"));
        soldado1.setUnidadAsignada(batallon1);
        batallon1.setComandante(soldado1);
        soldados.add(soldado1);

        Labor guardia = new Labor("LAB-01", "Guardia y Seguridad", "Vigilancia perimetral del cuartel");
        guardia.agregarFuncion(new Funcion("FUN-01", "Control de acceso", "Verificar identidad", "Protocolo Alfa"));
        labores.add(guardia);
        soldado1.agregarAsignacionLabor(new AsignacionLabor(guardia, LocalDate.now(), LocalDate.now(), null));

        ProgramaEntrenamiento progBasico = new ProgramaEntrenamiento("PRG-01", "Entrenamiento Básico Táctico", "Preparación integral");
        Ejercicio tiro = new Ejercicio("ACT-01", "Tiro al Blanco", "Práctica de precisión", "Mejorar puntería",
                "Combate", LocalDate.now().plusDays(5), soldado1, "Polígono Central", 3,
                "Táctico Simulado", "Intermedio", "Brazos y vista", 22.5);
        tiro.registrarParticipacion(new ParticipacionEjercicio(soldado1, 76.5, 72, "Óptimo", true, 4.8));
        progBasico.agregarActividad(tiro);
        programas.add(progBasico);

        Insumo fusil = new Insumo("INS-01", "Fusil Galil ACE", "Indumil", "ACE-22",
                LocalDate.of(2022, 6, 1), "Arma", 50, 4500000, "Nuevo", false);
        Insumo municion = new Insumo("INS-02", "Caja Munición 5.56mm", "Indumil", "M855",
                LocalDate.of(2024, 1, 10), "Arma", 200, 120000, "Nuevo", true);
        insumos.add(fusil);
        insumos.add(municion);
    }

    public void iniciar() {
        int opcion;
        do {
            System.out.println("\n=== SISTEMA DE GESTIÓN MILITAR (EJERCICIO 25) ===");
            System.out.println("1. Crear y Consultar Cuerpos Militares y Rangos");
            System.out.println("2. Crear y Consultar Unidades Militares y Cuarteles");
            System.out.println("3. Registrar y Consultar Soldados (con Documento y Contactos)");
            System.out.println("4. Asignar y Consultar Labores a Soldados");
            System.out.println("5. Crear y Consultar Programas y Actividades de Entrenamiento");
            System.out.println("6. Gestión de Inventario e Insumos (Entradas/Salidas/Retornos)");
            System.out.println("0. Salir");
            System.out.print("Seleccione una opción: ");
            opcion = leerEntero();

            switch (opcion) {
                case 1 -> menuCuerposYRangos();
                case 2 -> menuUnidadesYCuarteles();
                case 3 -> menuSoldados();
                case 4 -> menuLabores();
                case 5 -> menuEntrenamiento();
                case 6 -> menuInventario();
                case 0 -> System.out.println("Cerrando sistema militar...");
                default -> System.out.println("Opción inválida.");
            }
        } while (opcion != 0);
    }

    private void menuCuerposYRangos() {
        System.out.println("\n--- CUERPOS MILITARES ---");
        cuerpos.forEach(System.out::println);
        System.out.println("\n--- RANGOS ---");
        rangos.forEach(System.out::println);
        System.out.print("\n¿Desea crear un nuevo Cuerpo Militar? (1=Sí, 0=No): ");
        if (leerEntero() == 1) {
            System.out.print("Código: "); String cod = scanner.nextLine();
            System.out.print("Nombre: "); String nom = scanner.nextLine();
            System.out.print("Descripción: "); String desc = scanner.nextLine();
            cuerpos.add(new CuerpoMilitar(cod, nom, desc));
            System.out.println("Cuerpo Militar creado con éxito.");
        }
    }

    private void menuUnidadesYCuarteles() {
        System.out.println("\n--- CUARTELES ---");
        cuarteles.forEach(System.out::println);
        System.out.println("\n--- UNIDADES MILITARES ---");
        unidades.forEach(System.out::println);
        System.out.print("\n¿Desea crear una nueva Unidad Militar? (1=Sí, 0=No): ");
        if (leerEntero() == 1) {
            System.out.print("Código: "); String cod = scanner.nextLine();
            System.out.print("Nombre: "); String nom = scanner.nextLine();
            System.out.print("Tipo (Batallón, Pelotón, Compañía, División): "); String tipo = scanner.nextLine();
            System.out.print("Dirección: "); String dir = scanner.nextLine();
            System.out.print("Objetivo: "); String obj = scanner.nextLine();
            System.out.print("Misión: "); String mis = scanner.nextLine();
            unidades.add(new UnidadMilitar(cod, nom, tipo, LocalDate.now(), dir, obj, mis, cuerpos.get(0)));
            System.out.println("Unidad Militar registrada.");
        }
    }

    private void menuSoldados() {
        System.out.println("\n--- SOLDADOS REGISTRADOS ---");
        for (Soldado s : soldados) {
            System.out.println(s);
            System.out.println("   Contactos de emergencia: " + s.getContactosEmergencia());
            System.out.println("   Labores: " + s.getLaboresAsignadas());
        }
        System.out.print("\n¿Desea registrar un nuevo Soldado? (1=Sí, 0=No): ");
        if (leerEntero() == 1) {
            System.out.print("Código Militar: "); String cod = scanner.nextLine();
            System.out.print("Primer Nombre: "); String pNom = scanner.nextLine();
            System.out.print("Primer Apellido: "); String pApe = scanner.nextLine();
            System.out.print("Número de Documento: "); String numDoc = scanner.nextLine();
            System.out.print("Tipo de Sangre: "); String rh = scanner.nextLine();
            System.out.print("Teléfono: "); String tel = scanner.nextLine();
            System.out.print("Email: "); String email = scanner.nextLine();

            DocumentoIdentidad doc = new DocumentoIdentidad(numDoc, "CC", LocalDate.now(), "Colombia", rh);
            Soldado nuevo = new Soldado(cod, pNom, "", pApe, "", LocalDate.of(2002, 5, 10),
                    "Masculino", 1.75, 70.0, "Base Militar", tel, email, LocalDate.now(),
                    doc, cuerpos.get(0), rangos.get(rangos.size() - 1));
            nuevo.setUnidadAsignada(unidades.get(0));

            System.out.println("Ingrese 2 contactos de emergencia obligatorios:");
            for (int i = 1; i <= 2; i++) {
                System.out.print("Nombre Contacto " + i + ": "); String cNom = scanner.nextLine();
                System.out.print("Parentesco: "); String par = scanner.nextLine();
                System.out.print("Teléfono: "); String cTel = scanner.nextLine();
                nuevo.agregarContactoEmergencia(new ContactoEmergencia("000" + i, cNom, "N/A", "contacto@mail.com", cTel, LocalDate.of(1980, 1, 1), par));
            }
            soldados.add(nuevo);
            System.out.println("Soldado registrado correctamente.");
        }
    }

    private void menuLabores() {
        System.out.println("\n--- LABORES DISPONIBLES ---");
        labores.forEach(System.out::println);
        System.out.print("\n¿Desea asignar una labor a un soldado? (1=Sí, 0=No): ");
        if (leerEntero() == 1) {
            System.out.print("Código de labor nueva: "); String cod = scanner.nextLine();
            System.out.print("Nombre de labor (ej. Enfermero, Armero, Conductor): "); String nom = scanner.nextLine();
            Labor nuevaLabor = new Labor(cod, nom, "Labor operativa");
            labores.add(nuevaLabor);
            soldados.get(0).agregarAsignacionLabor(new AsignacionLabor(nuevaLabor, LocalDate.now(), LocalDate.now(), null));
            System.out.println("Labor creada y asignada a " + soldados.get(0).getNombreCompleto());
        }
    }

    private void menuEntrenamiento() {
        System.out.println("\n--- PROGRAMAS Y ACTIVIDADES DE ENTRENAMIENTO ---");
        for (ProgramaEntrenamiento p : programas) {
            System.out.println(p);
            for (Actividad a : p.getActividades()) {
                System.out.println("   -> " + a);
                if (a instanceof Ejercicio ej) {
                    System.out.println("      Participantes: " + ej.getParticipaciones());
                }
            }
        }
        System.out.print("\n¿Desea agregar una Actividad de Formación? (1=Sí, 0=No): ");
        if (leerEntero() == 1) {
            System.out.print("Código actividad: "); String cod = scanner.nextLine();
            System.out.print("Nombre actividad: "); String nom = scanner.nextLine();
            System.out.print("Temática: "); String tem = scanner.nextLine();
            ActividadFormacion af = new ActividadFormacion(cod, nom, "Curso teórico", "Capacitar tropa",
                    "Académica", LocalDate.now().plusDays(10), soldados.get(0), tem, "Manual Militar", "Aprobar", "Liderazgo");
            programas.get(0).agregarActividad(af);
            System.out.println("Actividad agregada al programa.");
        }
    }

    private void menuInventario() {
        System.out.println("\n--- INVENTARIO DE INSUMOS ---");
        insumos.forEach(System.out::println);
        System.out.println("\n--- MOVIMIENTOS DE INVENTARIO ---");
        movimientos.forEach(System.out::println);

        System.out.print("\n¿Desea registrar una entrega (SALIDA) de insumo a un soldado? (1=Sí, 0=No): ");
        if (leerEntero() == 1) {
            Insumo ins = insumos.get(0);
            Soldado sol = soldados.get(0);
            Actividad act = programas.get(0).getActividades().get(0);
            System.out.print("Cantidad a entregar de " + ins.getNombre() + ": ");
            int cant = leerEntero();
            if (ins.registrarSalida(cant)) {
                movimientos.add(new MovimientoInventario("MOV-" + (movimientos.size() + 1), ins, sol, act, "SALIDA", cant, LocalDate.now()));
                System.out.println("Entrega registrada. Stock restante: " + ins.getUnidadesDisponibles());
            } else {
                System.out.println("No hay suficientes unidades en almacén.");
            }
        }
    }

    private int leerEntero() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}