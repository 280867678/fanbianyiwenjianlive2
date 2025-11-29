package com.gen.mh.webapps.database;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.gen.mh.webapps.database.Table.SqlActionHandler;

class Table$6 implements SqlActionHandler {
    final /* synthetic */ Table this$0;
    final /* synthetic */ DBModule val$module;
    final /* synthetic */ int[] val$result;

    Table$6(Table table, DBModule dBModule, int[] iArr) {
        this.this$0 = table;
        this.val$module = dBModule;
        this.val$result = iArr;
    }

    public void process(SQLiteDatabase sQLiteDatabase) {
        if (this.val$module.getID() != -1) {
            ContentValues contentValues = new ContentValues();
            int[] iArr = this.val$result;
            String access$000 = Table.access$000(this.this$0);
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ID=");
            stringBuilder.append(this.val$module.getID());
            iArr[0] = sQLiteDatabase.delete(access$000, stringBuilder.toString(), null);
            this.val$module.ID = -1;
        }
    }
}
