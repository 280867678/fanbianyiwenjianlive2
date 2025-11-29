package org.xutils.p602db;

import android.database.Cursor;
import java.util.LinkedHashMap;
import org.xutils.p602db.table.ColumnEntity;
import org.xutils.p602db.table.DbModel;
import org.xutils.p602db.table.TableEntity;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: org.xutils.db.a */
/* loaded from: classes3.dex */
public final class C21583a {
    C21583a() {
    }

    /* renamed from: a */
    public static <T> T m946a(TableEntity<T> tableEntity, Cursor cursor) throws Throwable {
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

    /* renamed from: a */
    public static DbModel m947a(Cursor cursor) {
        DbModel dbModel = new DbModel();
        int columnCount = cursor.getColumnCount();
        for (int i = 0; i < columnCount; i++) {
            dbModel.add(cursor.getColumnName(i), cursor.getString(i));
        }
        return dbModel;
    }
}
