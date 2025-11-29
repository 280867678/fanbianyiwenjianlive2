package com.gen.mh.webapps.database;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.gen.mh.webapps.database.Table.Blob;
import com.gen.mh.webapps.database.Table.Property;
import com.gen.mh.webapps.database.Table.SqlActionHandler;
import java.util.ArrayList;
import java.util.Iterator;

class Table$2 implements SqlActionHandler {
    final /* synthetic */ Table this$0;

    Table$2(Table table) {
        this.this$0 = table;
    }

    public void process(SQLiteDatabase sQLiteDatabase) {
        Cursor query = sQLiteDatabase.query(Table.access$000(this.this$0), null, null, null, null, null, null);
        ArrayList arrayList = new ArrayList();
        while (query.moveToNext()) {
            try {
                DBModule dBModule = (DBModule) Table.access$100(this.this$0).newInstance();
                int columnCount = query.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = query.getColumnName(i);
                    if (columnName != "ID") {
                        if (Table.access$200(this.this$0).containsKey(columnName)) {
                            Property property = (Property) Table.access$200(this.this$0).get(columnName);
                            int type = query.getType(i);
                            if (type == property.getType()) {
                                if (type == 1) {
                                    property.set(dBModule, Integer.valueOf(query.getInt(i)));
                                } else if (type == 2) {
                                    property.set(dBModule, Float.valueOf(query.getFloat(i)));
                                } else if (type == 3) {
                                    property.set(dBModule, query.getString(i));
                                } else if (type == 4) {
                                    property.set(dBModule, new Blob(query.getBlob(i)));
                                }
                            }
                        }
                    }
                }
                arrayList.add(dBModule);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            } catch (InstantiationException e2) {
                e2.printStackTrace();
            }
        }
        query.close();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DROP TABLE IF EXISTS ");
        stringBuilder.append(Table.access$000(this.this$0));
        sQLiteDatabase.execSQL(stringBuilder.toString());
        Table.access$300(this.this$0, sQLiteDatabase);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            DBModule dBModule2 = (DBModule) it.next();
            ContentValues contentValues = new ContentValues();
            Iterator it2 = Table.access$400(this.this$0).iterator();
            while (it2.hasNext()) {
                Property property2 = (Property) it2.next();
                Object obj = property2.get(dBModule2);
                if (obj == null) {
                    contentValues.putNull(property2.getName());
                } else if (Integer.class.isInstance(obj)) {
                    contentValues.put(property2.getName(), Integer.valueOf(((Integer) obj).intValue()));
                } else if (Float.class.isInstance(obj)) {
                    contentValues.put(property2.getName(), Float.valueOf(((Float) obj).floatValue()));
                } else if (String.class.isInstance(obj)) {
                    contentValues.put(property2.getName(), (String) obj);
                } else if (Blob.class.isInstance(obj)) {
                    contentValues.put(property2.getName(), ((Blob) obj).buffer);
                }
            }
            sQLiteDatabase.insert(Table.access$000(this.this$0), null, contentValues);
        }
    }
}
