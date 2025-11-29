package com.yanzhenjie.permission.checker;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.Telephony;
import com.amazonaws.mobileconnectors.p024s3.transferutility.TransferTable;
import com.google.android.exoplayer2.text.ttml.TtmlNode;
import com.seven.movie.commonservice.api.ApiConstant;
import com.yanzhenjie.permission.checker.PermissionTest;

/* loaded from: classes10.dex */
class SmsReadTest implements PermissionTest {
    private ContentResolver mResolver;

    /* JADX INFO: Access modifiers changed from: package-private */
    public SmsReadTest(Context context) {
        this.mResolver = context.getContentResolver();
    }

    /* JADX WARN: Finally extract failed */
    @Override // com.yanzhenjie.permission.checker.PermissionTest
    public boolean test() throws Throwable {
        Cursor query = this.mResolver.query(Telephony.Sms.CONTENT_URI, new String[]{TransferTable.COLUMN_ID, ApiConstant.PHONE.ADDRESS, "person", TtmlNode.TAG_BODY}, null, null, null);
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
