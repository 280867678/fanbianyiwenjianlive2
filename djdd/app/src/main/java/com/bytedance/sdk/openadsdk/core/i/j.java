package com.bytedance.sdk.openadsdk.core.i;

import com.pgl.sys.ces.out.ISdkLite;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: SdkSwitch.java */
/* loaded from: classes.dex */
public class j {

    /* renamed from: a  reason: collision with root package name */
    private static AtomicInteger f2269a = new AtomicInteger(1);

    public static boolean a() {
        return f2269a.get() == 1;
    }

    /* renamed from: ًًًٌٌٌٌٌٍٍََُِْٕٜٕٟٕٕٔٚ٘ٔ٘٘ٔٗٞٝ٘ٓ٘ٓٞ٘ٙٛٛ  reason: not valid java name and contains not printable characters */
    private static int m1427(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-698318583);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٌٌََُُُُُّّٖٖٖٕٖٜٕٗٗٞٛٓٙٞٚٛٛٗٞٗٝٝٝ٘ٔٛٞ  reason: not valid java name and contains not printable characters */
    private static String m1428(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 62830));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 48400));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5289));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(int r3) {
        /*
            r0 = 1
            if (r3 == r0) goto L_0x0007
            r1 = 2
            if (r3 == r1) goto L_0x0007
            return
        L_0x0007:
            r1 = 0
            java.util.concurrent.atomic.AtomicInteger r2 = com.bytedance.sdk.openadsdk.core.i.j.f2269a     // Catch: all -> 0x001a
            int r2 = r2.get()     // Catch: all -> 0x001a
            if (r2 == r3) goto L_0x0018
            java.util.concurrent.atomic.AtomicInteger r1 = com.bytedance.sdk.openadsdk.core.i.j.f2269a     // Catch: all -> 0x0016
            r1.set(r3)     // Catch: all -> 0x0016
            goto L_0x001f
        L_0x0016:
            r3 = move-exception
            goto L_0x001c
        L_0x0018:
            r0 = 0
            goto L_0x001f
        L_0x001a:
            r3 = move-exception
            r0 = 0
        L_0x001c:
            r3.printStackTrace()
        L_0x001f:
            if (r0 == 0) goto L_0x00a5
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r0 = "\uf51d뵧ᓀﾋ\uf50d뵸ᒉﾌ\uf51a뵱ᓝﾊ\uf51d봰ᓊﾗ\uf50f뵾ᓎﾚ\uf50a봪ᒉ"
            java.lang.String r0 = m1428(r0)
            java.lang.String r0 = r0.intern()
            r3.append(r0)
            boolean r0 = a()
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            java.lang.String r0 = "\uf53d뵴ᓂﾬ\uf519뵹ᓝﾜ\uf506"
            java.lang.String r0 = m1428(r0)
            java.lang.String r0 = r0.intern()
            android.util.Log.e(r0, r3)
            boolean r3 = a()
            if (r3 == 0) goto L_0x0055
            com.bytedance.sdk.openadsdk.core.n.b()
            goto L_0x00a5
        L_0x0055:
            com.bytedance.sdk.openadsdk.c.b r3 = com.bytedance.sdk.openadsdk.core.n.c()     // Catch: all -> 0x007d
            if (r3 == 0) goto L_0x0062
            com.bytedance.sdk.openadsdk.c.b r3 = com.bytedance.sdk.openadsdk.core.n.c()     // Catch: all -> 0x007d
            r3.b()     // Catch: all -> 0x007d
        L_0x0062:
            com.bytedance.sdk.openadsdk.c.b r3 = com.bytedance.sdk.openadsdk.core.n.e()     // Catch: all -> 0x007d
            if (r3 == 0) goto L_0x006f
            com.bytedance.sdk.openadsdk.c.b r3 = com.bytedance.sdk.openadsdk.core.n.e()     // Catch: all -> 0x007d
            r3.b()     // Catch: all -> 0x007d
        L_0x006f:
            com.bytedance.sdk.openadsdk.c.b r3 = com.bytedance.sdk.openadsdk.core.n.d()     // Catch: all -> 0x007d
            if (r3 == 0) goto L_0x0081
            com.bytedance.sdk.openadsdk.c.b r3 = com.bytedance.sdk.openadsdk.core.n.d()     // Catch: all -> 0x007d
            r3.b()     // Catch: all -> 0x007d
            goto L_0x0081
        L_0x007d:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0081:
            com.bytedance.sdk.openadsdk.i.a r3 = com.bytedance.sdk.openadsdk.core.n.g()     // Catch: all -> 0x008f
            if (r3 == 0) goto L_0x0093
            com.bytedance.sdk.openadsdk.i.a r3 = com.bytedance.sdk.openadsdk.core.n.g()     // Catch: all -> 0x008f
            r3.a()     // Catch: all -> 0x008f
            goto L_0x0093
        L_0x008f:
            r3 = move-exception
            r3.printStackTrace()
        L_0x0093:
            com.bytedance.sdk.openadsdk.f.b.a r3 = com.bytedance.sdk.openadsdk.core.n.j()     // Catch: all -> 0x00a1
            if (r3 == 0) goto L_0x00a5
            com.bytedance.sdk.openadsdk.f.b.a r3 = com.bytedance.sdk.openadsdk.core.n.j()     // Catch: all -> 0x00a1
            r3.b()     // Catch: all -> 0x00a1
            goto L_0x00a5
        L_0x00a1:
            r3 = move-exception
            r3.printStackTrace()
        L_0x00a5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.i.j.a(int):void");
    }
}
