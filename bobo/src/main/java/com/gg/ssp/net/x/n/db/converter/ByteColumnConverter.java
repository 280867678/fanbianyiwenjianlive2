package com.gg.ssp.net.x.n.db.converter;

import android.database.Cursor;
import com.gg.ssp.net.x.n.db.sqlite.ColumnDbType;

public class ByteColumnConverter implements ColumnConverter<Byte> {
    public Object fieldValue2DbValue(Byte b) {
        return b;
    }

    @Override // com.gg.ssp.net.x.n.db.converter.ColumnConverter
    public Byte getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Byte.valueOf((byte) cursor.getInt(i));
    }

    @Override // com.gg.ssp.net.x.n.db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
