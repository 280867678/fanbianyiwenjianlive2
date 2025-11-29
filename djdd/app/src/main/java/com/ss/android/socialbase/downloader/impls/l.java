package com.ss.android.socialbase.downloader.impls;

import com.pgl.sys.ces.out.ISdkLite;
import com.ss.android.socialbase.downloader.downloader.n;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/* compiled from: DownloadProxy.java */
/* loaded from: classes.dex */
public class l {

    /* renamed from: a  reason: collision with root package name */
    private static volatile n f6021a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile n f6022b;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: DownloadProxy.java */
    /* loaded from: classes.dex */
    public static class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        private volatile n f6023a;

        public a(boolean z) {
            if (!z) {
                this.f6023a = new p();
            } else {
                this.f6023a = new o();
            }
        }

        /* renamed from: ًٌٌٍٍٍٍَُُِِِّْْٖٜٕٟٕٙٝٞ٘ٚٞٙٙ٘٘ٞٝٓٔٛٓٙٛٔ  reason: not valid java name and contains not printable characters */
        private static String m5124(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 9814));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41240));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52076));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٌٍٍٍٍَُُُُّّْْٟٜٕٜٖٜٖٖٜٕٖٟٗ٘ٞٗٞ٘ٙٛٚ٘ٛٓ  reason: not valid java name and contains not printable characters */
        private static int m5125(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1257724912);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                if (this.f6023a != null) {
                    return method.invoke(this.f6023a, objArr);
                }
                return null;
            } catch (InvocationTargetException e2) {
                if (e2.getCause() != null) {
                    e2.getCause().printStackTrace();
                }
                throw e2.getCause();
            }
        }
    }

    public static n a(boolean z) {
        if (z) {
            if (f6022b == null) {
                synchronized (l.class) {
                    if (f6022b == null) {
                        f6022b = (n) Proxy.newProxyInstance(l.class.getClassLoader(), new Class[]{n.class}, new a(true));
                    }
                }
            }
            return f6022b;
        }
        if (f6021a == null) {
            synchronized (l.class) {
                if (f6021a == null) {
                    f6021a = (n) Proxy.newProxyInstance(l.class.getClassLoader(), new Class[]{n.class}, new a(false));
                }
            }
        }
        return f6021a;
    }

    /* renamed from: ٌٌَُُِّّْْٜٟٖٟٕٟٟٖٞٗٓٛ٘ٔٛٔٞٗٚٙٚٙ٘ٚ٘٘ٓٚٓٝ  reason: not valid java name and contains not printable characters */
    private static int m5122(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 377722154;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ٌٌٍٍٍٍٍٍُُُُِّْْٜٕٜٟٕٖٕٖٟٕٞٙٚٗٞٞٓ٘ٔٝٙٔٞ٘  reason: not valid java name and contains not printable characters */
    private static String m5123(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48795));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 63012));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 21178));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
