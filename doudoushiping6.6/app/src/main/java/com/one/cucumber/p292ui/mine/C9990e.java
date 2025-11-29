package com.one.cucumber.p292ui.mine;

import android.database.Cursor;
import org.xutils.p602db.converter.ColumnConverter;
import org.xutils.p602db.sqlite.ColumnDbType;

/* renamed from: com.one.cucumber.ui.mine.e */
/* loaded from: classes4.dex */
public class C9990e implements ColumnConverter<DownloadState> {
    /* JADX WARN: Can't rename method to resolve collision */
    @Override // org.xutils.p602db.converter.ColumnConverter
    public DownloadState getFieldValue(Cursor cursor, int i) {
        return DownloadState.valueOf(cursor.getInt(i));
    }

    public Object fieldValue2DbValue(DownloadState downloadState) {
        return Integer.valueOf(downloadState.value());
    }

    @Override // org.xutils.p602db.converter.ColumnConverter
    public ColumnDbType getColumnDbType() {
        return ColumnDbType.INTEGER;
    }
}
