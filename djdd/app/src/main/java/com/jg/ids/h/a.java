package com.jg.ids.h;

import android.content.Context;
import com.jg.ids.k;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class a implements k {

    /* renamed from: a  reason: collision with root package name */
    private static Object f5467a;

    /* renamed from: b  reason: collision with root package name */
    private static Class f5468b;

    /* renamed from: c  reason: collision with root package name */
    private static Method f5469c;

    /* renamed from: d  reason: collision with root package name */
    private static Method f5470d;

    /* renamed from: e  reason: collision with root package name */
    private static Method f5471e;

    /* renamed from: ًٌٌٌٍَُُُُِِْٜٖٕٖٟٟٖٖٕٟٟٖٖٓٓٙٓٓٞٛٙٔٚٞٞٔٚ  reason: not valid java name and contains not printable characters */
    private static int m4513(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1816079927;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٍٍٍََُِِِّّّّّْْْْٟٟٖٟٜٜٙٓٝٚٛٗٞ٘ٔٔٞٛٚ  reason: not valid java name and contains not printable characters */
    private static String m4514(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 45113));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 12327));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 4959));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    static {
        f5467a = null;
        f5468b = null;
        f5469c = null;
        f5470d = null;
        f5471e = null;
        try {
            Class<?> cls = Class.forName(m4514("끚えጲ\uffd1끘ぉጻﾍ끖ぎጻ\uffd1끐ぃ፱ﾖ끔しጳ\uffd1끰ぃጏﾍ끖けጶﾛ끜さ\u1316ﾒ끉か").intern());
            f5468b = cls;
            f5467a = cls.newInstance();
        } catch (Throwable th) {
            f5467a = null;
        }
        try {
            f5468b.getMethod(m4514("끞あጫﾻ끜ぁጾﾊ끕こጊﾻ끰っ").intern(), Context.class);
        } catch (Throwable th2) {
        }
        try {
            f5469c = f5468b.getMethod(m4514("끞あጫﾰ끸のጛ").intern(), Context.class);
        } catch (Throwable th3) {
            f5469c = null;
        }
        try {
            f5470d = f5468b.getMethod(m4514("끞あጫﾩ끸のጛ").intern(), Context.class);
        } catch (Throwable th4) {
            f5470d = null;
        }
        try {
            f5471e = f5468b.getMethod(m4514("끞あጫﾾ끸のጛ").intern(), Context.class);
        } catch (Throwable th5) {
            f5471e = null;
        }
    }

    private static String a(Context context, Method method) {
        if (!(f5467a == null || method == null)) {
            try {
                return (String) method.invoke(f5467a, context);
            } catch (Throwable th) {
            }
        }
        return "";
    }

    @Override // com.jg.ids.k
    public final String a(Context context) {
        return a(context, f5470d);
    }

    @Override // com.jg.ids.k
    public final String b(Context context) {
        return a(context, f5469c);
    }

    @Override // com.jg.ids.k
    public final String c(Context context) {
        return a(context, f5471e);
    }
}
