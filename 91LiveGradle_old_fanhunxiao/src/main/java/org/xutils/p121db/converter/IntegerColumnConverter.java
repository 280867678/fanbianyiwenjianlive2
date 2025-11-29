package org.xutils.p121db.converter;

import android.database.Cursor;
import org.xutils.p121db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.IntegerColumnConverter */
public class IntegerColumnConverter implements ColumnConverter<Integer> {
    public Object fieldValue2DbValue(Integer num) {
        return num;
    }

    @Override // org.xutils.p121db.converter.ColumnConverter
    public Integer getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Integer.valueOf(cursor.getInt(i));
    }

    @Override // org.xutils.p121db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
