package com.gg.ssp.net.x.n.db.converter;

import android.database.Cursor;
import com.gg.ssp.net.x.n.db.sqlite.ColumnDbType;

public class ShortColumnConverter implements ColumnConverter<Short> {
    public Object fieldValue2DbValue(Short sh) {
        return sh;
    }

    @Override // com.gg.ssp.net.x.n.db.converter.ColumnConverter
    public Short getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Short.valueOf(cursor.getShort(i));
    }

    @Override // com.gg.ssp.net.x.n.db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
