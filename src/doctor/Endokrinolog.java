package doctor;

public class Endokrinolog extends Doktor{

	private int brojPacijenata;
	private int brojLicence;
	
	public Endokrinolog(String ime, String prezime, String ustanova, String datumZaposljavanja, int brojPacijenata, int brojLicence) {
		super(ime, prezime, ustanova, datumZaposljavanja);
		this.brojPacijenata = brojPacijenata;
		this.brojLicence = brojLicence;
	}

	public int getBrojPacijenata() {
		return brojPacijenata;
	}

	public void setBrojPacijenata(int brojPacijenata) {
		this.brojPacijenata = brojPacijenata;
	}

	public int getBrojLicence() {
		return brojLicence;
	}

	public void setBrojLicence(int brojLicence) {
		this.brojLicence = brojLicence;
	}
	
	public void prikaziSpecijalnost() {
	    System.out.println("Specijalnost: Endokrinolog");
	}

}
