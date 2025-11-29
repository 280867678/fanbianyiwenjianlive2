package com.gg.ssp.net.x.n.db;

import android.database.Cursor;
import com.gg.ssp.net.x.n.db.table.ColumnEntity;
import com.gg.ssp.net.x.n.db.table.DbModel;
import com.gg.ssp.net.x.n.db.table.TableEntity;
import java.util.LinkedHashMap;

/* access modifiers changed from: package-private */
public final class CursorUtils {
    CursorUtils() {
    }

    public static <T> T getEntity(TableEntity<T> tableEntity, Cursor cursor) {
        T createEntity = tableEntity.createEntity();
        LinkedHashMap<String, ColumnEntity> columnMap = tableEntity.getColumnMap();
        int columnCount = cursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            ColumnEntity columnEntity = columnMap.get(cursor.getColumnName(i));
            if (columnEntity != null) {
                columnEntity.setValueFromCursor(createEntity, cursor, i);
            }
        }
        return createEntity;
    }

    public static DbModel getDbModel(Cursor cursor) {
        DbModel dbModel = new DbModel();
        int columnCount = cursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            dbModel.add(cursor.getColumnName(i), cursor.getString(i));
        }
        return dbModel;
    }
}
