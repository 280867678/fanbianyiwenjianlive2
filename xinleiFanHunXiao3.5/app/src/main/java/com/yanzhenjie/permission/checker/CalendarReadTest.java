package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CalendarContract;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.yanzhenjie.permission.checker.PermissionTest;

/* loaded from: classes10.dex */
class CalendarReadTest implements PermissionTest {
    private ContentResolver mResolver;

    /* JADX INFO: Access modifiers changed from: package-private */
    public CalendarReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(CalendarContract.Calendars.CONTENT_URI, new String[]{TransferTable.COLUMN_ID, "name"}, null, null, null);
        if (query == null) {
            return false;
        }
        try {
            PermissionTest.CursorTest.read(query);
            query.close();
            return true;
        } catch (Throwable th) {
            query.close();
            throw th;
        }
    }
}
