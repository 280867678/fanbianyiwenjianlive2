package org.xutils.p121db.converter;

import android.database.Cursor;
import org.xutils.p121db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.BooleanColumnConverter */
public class BooleanColumnConverter implements ColumnConverter<Boolean> {
    @Override // org.xutils.p121db.converter.ColumnConverter
    public Boolean getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        int i2 = cursor.getInt(i);
        boolean z = true;
        if (i2 != 1) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public Object fieldValue2DbValue(Boolean bool) {
        if (bool == null) {
            return null;
        }
        return Integer.valueOf(bool.booleanValue() ? 1 : 0);
    }

    @Override // org.xutils.p121db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
