package com.yanzhenjie.permission.i;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.provider.CallLog;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: CallLogWriteTest.java */
/* loaded from: classes.dex */
class e implements m {

    /* renamed from: a  reason: collision with root package name */
    private ContentResolver f6138a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e(Context context) {
        this.f6138a = context.getContentResolver();
    }

    /* renamed from: ًًًًٍَُِِٖٟٟٕٟٟٜٟٕٙٙٔٚٓٔٝٛٔٗٛٞٗٔٚٞٞٗٔ٘ٛٞ  reason: not valid java name and contains not printable characters */
    private static String m5430(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48546));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60285));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 29883));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٌٍٍٍَُُِّْْٕٕٜٟٟٖٝٝٚٔٞٚٔٞٗٔٚٙٗٚٝٗٙٗٝ  reason: not valid java name and contains not printable characters */
    private static int m5431(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1899920912);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        String intern = m5430("뷌\ueb08瓖ﾝ뷇\ueb0f璆\uffc0").intern();
        String intern2 = m5430("붓").intern();
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put(m5430("뷖\ueb04瓋ﾚ").intern(), (Integer) 1);
            contentValues.put(m5430("뷌\ueb08瓖ﾝ뷇\ueb0f").intern(), intern2);
            contentValues.put(m5430("뷆\ueb1c瓏ﾚ").intern(), (Integer) 20080808);
            contentValues.put(m5430("뷌\ueb18瓌").intern(), m5430("붒").intern());
            boolean z = ContentUris.parseId(this.f6138a.insert(CallLog.Calls.CONTENT_URI, contentValues)) > 0;
            this.f6138a.delete(CallLog.Calls.CONTENT_URI, intern, new String[]{intern2});
            return z;
        } catch (Throwable th) {
            this.f6138a.delete(CallLog.Calls.CONTENT_URI, intern, new String[]{intern2});
            throw th;
        }
    }
}
