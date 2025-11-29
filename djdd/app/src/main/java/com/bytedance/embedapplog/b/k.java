package com.bytedance.embedapplog.b;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.embedapplog.AppLog;
import com.bytedance.embedapplog.c.h;
import com.bytedance.embedapplog.c.i;
import com.bytedance.embedapplog.e.f;
import com.bytedance.embedapplog.e.j;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.UUID;

/* loaded from: classes.dex */
public class k {
    private static long n;
    private static b o;

    /* renamed from: a  reason: collision with root package name */
    private final h f1360a;

    /* renamed from: b  reason: collision with root package name */
    private final i f1361b;

    /* renamed from: c  reason: collision with root package name */
    private com.bytedance.embedapplog.e.h f1362c;

    /* renamed from: d  reason: collision with root package name */
    private com.bytedance.embedapplog.e.h f1363d;

    /* renamed from: e  reason: collision with root package name */
    String f1364e;

    /* renamed from: f  reason: collision with root package name */
    private long f1365f;

    /* renamed from: g  reason: collision with root package name */
    private int f1366g;

    /* renamed from: h  reason: collision with root package name */
    private long f1367h = -1;

    /* renamed from: i  reason: collision with root package name */
    private volatile boolean f1368i;

    /* renamed from: j  reason: collision with root package name */
    private long f1369j;

