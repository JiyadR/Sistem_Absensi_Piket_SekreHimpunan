package table;

import java.util.List;
import javax.swing.table.AbstractTableModel;

import model.Piket;

public class PiketTableModel extends AbstractTableModel {

    private List<Piket> list;

    private final String[] columnNames = {
        "ID", "Tanggal", "Nama", "NIM", "Divisi", 
        "Jam Mulai", "Jam Selesai", "Durasi (menit)", "Status"
    };

    public PiketTableModel(List<Piket> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return columnNames.length;
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column];
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {

        Piket p = list.get(rowIndex);

        switch (columnIndex) {
            case 0: return p.getId();
            case 1: return p.getTanggal().toString();
            case 2: return p.getMahasiswa().getNama();
            case 3: return p.getMahasiswa().getNim();
            case 4: return p.getMahasiswa().getDivisi();
            case 5: return p.getJamMulai().toString();
            case 6: return p.getJamSelesai().toString();
            case 7: return p.getDurasi();
            case 8: return p.getStatus();
            default: return null;
        }
    }

    public void setList(List<Piket> list) {
        this.list = list;
        fireTableDataChanged(); 
    }

    public Piket getPiketAt(int row) {
        return list.get(row);
    }
}
