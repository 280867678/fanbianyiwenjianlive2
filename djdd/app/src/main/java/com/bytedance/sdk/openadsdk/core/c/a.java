package com.bytedance.sdk.openadsdk.core.c;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.sdk.openadsdk.core.i.l;
import com.bytedance.sdk.openadsdk.core.n;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

/* compiled from: FrequentCallController.java */
/* loaded from: classes.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    private static volatile a f1965a;

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f1966b;

    /* renamed from: c  reason: collision with root package name */
    private static volatile long f1967c;

    /* renamed from: e  reason: collision with root package name */
    private Handler f1969e;

    /* renamed from: d  reason: collision with root package name */
    private final Queue<C0060a> f1968d = new LinkedList();

    /* renamed from: f  reason: collision with root package name */
    private final l f1970f = n.h();

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: FrequentCallController.java */
    /* renamed from: com.bytedance.sdk.openadsdk.core.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0060a {

        /* renamed from: a  reason: collision with root package name */
        private final long f1972a;

        /* renamed from: b  reason: collision with root package name */
        private final String f1973b;

        /* renamed from: ًٍٍٍٍٍُِّّّّٕٜٕٟٟٖٞٙٗٞٝٔٔٚٝٚٔٓٙٓٝٓٞٙ٘ٛٗٞ  reason: not valid java name and contains not printable characters */
        private static int m1277(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1892399509);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌٍَََُُِّّّْٟٕٕٜٟٖٖ٘٘ٙ٘ٚٓٔ٘ٞٗٝٞ٘ٗٓٝٔ  reason: not valid java name and contains not printable characters */
        private static String m1278(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 58349));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 19777));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24968));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        private C0060a(long j2, String str) {
            this.f1972a = j2;
            this.f1973b = str;
        }
    }

    private a() {
    }

    private synchronized boolean b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        int h2 = this.f1970f.h();
        long g2 = this.f1970f.g();
        if (this.f1968d.size() <= 0 || this.f1968d.size() < h2) {
            this.f1968d.offer(new C0060a(currentTimeMillis, str));
        } else {
            long abs = Math.abs(currentTimeMillis - this.f1968d.peek().f1972a);
            if (abs <= g2) {
                b(g2 - abs);
                return true;
            }
            this.f1968d.poll();
            this.f1968d.offer(new C0060a(currentTimeMillis, str));
        }
        return false;
    }

    /* renamed from: ًًًًٌٌٍََِّْٜٕٖٟٟٖٟٜٙ٘٘ٛٙٓٝٔ٘ٗٞٓٓٞٙٝٗٗ٘٘  reason: not valid java name and contains not printable characters */
    private static int m1273(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1346325163;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌََُُُِّّْٟٕٕٕٕٕٖٖٙٔٙٞٞٔ٘ٙٙٛ٘ٙٛٚٞ٘٘ٙٙٚ  reason: not valid java name and contains not printable characters */
    private static String m1274(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 13133));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 13826));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1762));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    public synchronized String c() {
        String str;
        HashMap hashMap = new HashMap();
        for (C0060a aVar : this.f1968d) {
            if (hashMap.containsKey(aVar.f1973b)) {
                hashMap.put(aVar.f1973b, Integer.valueOf(((Integer) hashMap.get(aVar.f1973b)).intValue() + 1));
            } else {
                hashMap.put(aVar.f1973b, 1);
            }
        }
        int i2 = Integer.MIN_VALUE;
        str = "";
        for (String str2 : hashMap.keySet()) {
            int intValue = ((Integer) hashMap.get(str2)).intValue();
            if (i2 < intValue) {
                str = str2;
                i2 = intValue;
            }
        }
        return str;
    }

    public static a a() {
        if (f1965a == null) {
            synchronized (a.class) {
                if (f1965a == null) {
                    f1965a = new a();
                }
            }
        }
        return f1965a;
    }

    public synchronized boolean a(String str) {
        if (b(str)) {
            a(true);
            a(f1967c);
        } else {
            a(false);
        }
        return f1966b;
    }

    private synchronized void a(long j2) {
        if (this.f1969e == null) {
            this.f1969e = new Handler(Looper.getMainLooper());
        }
        this.f1969e.postDelayed(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.c.a.1
            /* renamed from: ًًًًٌََِِِِِّّّْْٜٖٖٟٟٙٚ٘ٚٛٛٓٗٚٗٗ٘ٞ٘٘ٛٛٞ  reason: not valid java name and contains not printable characters */
            private static String m1275(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 29265));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 844));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 45380));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًًٌََََِّّٜٖٟٖٟٜٜٟٖٜٖٝٔٙٚٛٞٓٝٚٚٓٚٝٛٛٓٙٓ  reason: not valid java name and contains not printable characters */
            private static int m1276(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-923076307);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // java.lang.Runnable
            public void run() {
                a.this.a(false);
            }
        }, j2);
    }

    public synchronized boolean b() {
        return f1966b;
    }

    private synchronized void b(long j2) {
        f1967c = j2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a(boolean z) {
        f1966b = z;
    }
}
