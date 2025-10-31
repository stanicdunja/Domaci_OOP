package doctor;

public class TestDoktor {
	public static void main(String[] args) {
        Nefrolog n = new Nefrolog("Milan", "Jovanović", "Klinički centar", "3.12.2018.",65, 123456);
        Endokrinolog e = new Endokrinolog("Ana", "Petrović", "VMA", "1.7.2020.",37, 583969);
        Kardiolog k = new Kardiolog("Marko", "Stanković", "KBC Zemun", "20.5.2015.",89, 689865);

        n.prikaziSpecijalnost();
        System.out.println(n.getIme());
        System.out.println(n.getPrezime());
        System.out.println(n.getUstanova());
        System.out.println(n.getDatumZaposljavanja());
        System.out.println(n.getBrojPacijenata());
        System.out.println(n.getBrojLicence());

        e.prikaziSpecijalnost();
        System.out.println(e.getIme());
        System.out.println(e.getPrezime());
        System.out.println(e.getUstanova());
        System.out.println(e.getDatumZaposljavanja());
        System.out.println(e.getBrojPacijenata());
        System.out.println(e.getBrojLicence());
        
        k.prikaziSpecijalnost();
        System.out.println(k.getIme());
        System.out.println(k.getPrezime());
        System.out.println(k.getUstanova());
        System.out.println(k.getDatumZaposljavanja());
        System.out.println(k.getBrojPacijenata());
        System.out.println(k.getBrojLicence());
    }

}
