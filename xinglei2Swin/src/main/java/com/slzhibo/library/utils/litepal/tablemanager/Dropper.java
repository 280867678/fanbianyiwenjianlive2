package com.slzhibo.library.utils.litepal.tablemanager;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.slzhibo.library.utils.litepal.tablemanager.model.TableModel;
import com.slzhibo.library.utils.litepal.util.BaseUtility;
import com.slzhibo.library.utils.litepal.util.Const.TableSchema;
import com.slzhibo.library.utils.litepal.util.LitePalLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

public class Dropper extends AssociationUpdater {
    private Collection<TableModel> mTableModels;

    protected void createOrUpgradeTable(SQLiteDatabase sQLiteDatabase, boolean z) {
        this.mTableModels = getAllTableModels();
        this.mDb = sQLiteDatabase;
        dropTables();
    }

    private void dropTables() {
        List findTablesToDrop = findTablesToDrop();
        dropTables(findTablesToDrop, this.mDb);
        clearCopyInTableSchema(findTablesToDrop);
    }

    private List<String> findTablesToDrop() {
        List<String> arrayList = new ArrayList();
        Cursor cursor = null;
        try {
            cursor = this.mDb.query(TableSchema.TABLE_NAME, null, null, null, null, null, null);
            if (cursor.moveToFirst()) {
                while (true) {
                    String string = cursor.getString(cursor.getColumnIndexOrThrow("name"));
                    if (shouldDropThisTable(string, cursor.getInt(cursor.getColumnIndexOrThrow("type")))) {
                        String str = AssociationUpdater.TAG;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("need to drop ");
                        stringBuilder.append(string);
                        LitePalLog.d(str, stringBuilder.toString());
                        arrayList.add(string);
                    }
                    if (!cursor.moveToNext()) {
                        break;
                    }
                }
            }
            if (cursor != null) {
            }
        } catch (Exception e) {
            e.printStackTrace();
            return arrayList;
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }
        return arrayList;
    }

    private List<String> pickTableNamesFromTableModels() {
        List<String> arrayList = new ArrayList();
        for (TableModel tableName : this.mTableModels) {
            arrayList.add(tableName.getTableName());
        }
        return arrayList;
    }

    private boolean shouldDropThisTable(String str, int i) {
        return (BaseUtility.containsIgnoreCases(pickTableNamesFromTableModels(), str) == null && i == 0) ? true : null;
    }
}
