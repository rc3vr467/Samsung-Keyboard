package Com.Keyboard.Samsung.Activity;

import Com.Keyboard.Samsung.R;
import Com.Keyboard.Samsung.Service.DynamicDB;
import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.List;

public class EditJomlat extends Activity {
    DynamicDB db;
    Typeface irsans;
    String jomalatTable = "jomalat";
    
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView((int) R.layout.edit_jomlat);
		
		
		
        this.db = new DynamicDB(this);
        ListView listView = (ListView) findViewById(R.id.list);
        List<String> values = new ArrayList();
        for (int i = this.db.get_Count(this.jomalatTable) - 1; i > 0; i--) {
            values.add(this.db.getDB(this.jomalatTable, i, 1));
        }
        listView.setAdapter(new JomalatAdapter(this, values));
    }
}
