package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CalendarContract.Calendars;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.yanzhenjie.permission.checker.PermissionTest.CursorTest;

class CalendarReadTest implements PermissionTest {
    private ContentResolver mResolver;

    CalendarReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(Calendars.CONTENT_URI, new String[]{TransferTable.COLUMN_ID, "name"}, null, null, null);
        if (query == null) {
            return false;
        }
        try {
            CursorTest.read(query);
            return true;
        } finally {
            query.close();
        }
    }
}
