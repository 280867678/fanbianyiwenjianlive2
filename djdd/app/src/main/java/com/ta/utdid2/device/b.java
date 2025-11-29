package com.ta.utdid2.device;

import android.content.Context;
import com.pgl.sys.ces.out.ISdkLite;
import com.ta.utdid2.a.a.e;
import com.ta.utdid2.a.a.g;
import java.util.zip.Adler32;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a  reason: collision with root package name */
    private static a f6092a;

    /* renamed from: d  reason: collision with root package name */
    static final Object f6093d = new Object();

    static long a(a aVar) {
        if (aVar == null) {
            return 0L;
        }
        String format = String.format(m5210("䇕庯孆ﾌ䇕庯孆ﾌ䇕庯").intern(), aVar.f(), aVar.getDeviceId(), Long.valueOf(aVar.a()), aVar.getImsi(), aVar.e());
        if (g.m5181a(format)) {
            return 0L;
        }
        Adler32 adler32 = new Adler32();
        adler32.reset();
        adler32.update(format.getBytes());
        return adler32.getValue();
    }

    public static synchronized a b(Context context) {
        synchronized (b.class) {
            if (f6092a != null) {
                return f6092a;
            } else if (context == null) {
                return null;
            } else {
                a a2 = a(context);
                f6092a = a2;
                return a2;
            }
        }
    }

    /* renamed from: ًًًًًٌٍَِّّّّْٜٟٟٕٟٕ٘ٞٗ٘ٓٚ٘ٓٝٔٔٗٓٚٝٞٓٙٛٗ  reason: not valid java name and contains not printable characters */
    private static int m5209(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1210223868;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٌٍٍَََََََُِِِِّّْْٕٟٟٖٕٟٗٞٝٚ٘ٓ٘ٙٔٗٞ  reason: not valid java name and contains not printable characters */
    private static String m5210(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 16880));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24284));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 23395));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    private static a a(Context context) {
        if (context == null) {
            return null;
        }
        synchronized (f6093d) {
            String value = c.a(context).getValue();
            if (g.m5181a(value)) {
                return null;
            }
            if (value.endsWith(m5210("䇺").intern())) {
                value = value.substring(0, value.length() - 1);
            }
            a aVar = new a();
            long currentTimeMillis = System.currentTimeMillis();
            String a2 = e.a(context);
            String c2 = e.c(context);
            aVar.d(a2);
            aVar.b(a2);
            aVar.b(currentTimeMillis);
            aVar.c(c2);
            aVar.e(value);
            aVar.a(a(aVar));
            return aVar;
        }
    }
}
