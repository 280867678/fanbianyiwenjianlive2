package com.bytedance.sdk.openadsdk.utils;

import com.pgl.sys.ces.out.ISdkLite;
import java.lang.reflect.Method;

/* compiled from: Reflection.java */
/* loaded from: classes.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    private static Object f3546a;

    /* renamed from: b  reason: collision with root package name */
    private static Method f3547b;

    static {
        try {
            Method declaredMethod = Class.class.getDeclaredMethod(m2534("셶宴㺎ﾱ셱家㺙").intern(), String.class);
            Method declaredMethod2 = Class.class.getDeclaredMethod(m2534("셷宾㺈ﾻ셵宸㺐ﾞ셢宾㺘ﾲ셵宯㺔ﾐ셴").intern(), String.class, Class[].class);
            Class cls = (Class) declaredMethod.invoke(null, m2534("셴宺㺐ﾉ셹宰㻒ﾌ셩宨㺈ﾚ셽寵㺪ﾲ셂宮㺒ﾋ셹家㺙").intern());
            Object[] objArr = {m2534("셷宾㺈ﾭ셥宵㺈ﾖ셽宾").intern(), null};
            f3547b = (Method) declaredMethod2.invoke(cls, m2534("셣宾㺈ﾷ셹宿㺘ﾚ셾定㺌ﾖ셕宣㺙ﾒ셠宯㺕ﾐ셾宨").intern(), new Class[]{String[].class});
            f3546a = ((Method) declaredMethod2.invoke(cls, objArr)).invoke(null, new Object[0]);
        } catch (Throwable th) {
            s.b(m2534("셂宾㺚ﾓ셵宸㺈ﾖ셿宵").intern(), m2534("셢宾㺚ﾓ셵宸㺈\uffdf셲宴㺓ﾋ셣宯㺎ﾞ셠寻㺚ﾞ셹宷㺙ﾛ섪").intern(), th);
        }
    }

    public static boolean a(String... strArr) {
        Method method;
        Object obj = f3546a;
        if (!(obj == null || (method = f3547b) == null)) {
            try {
                method.invoke(obj, strArr);
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    /* renamed from: ٌٌَِِِِْْٖٖٜٜٖٖٕٜٟٜٜٜٖٖٟٙٗٛٔٚ٘ٚٝٔٓ٘ٔ٘ٛٞٗ  reason: not valid java name and contains not printable characters */
    private static int m2533(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 2060452152;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍََََََُِِّّّْْٖٖٕٕٟٟٜٓٓٛٔٞٗٔ٘٘ٗ٘ٓ٘ٙٓ  reason: not valid java name and contains not printable characters */
    private static String m2534(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 49424));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 23515));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 16124));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public static boolean a() {
        return a(m2534("셜").intern());
    }
}
