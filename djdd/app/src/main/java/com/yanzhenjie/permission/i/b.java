package com.yanzhenjie.permission.i;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.CalendarContract;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.i.m;

/* compiled from: CalendarReadTest.java */
/* loaded from: classes.dex */
class b implements m {

    /* renamed from: a  reason: collision with root package name */
    private ContentResolver f6133a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(Context context) {
        this.f6133a = context.getContentResolver();
    }

    /* renamed from: ًًٌٌٌٍٍٍٍََُُِّّْْٕٜٜٖٟٖٜٜٕٚٛٔٓٚٙٚٙ٘ٗٚٗٔ  reason: not valid java name and contains not printable characters */
    private static String m5424(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35306));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 8204));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 48007));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ٌٌٍََُُُُِِِِِّٕٜٟٟٖٕٜٖٟٔٝ٘ٗٛٔٝٚٓٛٔٓٚٓ٘ٙ  reason: not valid java name and contains not printable characters */
    private static int m5425(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-870283848);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        Cursor query = this.f6133a.query(CalendarContract.Calendars.CONTENT_URI, new String[]{m5424("覵\u2065믣").intern(), m5424("覄\u206d믪ﾚ").intern()}, null, null, null);
        if (query == null) {
            return false;
        }
        try {
            m.a.a(query);
            return true;
        } finally {
            query.close();
        }
    }
}
