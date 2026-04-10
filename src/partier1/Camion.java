package partier1;

class Camion extends Vehicule {
    private double chargeMax;

    public Camion(String matricule, String marque, double chargeMax) {
        super(matricule, marque);
        this.chargeMax = chargeMax;
    }
    public void stationner() {
        System.out.println("Le camion se gare dans une zone pour véhicules lourds.");
    }
    public void afficher() {
        super.afficher();
        System.out.println("Charge maximale : " + chargeMax + " tonnes");
    }
}