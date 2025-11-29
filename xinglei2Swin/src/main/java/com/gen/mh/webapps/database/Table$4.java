package com.gen.mh.webapps.database;

import android.database.sqlite.SQLiteDatabase;
import com.gen.mh.webapps.database.Table.Blob;
import com.gen.mh.webapps.database.Table.Property;
import com.gen.mh.webapps.database.Table.SqlActionHandler;
import java.util.ArrayList;

class Table$4 implements SqlActionHandler {
    final /* synthetic */ Table this$0;
    final /* synthetic */ ArrayList val$arrayList;
    final /* synthetic */ String val$limit;
    final /* synthetic */ String val$orderBy;
    final /* synthetic */ String val$selection;
    final /* synthetic */ String[] val$selectionArgs;

    Table$4(Table table, String str, String[] strArr, String str2, String str3, ArrayList arrayList) {
        this.this$0 = table;
        this.val$selection = str;
        this.val$selectionArgs = strArr;
        this.val$orderBy = str2;
        this.val$limit = str3;
        this.val$arrayList = arrayList;
    }

    public void process(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase = sQLiteDatabase.query(Table.access$000(this.this$0), null, this.val$selection, this.val$selectionArgs, null, null, this.val$orderBy, this.val$limit);
        if (sQLiteDatabase.moveToFirst()) {
            do {
                DBModule access$500 = Table.access$500(this.this$0, sQLiteDatabase.getInt(sQLiteDatabase.getColumnIndex("ID")));
                int columnCount = sQLiteDatabase.getColumnCount();
                for (int i = 0; i < columnCount; i++) {
                    String columnName = sQLiteDatabase.getColumnName(i);
                    int type = sQLiteDatabase.getType(i);
                    if (Table.access$200(this.this$0).containsKey(columnName)) {
                        Property property = (Property) Table.access$200(this.this$0).get(columnName);
                        if (!property.primary()) {
                            if (property != null) {
                                if (type == 0) {
                                    property.set(access$500, null);
                                } else if (type == 1) {
                                    property.set(access$500, Integer.valueOf(sQLiteDatabase.getInt(i)));
                                } else if (type == 2) {
                                    property.set(access$500, Float.valueOf(sQLiteDatabase.getFloat(i)));
                                } else if (type == 3) {
                                    property.set(access$500, sQLiteDatabase.getString(i));
                                } else if (type == 4) {
                                    property.set(access$500, new Blob(sQLiteDatabase.getBlob(i)));
                                }
                            }
                        }
                    }
                }
                this.val$arrayList.add(access$500);
            } while (sQLiteDatabase.moveToNext());
        }
        sQLiteDatabase.close();
    }
}
