package Com.Keyboard.Samsung.Service;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DynamicDB extends SQLiteOpenHelper {
	
    private static final String DATABASE_NAME = "favDB";
    private static final String KEY_name = "name";
    private static final String KEY_text = "text";
    
    public DynamicDB(Context context) {
        super(context, DATABASE_NAME, null, 1);
    }

	

    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE IF NOT EXISTS clipboard(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, text TEXT)");
        db.execSQL("CREATE TABLE IF NOT EXISTS jomalat(id INTEGER PRIMARY KEY AUTOINCREMENT, name TEXT, text TEXT)");
    }

    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS clipboard");
        db.execSQL("DROP TABLE IF EXISTS jomalat");
        onCreate(db);
    }

    /* Access modifiers changed, original: 0000 */
    public void addToDataBase(String table, String name) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_name, name);
        db.insert(table, null, values);
        db.close();
    }
	public void addToDataBases(String table, String name, String text) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(KEY_name, name);
        values.put(KEY_text, text);
        db.insert(table, null, values);
        db.close();
    }
	
    public void deleteFromDB(String table, String name) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(table, "name = ?", new String[]{String.valueOf(name)});
        db.close();
    }

    public String getDB(String table, int row, int field) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT  * FROM " + table, null);
        cursor.moveToPosition(row);
        String result = cursor.getString(field);
        db.close();
        return result;
    }

    public String getById(String table, int id, int field) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + table + " WHERE id=" + id, null);
        cursor.moveToFirst();
        String result = cursor.getString(field);
        db.close();
        return result;
    }

    public int get_from_name(String table, String name, int field) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + table + " WHERE name='" + name + "'", null);
        cursor.moveToFirst();
        String result = cursor.getString(field);
        db.close();
        return Integer.valueOf(result).intValue();
    }

    public int get_Count(String table) {
        SQLiteDatabase db = getReadableDatabase();
        int size = db.rawQuery("SELECT * FROM " + table, null).getCount();
        db.close();
        return size;
    }

    public Integer search_count(String table, String word, String field) {
        return Integer.valueOf(getReadableDatabase().rawQuery("SELECT * FROM " + table + " WHERE " + field + " LIKE '%" + word + "%'", null).getCount());
    }

    public String search(String table, int row, String word) {
        Cursor cursor = getReadableDatabase().rawQuery("SELECT * FROM " + table + " WHERE name LIKE '%" + word + "%'", null);
        cursor.moveToPosition(row);
        return cursor.getString(1);
    }

    public void deleteTable(String table) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(table, null, null);
        db.close();
    }

    public String existOrNot(String query) {
        if (String.valueOf(getReadableDatabase().rawQuery("SELECT * FROM clipboard WHERE text='" + query + "'", null).getCount()).equals("0")) {
            return "0";
        }
        return "1";
    }

    public void edit(String table, String id, String name, String text) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(KEY_name, name);
        cv.put(KEY_text, text);
        db.update(table, cv, "id = ?", new String[]{id});
        db.close();
    }
}
