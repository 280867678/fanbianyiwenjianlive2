package com.gen.mh.webapps.database;

import android.database.sqlite.SQLiteDatabase;
import com.gen.mh.webapps.database.Table.SqlActionHandler;

class Table$3 implements SqlActionHandler {
    final /* synthetic */ Table this$0;

    Table$3(Table table) {
        this.this$0 = table;
    }

    public void process(SQLiteDatabase sQLiteDatabase) {
        Table.access$300(this.this$0, sQLiteDatabase);
    }
}
