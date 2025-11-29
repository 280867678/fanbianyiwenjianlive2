package org.xutils.p602db.converter;

import android.database.Cursor;
import java.sql.Date;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: org.xutils.db.converter.SqlDateColumnConverter */
/* loaded from: classes3.dex */
public class SqlDateColumnConverter implements ColumnConverter<Date> {
    @Override // org.xutils.p602db.converter.ColumnConverter
    public Date getFieldValue(Cursor cursor, int i) {
        if (cursor.isNull(i)) {
            return null;
        }
        return new Date(cursor.getLong(i));
    }

    public Object fieldValue2DbValue(Date date) {
        if (date == null) {
            return null;
        }
        return Long.valueOf(date.getTime());
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
