public class Mahasiswa07 {
	public String nim;
	public String nama;
	public String kelas;
	public double ipk;

	public Mahasiswa07() {
	}

	public Mahasiswa07(String nm, String name, String kls, double ip) {
		this.nim = nm;
		this.nama = name;
		this.kelas = kls;
		this.ipk = ip;
	}

	public void tampilInformasi() {
		System.out.println(this.nama+"\t"+this.nim+"\t"+this.kelas+"\t"+this.ipk);
	}
}
