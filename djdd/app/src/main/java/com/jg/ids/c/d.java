package com.jg.ids.c;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import com.jg.ids.g;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public final class d extends g {
    /* renamed from: ًٌٌٌٍََََََِِٖٜٖٕٖٕٜٖٕٗٛٝٚٓٙٝٞ٘ٓٔٔٚٔٚ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static int m4483(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-74918965);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٌٍٍٍٍٍَََُُِّّْْْٟٖٟٚٔٚٛ٘ٛٛٞٔٞٛٔٓٝٔٚ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m4484(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 55685));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43549));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 22994));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public d(Context context) {
        super(context);
    }

    @Override // com.jg.ids.g
    protected final Intent a() {
        Intent intent = new Intent();
        intent.setClassName(m4484("\ud9e6ꩲ妿\uffd1\ud9ffꩨ妻\uffd1\ud9e1꩸妤ﾖ\ud9e6꩸妻ﾛ\ud9f6꩸妠ﾉ\ud9ec\uaa7e妷").intern(), m4484("\ud9e6ꩲ妿\uffd1\ud9ffꩨ妻\uffd1\ud9e1꩸妤ﾖ\ud9e6꩸妻ﾛ\ud9f6꩸妠ﾉ\ud9ec\uaa7e妷\uffd1\ud9c1꩸妤ﾖ\ud9e6꩸妻ﾛ\ud9d6꩸妠ﾉ\ud9ec\uaa7e妷").intern());
        return intent;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.jg.ids.g
    public final void a(IBinder iBinder) {
        try {
            a a2 = b.a(iBinder);
            if (a2 != null) {
                String a3 = a2.a(this.f5453a.getPackageName());
                String b2 = a2.b(this.f5453a.getPackageName());
                String a4 = a2.a();
                b(a3);
                a(b2);
                c(a4);
            }
            b();
        } catch (Throwable th) {
        }
    }
}
