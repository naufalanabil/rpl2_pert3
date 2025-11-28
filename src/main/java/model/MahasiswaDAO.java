package model;

import java.util.ArrayList;
import java.util.List;

public class MahasiswaDAO {
    private List<ModelMahasiswa> dataMahasiswa = new ArrayList<>();
    
    public MahasiswaDAO() {
        // Data dummy
        dataMahasiswa.add(new ModelMahasiswa(1, "51422215", "John Doe", 3, 3.5f));
        dataMahasiswa.add(new ModelMahasiswa(2, "51422216", "Jane Smith", 5, 3.8f));
    }
    
    public List<ModelMahasiswa> getAllMahasiswa() {
        return dataMahasiswa;
    }
    
    public void addMahasiswa(ModelMahasiswa mhs) {
        // Cari ID terbesar + 1
        int maxId = dataMahasiswa.stream().mapToInt(ModelMahasiswa::getId).max().orElse(0);
        mhs.setId(maxId + 1);
        dataMahasiswa.add(mhs);
    }
    
    public void updateMahasiswa(ModelMahasiswa mhsUpdate) {
        for (int i = 0; i < dataMahasiswa.size(); i++) {
            ModelMahasiswa mhs = dataMahasiswa.get(i);
            if (mhs.getId() == mhsUpdate.getId()) {
                // Update data kecuali NPM
                mhs.setNama(mhsUpdate.getNama());
                mhs.setSemester(mhsUpdate.getSemester());
                mhs.setIpk(mhsUpdate.getIpk());
                break;
            }
        }
    }
    
    public void deleteMahasiswa(int id) {
        dataMahasiswa.removeIf(mhs -> mhs.getId() == id);
    }
}