    /* renamed from: k  reason: collision with root package name */
    private int f1370k;
    private String l;
    private f m;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static /* synthetic */ class a {
        /* renamed from: ٌٌٌٍََِِِِّّْْٕٖٖٟٜٜٕ٘ٗٞٝٓٙٓٗٝٗ٘ٙٙٛٙٛٗ٘ٔ  reason: not valid java name and contains not printable characters */
        private static String m617(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62719));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 15136));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 59592));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٍٍٍََُُِْْٖٖٕٖٜٖٟٖٟٕٚ٘ٔ٘ٚٞٞٗٗ٘٘ٙٛٛٓٓٓ  reason: not valid java name and contains not printable characters */
        private static int m618(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 961719241;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes.dex */
    public static class b extends j {
        private b() {
        }

        /* renamed from: ًٍٍَََِِِِّّْٜٟٕٕٕٕٖٕٟٚ٘٘٘٘ٗٞٙٚ٘ٚٝٚٝ٘ٗٞٚ  reason: not valid java name and contains not printable characters */
        private static String m619(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 8810));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 38980));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 52447));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍٍََِِّٖٕٖٖٖٟٕٖٔٝٞٔٚٗٙ٘٘ٔٗٝٝٝٓٞٚٓٚٚٛ٘ٔ  reason: not valid java name and contains not printable characters */
        private static int m620(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 805874952;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* synthetic */ b(a aVar) {
            this();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(i iVar, h hVar) {
        this.f1361b = iVar;
        this.f1360a = hVar;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static b d() {
        if (o == null) {
            o = new b(null);
        }
        o.f1434a = System.currentTimeMillis();
        return o;
    }

    /* renamed from: ًًًًٌٍٍٍَََََّّّْٖٖٜٕٜٖٛٝٚٓٝٞٞٔٞٛ٘ٓٓ٘٘ٓٝ  reason: not valid java name and contains not printable characters */
    private static int m615(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1475654740;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًًًٍٍٍٍَُُُُِّْْٟٟٕٖٖٜٞٛٝٝٞٚٛٙٓٝٞٝٝٚٛٞٝ  reason: not valid java name and contains not printable characters */
    private static String m616(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 14067));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 43425));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 11253));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized f a() {
        return this.m;
    }

    public boolean b() {
        return this.f1368i;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean c() {
        return b() && this.f1369j == 0;
    }

    public static boolean b(com.bytedance.embedapplog.e.a aVar) {
        if (aVar instanceof com.bytedance.embedapplog.e.h) {
            return ((com.bytedance.embedapplog.e.h) aVar).i();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public synchronized Bundle a(long j2, long j3) {
        Bundle bundle;
        bundle = null;
        if (this.f1360a.y() && c() && j2 - this.f1365f > j3) {
            bundle = new Bundle();
            bundle.putInt(m616("㚀꧄\u2b86ﾌ㚚\ua9ce\u2b9bﾠ㚝\ua9ce").intern(), this.f1370k);
            String intern = m616("㚀꧄\u2b9bﾛ㚬꧕\u2b9cﾒ㚖꧒").intern();
            int i2 = this.f1366g + 1;
            this.f1366g = i2;
            bundle.putInt(intern, i2);
            bundle.putLong(m616("㚐꧔\u2b87ﾍ㚖ꧏ\u2b81ﾠ㚗꧔\u2b87ﾞ㚇꧈\u2b9aﾑ").intern(), (j2 - this.f1365f) / 1000);
            bundle.putString(m616("㚀꧄\u2b86ﾌ㚚\ua9ce\u2b9bﾠ㚀꧕\u2b94ﾍ㚇\ua9fe\u2b81ﾖ㚞꧄").intern(), com.bytedance.embedapplog.e.a.a(this.f1367h));
            this.f1365f = j2;
        }
        return bundle;
    }

    private synchronized void a(com.bytedance.embedapplog.e.a aVar, ArrayList<com.bytedance.embedapplog.e.a> arrayList, boolean z) {
        long j2 = aVar instanceof b ? -1L : aVar.f1434a;
        this.f1364e = UUID.randomUUID().toString();
        n = this.f1360a.f();
        this.f1367h = j2;
        this.f1368i = z;
        this.f1369j = 0L;
        if (com.bytedance.embedapplog.util.h.f1489b) {
            com.bytedance.embedapplog.util.h.a(m616("㚀꧕\u2b94ﾍ㚇\ua9f2\u2b90ﾌ㚀꧈\u2b9aﾑ㛟ꦁ").intern() + this.f1364e + m616("㛟ꦁ\u2b9dﾞ㚗\ua9f4\u2b9cￅ").intern() + z + m616("㛓꧅\u2b94ﾋ㚒ꦛ").intern() + aVar, null);
        }
        if (z) {
            Calendar instance = Calendar.getInstance();
            String str = "" + instance.get(1) + instance.get(2) + instance.get(5);
            if (TextUtils.isEmpty(this.l)) {
                this.l = this.f1360a.v();
                this.f1370k = this.f1360a.w();
            }
            if (!str.equals(this.l)) {
                this.l = str;
                this.f1370k = 1;
            } else {
                this.f1370k++;
            }
            this.f1360a.a(str, this.f1370k);
            this.f1366g = 0;
        }
        if (j2 != -1) {
            f fVar = new f();
            fVar.f1436c = this.f1364e;
            fVar.f1435b = a(this.f1360a);
            fVar.f1434a = this.f1367h;
            fVar.f1459j = this.f1361b.d();
            fVar.f1458i = this.f1361b.c();
            if (this.f1360a.S()) {
                fVar.f1438e = AppLog.getAbConfigVersion();
                fVar.f1439f = AppLog.getAbSDKVersion();
            }
            arrayList.add(fVar);
            this.m = fVar;
            if (com.bytedance.embedapplog.util.h.f1489b) {
                com.bytedance.embedapplog.util.h.a(m616("㚔꧄\u2b9b\uffdf㚟꧀\u2b80ﾑ㚐꧉\u2bd9\uffdf").intern() + fVar.f1436c + m616("㛟ꦁ\u2b9dﾞ㚗\ua9f4\u2b9cￅ").intern() + z, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(com.bytedance.embedapplog.e.a aVar, ArrayList<com.bytedance.embedapplog.e.a> arrayList) {
        boolean z = aVar instanceof com.bytedance.embedapplog.e.h;
        boolean b2 = b(aVar);
        boolean z2 = true;
        if (this.f1367h == -1) {
            a(aVar, arrayList, b(aVar));
        } else if (this.f1368i || !b2) {
            long j2 = this.f1369j;
            if (j2 != 0 && aVar.f1434a > j2 + this.f1360a.a()) {
                a(aVar, arrayList, b2);
            } else if (this.f1367h > aVar.f1434a + 7200000) {
                a(aVar, arrayList, b2);
            } else {
                z2 = false;
            }
        } else {
            a(aVar, arrayList, true);
        }
        if (z) {
            com.bytedance.embedapplog.e.h hVar = (com.bytedance.embedapplog.e.h) aVar;
            if (hVar.i()) {
                this.f1365f = aVar.f1434a;
                this.f1369j = 0L;
                arrayList.add(aVar);
                if (TextUtils.isEmpty(hVar.f1465j)) {
                    com.bytedance.embedapplog.e.h hVar2 = this.f1363d;
                    if (hVar2 == null || (hVar.f1434a - hVar2.f1434a) - hVar2.f1464i >= 500) {
                        com.bytedance.embedapplog.e.h hVar3 = this.f1362c;
                        if (hVar3 != null && (hVar.f1434a - hVar3.f1434a) - hVar3.f1464i < 500) {
                            hVar.f1465j = hVar3.f1466k;
                        }
                    } else {
                        hVar.f1465j = hVar2.f1466k;
                    }
                }
            } else {
                Bundle a2 = a(aVar.f1434a, 0L);
                if (a2 != null) {
                    AppLog.onEventV3(m616("㚃꧍\u2b94ﾆ㚬꧒\u2b90ﾌ㚀꧈\u2b9aﾑ").intern(), a2);
                }
                this.f1365f = 0L;
                this.f1369j = hVar.f1434a;
                arrayList.add(aVar);
                if (hVar.j()) {
                    this.f1362c = hVar;
                } else {
                    this.f1363d = hVar;
                    this.f1362c = null;
                }
            }
        } else if (!(aVar instanceof b)) {
            arrayList.add(aVar);
        }
        a(aVar);
        return z2;
    }

    public void a(com.bytedance.embedapplog.e.a aVar) {
        if (aVar != null) {
            aVar.f1437d = this.f1361b.f();
            aVar.f1436c = this.f1364e;
            aVar.f1435b = a(this.f1360a);
            if (this.f1360a.S()) {
                aVar.f1438e = AppLog.getAbConfigVersion();
                aVar.f1439f = AppLog.getAbSDKVersion();
            }
        }
    }

    public static long a(h hVar) {
        n++;
        long j2 = n;
        if (j2 % 1000 == 0) {
            hVar.a(j2 + 1000);
        }
        return n;
    }
}
