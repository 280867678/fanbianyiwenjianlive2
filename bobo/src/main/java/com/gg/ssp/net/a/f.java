package com.gg.ssp.net.a;

import android.database.Cursor;
import com.gg.ssp.net.x.n.db.converter.ColumnConverter;
import com.gg.ssp.net.x.n.db.sqlite.ColumnDbType;

/* compiled from: DownloadStateConverter */
public class f implements ColumnConverter<e> {
    /* renamed from: a */
    public e getFieldValue(Cursor cursor, int i) {
        return e.a(cursor.getInt(i));
    }

    /* renamed from: a */
    public Object fieldValue2DbValue(e eVar) {
        return Integer.valueOf(eVar.a());
    }

    @Override // com.gg.ssp.net.x.n.db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
