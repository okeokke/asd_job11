import org.w3c.dom.Node;

public class SingleLinkedList07 {
  NodeMahasiswa07 head;
  NodeMahasiswa07 tail;
  
  boolean isEmpty() {
    return (head == null);
  }

  public void print(){
    if (!isEmpty()){
      NodeMahasiswa07 tmp = head;
      System.out.println("Isi Linked List:\t");
      while (tmp!=null) {
        tmp.data.tampilInformasi();
        tmp = tmp.next;
      }
      System.out.println("");
    } else {
      System.out.println("Linked List Kosong");
    }
  }

  public void addFirst(Mahasiswa07 input) {
    NodeMahasiswa07 ndInput = new NodeMahasiswa07(input, null);
    if (isEmpty()) {
      head = ndInput;
      tail = ndInput;
    } else {
      ndInput.next = head;
      head = ndInput;
    }
  }

  public void addLast(Mahasiswa07 input) {
    NodeMahasiswa07 ndInput = new NodeMahasiswa07(input, null);
    if (isEmpty()) {
      head = ndInput;
      tail = ndInput;
    } else {
      tail.next = ndInput;
      tail = ndInput;
    }
  }

  public void insertAfter(String key, Mahasiswa07 input) {
    NodeMahasiswa07 ndInput = new NodeMahasiswa07(input, null);
    NodeMahasiswa07 temp = head;
    do {
      if (temp.data.nama.equalsIgnoreCase(key)) {
        ndInput.next = temp.next;
        temp.next = ndInput;
        if (ndInput.next == null) {
          tail = ndInput;
        }
        break;
      }
      temp = temp.next;
    } while (temp != null);
  }

  public void insertAt(int index, Mahasiswa07 input) {
    if (index < 0) {
      System.out.println("Indeks salah");
    } else if (index == 0) {
      addFirst(input);
    } else {
      NodeMahasiswa07 temp = head;
      for (int i = 0; i < index - 1; i++) {
        temp = temp.next;
      }
      temp.next = new NodeMahasiswa07(input, temp.next);
      if (temp.next.next == null) {
        tail = temp.next;
      }
    }
  }

  public void getData(int index) {
    NodeMahasiswa07 tmp = head;
    for (int i = 0; i < index; i++) {
      tmp = tmp.next;
    }
    tmp.data.tampilInformasi();
  }

  public int indexOf(String key) {
    NodeMahasiswa07 tmp = head;
    int index = 0;
    while (tmp != null && tmp.data.nama.equalsIgnoreCase(key)) {
      tmp = tmp.next;
      index++;
    }

    if (tmp==null) {
      return -1;
    } else {
      return index;
    }
 
  }

  public void removeFirst() {
    if (isEmpty()) {
      System.out.println("Linked list masih kosong, tidak dapat dihapus");
    } else if (head == tail) {
      head = tail = null;
    } else {
      head = head.next;
    }
  }

  public void removeLast() {
    if (isEmpty()) {
      System.out.println("Linked list masih kosong, tidak dapat dihapus");
    } else if (head == tail) {
      head = tail = null;
    } else {
      NodeMahasiswa07 tmp = head;
      while (tmp.next != tail) {
        tmp = tmp.next;
      }
      tmp.next = null;
      tail = tmp;
    }
  }

  public void remove(String key) {
    if (isEmpty()) {
      System.out.println("Linked list masih kosong, tidak dapat dihapus");
      return;
    } else {
      NodeMahasiswa07 tmp = head;
      while (tmp !=null){
        if ((tmp.data.nama.equalsIgnoreCase(key)) && (tmp == head)) {
          this.removeFirst();
          break;
        } else if (tmp.data.nama.equalsIgnoreCase(key)) {
          tmp.next = tmp.next.next;
          if (tmp.next == null){
            tail = tmp;
          }
          break;
        }
        tmp = tmp.next;
      }
    }
  }

  public void removeAt(int index) {
    if (index==0){
      removeFirst();
    } else {
      NodeMahasiswa07 tmp = head;
      for (int i = 0; i < index - 1; i++) {
        tmp = tmp.next;
      }
      tmp.next = tmp.next.next;
      if (tmp.next == null) {
        tail = tmp;
      }
    }
  }
}