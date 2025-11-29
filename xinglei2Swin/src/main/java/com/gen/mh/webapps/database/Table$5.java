package com.gen.mh.webapps.database;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.gen.mh.webapps.database.Table.Blob;
import com.gen.mh.webapps.database.Table.Property;
import com.gen.mh.webapps.database.Table.SqlActionHandler;
import java.util.Iterator;

class Table$5 implements SqlActionHandler {
    final /* synthetic */ Table this$0;
    final /* synthetic */ DBModule val$module;

    Table$5(Table table, DBModule dBModule) {
        this.this$0 = table;
        this.val$module = dBModule;
    }

    public void process(SQLiteDatabase sQLiteDatabase) {
        Class cls = Blob.class;
        ContentValues contentValues;
        Iterator it;
        Property property;
        Object obj;
        if (this.val$module.getID() == -1) {
            contentValues = new ContentValues();
            it = Table.access$400(this.this$0).iterator();
            while (it.hasNext()) {
                property = (Property) it.next();
                if (!property.primary()) {
                    obj = property.get(this.val$module);
                    if (obj == null) {
                        contentValues.putNull(property.getName());
                    } else if (Integer.class.isInstance(obj)) {
                        contentValues.put(property.getName(), Integer.valueOf(((Integer) obj).intValue()));
                    } else if (Float.class.isInstance(obj)) {
                        contentValues.put(property.getName(), Float.valueOf(((Float) obj).floatValue()));
                    } else if (String.class.isInstance(obj)) {
                        contentValues.put(property.getName(), (String) obj);
                    } else if (cls.isInstance(obj)) {
                        contentValues.put(property.getName(), ((Blob) obj).buffer);
                    }
                }
            }
            sQLiteDatabase.insert(Table.access$000(this.this$0), null, contentValues);
            sQLiteDatabase = sQLiteDatabase.query(Table.access$000(this.this$0), new String[]{"ID"}, null, null, null, null, " ID DESC", "1");
            if (sQLiteDatabase.moveToFirst()) {
                this.val$module.ID = sQLiteDatabase.getInt(0);
                Table.access$600(this.this$0, this.val$module);
            }
            sQLiteDatabase.close();
            return;
        }
        contentValues = new ContentValues();
        it = Table.access$400(this.this$0).iterator();
        while (it.hasNext()) {
            property = (Property) it.next();
            if (!property.primary()) {
                obj = property.get(this.val$module);
                if (obj == null) {
                    contentValues.putNull(property.getName());
                } else if (Integer.class.isInstance(obj)) {
                    contentValues.put(property.getName(), Integer.valueOf(((Integer) obj).intValue()));
                } else if (Float.class.isInstance(obj)) {
                    contentValues.put(property.getName(), Float.valueOf(((Float) obj).floatValue()));
                } else if (String.class.isInstance(obj)) {
                    contentValues.put(property.getName(), (String) obj);
                } else if (cls.isInstance(obj)) {
                    contentValues.put(property.getName(), ((Blob) obj).buffer);
                }
            }
        }
        String access$000 = Table.access$000(this.this$0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ID=");
        stringBuilder.append(this.val$module.getID());
        sQLiteDatabase.update(access$000, contentValues, stringBuilder.toString(), null);
    }
}
