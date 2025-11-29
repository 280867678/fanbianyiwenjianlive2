package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CallLog.Calls;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.yanzhenjie.permission.checker.PermissionTest.CursorTest;

class CallLogReadTest implements PermissionTest {
    private ContentResolver mResolver;

    CallLogReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(Calls.CONTENT_URI, new String[]{TransferTable.COLUMN_ID, "number", "type"}, null, null, null);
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
