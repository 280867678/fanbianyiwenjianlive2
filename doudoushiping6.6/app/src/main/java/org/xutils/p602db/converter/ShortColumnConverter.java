package org.xutils.p602db.converter;

import android.database.Cursor;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.ShortColumnConverter */
/* loaded from: classes3.dex */
public class ShortColumnConverter implements ColumnConverter<Short> {
    public Object fieldValue2DbValue(Short sh) {
        return sh;
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public Short getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Short.valueOf(cursor.getShort(i));
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
