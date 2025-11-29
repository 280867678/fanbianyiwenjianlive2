package org.xutils.p121db.converter;

import android.database.Cursor;
import org.xutils.p121db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.FloatColumnConverter */
public class FloatColumnConverter implements ColumnConverter<Float> {
    public Object fieldValue2DbValue(Float f) {
        return f;
    }

    @Override // org.xutils.p121db.converter.ColumnConverter
    public Float getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Float.valueOf(cursor.getFloat(i));
    }

    @Override // org.xutils.p121db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.REAL;
    }
}
