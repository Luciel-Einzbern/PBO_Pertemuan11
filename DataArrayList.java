package databaseMahasiswa;

import java.util.ArrayList;
public class DataArrayList {
	private ArrayList<Mahasiswa> listMahasiswa;

    public DataArrayList() {
        listMahasiswa = new ArrayList<>();
    }

    public void tambahData(Mahasiswa mhs) {
        listMahasiswa.add(mhs);
    }

    public void hapusData(int index) {
        if (index >= 0 && index < listMahasiswa.size()) {
            listMahasiswa.remove(index);
        }
    }

    public ArrayList<Mahasiswa> getList() {
        return listMahasiswa;
    }
}