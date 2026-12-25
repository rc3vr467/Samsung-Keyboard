package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import Com.Keyboard.Samsung.Service.DynamicDB;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import java.util.List;

public class JomalatAdapter extends BaseAdapter {
    private static LayoutInflater inflater = null;
    Context context;
    List<String> data;
    DynamicDB db;
    LinearLayout linearLayout;
    
    public JomalatAdapter(Context context, List<String> data) {
        this.context = context;
        this.data = data;
        inflater = (LayoutInflater) context.getSystemService("layout_inflater");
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
            vi = inflater.inflate(R.layout.jomalat_row, null);
        }
        TextView name_txt = (TextView) vi.findViewById(R.id.name_txt);
        ImageView edit_img = (ImageView) vi.findViewById(R.id.edit_img);
        ImageView delete_img = (ImageView) vi.findViewById(R.id.delete_img);
        
        name_txt.setText((CharSequence) this.data.get(position));
        edit_img.setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                Intent intent = new Intent(JomalatAdapter.this.context, EditJomlat.class);
                intent.setFlags(268435456);
                JomalatAdapter.this.context.startActivity(intent);
            }
        });
        delete_img.setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                JomalatAdapter.this.db.deleteFromDB("jomalat", (String) JomalatAdapter.this.data.get(position));
                Toast.makeText(JomalatAdapter.this.context, "حذف شد", 0).show();
            }
        });
        vi.setOnClickListener(new OnClickListener() {
            public void onClick(View v) {
                Toast.makeText(JomalatAdapter.this.context, (CharSequence) JomalatAdapter.this.data.get(position), 0).show();
            }
        });
        return vi;
    }
}
