package partier1;

public class TestParking {
    public static void main(String[] args) {

        // a Tableau polymorphe
        Vehicule[] v = new Vehicule[4];

        // b Initialisation
        v[0] = new Voiture("A123", "Toyota", 4);
        v[1] = new Voiture("B456", "BMW", 5);
        v[2] = new Moto("C789", "Yamaha", true);
        v[3] = new Camion("D012", "MAN", 12);

        // c Parcours et appel méthodes
        for (Vehicule veh : v) {
            veh.stationner();
            veh.afficher();
            System.out.println("------------------");
        }

        // d Afficher uniquement les voitures
        System.out.println("Les voitures");
        for (Vehicule veh : v) {
            if (veh instanceof Voiture) {
                veh.afficher();
                System.out.println("------------------");
            }
        }

        // e. Downcasting
        Vehicule x = new Moto("11C22", "Yamaha", true);

        if (x instanceof Voiture) {
            Voiture v1 = (Voiture) x;
            System.out.println("Downcasting réussi !");
        } else {
            System.out.println("Conversion impossible !");
        }
           
        }
    }
