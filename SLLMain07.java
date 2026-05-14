public class SLLMain07 {
  public static void main(String[] args) {
    SingleLinkedList07 sll = new SingleLinkedList07();

    Mahasiswa07 mhs1 = new Mahasiswa07("11", "Alvaro", "1A", 3.50);
    Mahasiswa07 mhs2 = new Mahasiswa07("12", "Bimon", "2B", 3.60);
    Mahasiswa07 mhs3 = new Mahasiswa07("13", "Cintia", "3C", 3.70);
    Mahasiswa07 mhs4 = new Mahasiswa07("14", "Dirga", "4D", 3.80);

    sll.print();
    sll.addFirst(mhs4);
    sll.print();
    sll.addLast(mhs1);
    sll.print();
    sll.insertAfter("Dirga",mhs3);
    sll.insertAt(2, mhs2);
    sll.print();
  }
}