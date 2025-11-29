package com.bytedance.sdk.openadsdk.h.g;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;

/* compiled from: StorageList.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: e  reason: collision with root package name */
    private static c f3307e;

    /* renamed from: a  reason: collision with root package name */
    private Context f3308a;

    /* renamed from: b  reason: collision with root package name */
    private Object f3309b;

    /* renamed from: c  reason: collision with root package name */
    private Method f3310c;

    /* renamed from: d  reason: collision with root package name */
    private Method f3311d;

    private c() {
        this.f3308a = null;
        this.f3309b = null;
        this.f3310c = null;
        this.f3311d = null;
        this.f3308a = n.a();
        Context context = this.f3308a;
        if (context != null) {
            this.f3309b = context.getSystemService(m2242("㯆\uee34镑ﾍ㯔\uee27镛").intern());
            try {
                this.f3310c = this.f3309b.getClass().getMethod(m2242("㯒\uee25镊ﾩ㯚\uee2c镋ﾒ㯐\uee0c镗ﾌ㯁").intern(), new Class[0]);
                this.f3311d = this.f3309b.getClass().getMethod(m2242("㯒\uee25镊ﾩ㯚\uee2c镋ﾒ㯐\uee13镊ﾞ㯁\uee25").intern(), String.class);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static c a() {
        if (f3307e == null) {
            synchronized (c.class) {
                if (f3307e == null) {
                    f3307e = new c();
                }
            }
        }
        return f3307e;
    }

    /* renamed from: ًًٌٌٍٍَََُِّّّّّْْٖٖٟٕٜٜٚٝٔٞ٘ٓ٘ٔٗٛ٘ٙٙٔٛ٘  reason: not valid java name and contains not printable characters */
    private static int m2241(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1424876497);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًٌٍٍٍٍَُِِِّّْْْٜٕٜٕٖٕٖٜٖٜٜٓٞٚٙٚٔٞٝٓٗ٘  reason: not valid java name and contains not printable characters */
    private static String m2242(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 15285));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 60992));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38206));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public boolean b() {
        Method method;
        Object obj = this.f3309b;
        if (!(obj == null || (method = this.f3310c) == null || this.f3311d == null)) {
            try {
                Object[] objArr = (Object[]) method.invoke(obj, new Object[0]);
                if (!(objArr == null || objArr.length == 0)) {
                    Method method2 = objArr[0].getClass().getMethod(m2242("㯒\uee25镊ﾯ㯔\uee34镖").intern(), new Class[0]);
                    Method method3 = objArr[0].getClass().getMethod(m2242("㯜\uee33镻ﾒ㯀\uee2c镟ﾋ㯐\uee24").intern(), new Class[0]);
                    if (!(method2 == null || method3 == null)) {
                        for (Object obj2 : objArr) {
                            if (((Boolean) method3.invoke(obj2, new Object[0])).booleanValue() && this.f3311d.invoke(this.f3309b, (String) method2.invoke(obj2, new Object[0])).equals(m2242("㯘\uee2f镋ﾑ㯁\uee25镚").intern())) {
                                return true;
                            }
                        }
                    }
                }
                return false;
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return false;
    }
}
