package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.provider.CallLog.Calls;
import com.seven.movie.hotfix.tk.shareutil.ShareConstants;

class CallLogWriteTest implements PermissionTest {
    private ContentResolver mResolver;

    CallLogWriteTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    public boolean test() throws Throwable {
        String str = "number=?";
        String str2 = "1";
        try {
            ContentValues contentValues = new ContentValues();
            boolean z = true;
            contentValues.put("type", Integer.valueOf(1));
            contentValues.put("number", str2);
            contentValues.put("date", Integer.valueOf(20080808));
            contentValues.put(ShareConstants.NEW_VERSION, "0");
            if (ContentUris.parseId(this.mResolver.insert(Calls.CONTENT_URI, contentValues)) <= 0) {
                z = false;
            }
            this.mResolver.delete(Calls.CONTENT_URI, str, new String[]{str2});
            return z;
        } catch (Throwable th) {
            this.mResolver.delete(Calls.CONTENT_URI, str, new String[]{str2});
        }
    }
}
