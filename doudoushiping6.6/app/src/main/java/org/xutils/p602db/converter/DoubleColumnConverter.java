package org.xutils.p602db.converter;

import android.database.Cursor;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.DoubleColumnConverter */
/* loaded from: classes3.dex */
public class DoubleColumnConverter implements ColumnConverter<Double> {
    public Object fieldValue2DbValue(Double d) {
        return d;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p602db.converter.ColumnConverter
    public Double getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return Double.valueOf(cursor.getDouble(i));
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.REAL;
    }
}
