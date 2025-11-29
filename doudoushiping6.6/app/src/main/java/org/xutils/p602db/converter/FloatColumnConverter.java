package org.xutils.p602db.converter;

import android.database.Cursor;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.FloatColumnConverter */
/* loaded from: classes3.dex */
public class FloatColumnConverter implements ColumnConverter<Float> {
    public Object fieldValue2DbValue(Float f) {
        return f;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p602db.converter.ColumnConverter
    public Float getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Float.valueOf(cursor.getFloat(i));
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.REAL;
    }
}
