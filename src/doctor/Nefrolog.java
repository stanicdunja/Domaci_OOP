package doctor;

public class Nefrolog extends Doktor {
	
	public int brojPacijenata;
	public int brojLicence;
	
	public Nefrolog (String ime, String prezime, String ustanova, String datumZaposljavanja, int brojPacijenata, int brojLicence) {
		super(ime, prezime, ustanova, datumZaposljavanja);
		this.brojPacijenata = brojPacijenata;
		this.brojLicence = brojLicence;
	}

	public int getBrojPacijenata() {
		return brojPacijenata;
	}

	public void setBrojPregleda(int brojPregleda) {
		this.brojPacijenata = brojPacijenata;
	}

	public int getBrojLicence() {
		return brojLicence;
	}

	public void setBrojLicence(int brojLicence) {
		this.brojLicence = brojLicence;
	}
	
	public void prikaziSpecijalnost() {
	    System.out.println("Specijalnost: Nefrolog");
	}
}

