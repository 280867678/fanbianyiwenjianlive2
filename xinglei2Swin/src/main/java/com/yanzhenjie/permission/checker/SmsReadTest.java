package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.Telephony.Sms;
import com.amazonaws.mobileconnectors.s3.transferutility.TransferTable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonservice.api.ApiConstant.PHONE;
import com.yanzhenjie.permission.checker.PermissionTest.CursorTest;

class SmsReadTest implements PermissionTest {
    private ContentResolver mResolver;

    SmsReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(Sms.CONTENT_URI, new String[]{TransferTable.COLUMN_ID, PHONE.ADDRESS, "person", TtmlNode.TAG_BODY}, null, null, null);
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
