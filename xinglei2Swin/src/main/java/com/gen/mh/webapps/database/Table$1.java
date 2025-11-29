package com.gen.mh.webapps.database;

import android.database.sqlite.SQLiteDatabase;
import com.gen.mh.webapps.database.Table.SqlActionHandler;

class Table$1 implements SqlActionHandler {
    final /* synthetic */ Table this$0;

    Table$1(Table table) {
        this.this$0 = table;
    }

    public void process(SQLiteDatabase sQLiteDatabase) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DROP TABLE IF EXISTS ");
        stringBuilder.append(Table.access$000(this.this$0));
        sQLiteDatabase.execSQL(stringBuilder.toString());
    }
}
