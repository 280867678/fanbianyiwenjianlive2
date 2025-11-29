package org.xutils.p602db.converter;

import android.database.Cursor;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.LongColumnConverter */
/* loaded from: classes3.dex */
public class LongColumnConverter implements ColumnConverter<Long> {
    public Object fieldValue2DbValue(Long l) {
        return l;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p602db.converter.ColumnConverter
    public Long getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Long.valueOf(cursor.getLong(i));
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
