package com.jg.ids.a;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.jg.ids.g;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class a extends g {
    /* renamed from: ٌٌٌٌٍٍٍَََُّّّّْْٜٖٖٖٖٛٙٓٔٔٓٙٛٝٝٗٙٚٙٞٔٙٙ  reason: not valid java name and contains not printable characters */
    private static String m4463(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45468));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 35551));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43191));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًًٌٌٌٌٍَُُِِِْْٕٜٕٖٜٟٜٜٞٓٛٛٔٗ٘ٗٓٚ٘٘ٗٝٙ  reason: not valid java name and contains not printable characters */
    private static int m4464(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 221493935;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public a(Context context) {
        super(context);
    }

    @Override // com.jg.ids.g
    protected final Intent a() {
        Intent intent = new Intent(m4463("뇿誰\ua8da\uffd1뇽説ꣂﾌ놲課꣄ﾞ놲誾꣔ﾋ뇵誰꣙\uffd1뇝誜ꣴﾺ뇏誌꣨ﾻ뇕誛").intern());
        new Intent(intent).setComponent(new ComponentName(m4463("뇿誰\ua8da\uffd1뇽説ꣂﾌ놲課꣄ﾞ놲誌ꣂﾏ뇬誳꣒ﾒ뇹誱ꣃﾞ뇮誦ꣳﾶ뇘").intern(), m4463("뇿誰\ua8da\uffd1뇽説ꣂﾌ놲課꣄ﾞ놲誌ꣂﾏ뇬誳꣒ﾒ뇹誱ꣃﾞ뇮誦ꣳﾶ뇘諱꣤ﾊ뇬誯\ua8dbﾚ뇱誺꣙ﾋ뇽読꣎ﾻ뇕誛꣤ﾚ뇮誩\ua8deﾜ뇹").intern()));
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.g
    public final void a(IBinder iBinder) {
        try {
            b a2 = c.a(iBinder);
            if (a2 != null) {
                String e2 = a2.e();
                String d2 = a2.d();
                String c2 = a2.c();
                a(e2);
                b(d2);
                c(c2);
            }
            b();
        } catch (Throwable th) {
        }
    }
}
