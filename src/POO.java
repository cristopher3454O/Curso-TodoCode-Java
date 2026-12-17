public class POO {
    static void main() {
        Alumno alumno1 = new Alumno();
        Alumno alumno2 = new Alumno(5, "Cristopher", "Breceda");
        System.out.println("============================================");

        System.out.println("La id del alumno 2 es: "+ alumno2.getId());
        System.out.println("El nombre es: " + alumno2.getNombre());
        System.out.println("El apellido es: "+ alumno2.getApellido());

        alumno1.setId(8);
        alumno1.setNombre("Alexander");
        alumno1.setApellido("Lerma");
        System.out.println("============================================");
        System.out.println("La id del alumno 1 es: "+ alumno1.getId());
        System.out.println("El nombre es: " + alumno1.getNombre());
        System.out.println("El apellido es: "+ alumno1.getApellido());

        alumno2.setId(35);
    }
}
