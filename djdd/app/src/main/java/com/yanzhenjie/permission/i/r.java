package com.yanzhenjie.permission.i;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.provider.Telephony;
import com.pgl.sys.ces.out.ISdkLite;
import com.yanzhenjie.permission.i.m;

/* compiled from: SmsReadTest.java */
/* loaded from: classes.dex */
class r implements m {

    /* renamed from: a  reason: collision with root package name */
    private ContentResolver f6154a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public r(Context context) {
        this.f6154a = context.getContentResolver();
    }

    /* renamed from: ًًًٌٌٍَُُِِِّّٜٟٜٖٕٖٕٖٓٙٝٚٝٗٔ٘ٞٔٛٛٛ٘ٚٗٚٙ  reason: not valid java name and contains not printable characters */
    private static String m5462(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 26349));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 45660));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 10053));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٍٍَُِِِْٕٜٕٕٖٕٖٚٔٚٙٛ٘ٚٞٝٓٞٗٚٛٓٙٛٔٔٛٝٔٙ  reason: not valid java name and contains not printable characters */
    private static int m5463(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1087045587;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // com.yanzhenjie.permission.i.m
    public boolean test() throws Throwable {
        Cursor query = this.f6154a.query(Telephony.Sms.CONTENT_URI, new String[]{m5462("暲눵✡").intern(), m5462("暌눸✡ﾍ暈눯✶").intern(), m5462("暝눹✷ﾌ暂눲").intern(), m5462("暏눳✡ﾆ").intern()}, null, null, null);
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
