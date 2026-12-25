package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import Com.Keyboard.Samsung.Service.DynamicDB;
import android.app.Activity;
import android.app.AlertDialog.Builder;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.List;

public class JomalatAdd extends Activity {
    JomalatAdapter adapter;
    List<String> content = new ArrayList();
    DynamicDB db;
    int dbSize;
    Typeface irsans;
    String jomalatTable = "jomalat";
    ListView listview;
    
    List<String> values = new ArrayList();

    public class JomalatAdapter extends BaseAdapter {
        List<String> content;
        Context context;
        List<String> data;
        DynamicDB db;
        private LayoutInflater inflater = null;
        
        public JomalatAdapter(Context context, List<String> data, List<String> content) {
            this.context = context;
            this.data = data;
            this.content = content;
            this.inflater = (LayoutInflater) context.getSystemService("layout_inflater");
            this.db = new DynamicDB(context);
        }

        public int getCount() {
            return this.data.size();
        }

        public Object getItem(int position) {
            return this.data.get(position);
        }

        public long getItemId(int position) {
            return (long) position;
        }

        public View getView(final int position, View convertView, ViewGroup parent) {
            View vi = convertView;
            if (vi == null) {
                vi = this.inflater.inflate(R.layout.jomalat_row, null);
            }
            TextView name_txt = (TextView) vi.findViewById(R.id.name_txt);
            TextView text_txt = (TextView) vi.findViewById(R.id.text_txt);
            ImageView edit_img = (ImageView) vi.findViewById(R.id.edit_img);
            ImageView delete_img = (ImageView) vi.findViewById(R.id.delete_img);
            
            name_txt.setText((CharSequence) this.data.get(position));
            text_txt.setText((CharSequence) this.content.get(position));
            edit_img.setOnClickListener(new OnClickListener() {
                public void onClick(View v) {
                    JomalatAdd.this.editJomalat(position);
                }
            });
            delete_img.setOnClickListener(new OnClickListener() {
                public void onClick(View v) {
                    Builder deleteDialog = new Builder(JomalatAdd.this);
                    deleteDialog.setTitle("حذف جمله");
                    deleteDialog.setMessage("آیا مطمئن هستید؟");
                    deleteDialog.setPositiveButton("انصراف", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface dialog, int which) {
                        }
                    });
                    deleteDialog.setNegativeButton("بله", new DialogInterface.OnClickListener() {
                        public void onClick(DialogInterface arg0, int arg1) {
                            JomalatAdapter.this.db.deleteFromDB(JomalatAdd.this.jomalatTable, (String) JomalatAdapter.this.data.get(position));
                            Toast.makeText(JomalatAdapter.this.context, "حذف شد", 0).show();
                            JomalatAdapter.this.updateList();
                        }
                    });
                    deleteDialog.show();
                }
            });
            vi.setOnClickListener(new OnClickListener() {
                public void onClick(View v) {
                }
            });
            return vi;
        }

        public void updateList() {
            JomalatAdd.this.values.clear();
            this.content.clear();
            JomalatAdd.this.readAll();
            notifyDataSetChanged();
        }
    }

    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.jomalat_add);
        
		
		
        this.db = new DynamicDB(this);
        this.listview = (ListView) findViewById(R.id.listview);
        this.dbSize = this.db.get_Count(this.jomalatTable);
        readAll();
        this.adapter = new JomalatAdapter(this, this.values, this.content);
        this.listview.setAdapter(this.adapter);
    }

    public void addJomalat() {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.add_jomlat_dialog);
        final EditText onvan_txt = (EditText) dialog.findViewById(R.id.onvan_txt);
        final EditText text_txt = (EditText) dialog.findViewById(R.id.text_txt);
        onvan_txt.setTypeface(this.irsans);
        text_txt.setTypeface(this.irsans);
        ((Button) dialog.findViewById(R.id.register_btn)).setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                JomalatAdd.this.db.addToDataBases(JomalatAdd.this.jomalatTable, onvan_txt.getText().toString(), text_txt.getText().toString());
                Toast.makeText(JomalatAdd.this.getApplicationContext(), "اضافه شد.", 1).show();
                JomalatAdd.this.updateList();
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void editJomalat(int position) {
        final Dialog dialog = new Dialog(this);
        dialog.requestWindowFeature(1);
        dialog.setContentView(R.layout.add_jomlat_dialog);
        final EditText onvan_txt = (EditText) dialog.findViewById(R.id.onvan_txt);
        final EditText text_txt = (EditText) dialog.findViewById(R.id.text_txt);
        onvan_txt.setTypeface(this.irsans);
        text_txt.setTypeface(this.irsans);
        int id = this.db.get_from_name(this.jomalatTable, this.listview.getItemAtPosition(position).toString(), 0);
        final String onvan = this.db.getById(this.jomalatTable, id, 1);
        String text = this.db.getById(this.jomalatTable, id, 2);
        onvan_txt.setText(onvan);
        text_txt.setText(text);
        ((Button) dialog.findViewById(R.id.register_btn)).setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                JomalatAdd.this.db.deleteFromDB(JomalatAdd.this.jomalatTable, onvan);
                JomalatAdd.this.db.addToDataBases(JomalatAdd.this.jomalatTable, onvan_txt.getText().toString(), text_txt.getText().toString());
                Toast.makeText(JomalatAdd.this.getApplicationContext(), "ویرایش شد.", 1).show();
                JomalatAdd.this.updateList();
                dialog.dismiss();
            }
        });
        dialog.show();
    }

    public void test(View v) {
        addJomalat();
    }

    public void readAll() {
        this.dbSize = this.db.get_Count(this.jomalatTable);
        for (int j = this.dbSize; j >= 1; j--) {
            this.values.add(this.db.getDB(this.jomalatTable, j - 1, 1));
            this.content.add(this.db.getDB(this.jomalatTable, j - 1, 2));
        }
    }

    public void updateList() {
        this.values.clear();
        this.content.clear();
        readAll();
        this.adapter.notifyDataSetChanged();
    }
}
