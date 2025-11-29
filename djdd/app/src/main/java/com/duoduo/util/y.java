package com.duoduo.util;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: MarketInstallUtils.java */
/* loaded from: classes.dex */
public class y {

    /* renamed from: a  reason: collision with root package name */
    private static final String f5118a = "com.oppo.market";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5119b = "com.heytap.market";

    /* renamed from: c  reason: collision with root package name */
    private static final String f5120c = "com.bbk.appstore";

    /* renamed from: d  reason: collision with root package name */
    private static final String f5121d = "com.huawei.appmarket";

    /* renamed from: e  reason: collision with root package name */
    private static final String f5122e = "com.xiaomi.market";

    /* renamed from: f  reason: collision with root package name */
    private static final String f5123f = "com.lenovo.leos.appstore";

    /* renamed from: g  reason: collision with root package name */
    private static final String f5124g = "com.gionee.aora.market";

    /* renamed from: h  reason: collision with root package name */
    private static final String f5125h = "com.meizu.mstore";

    /* renamed from: i  reason: collision with root package name */
    private static final String f5126i = "com.letv.app.appstore";

    /* renamed from: j  reason: collision with root package name */
    private static final String f5127j = "com.tencent.android.qqdownloader";

    /* renamed from: k  reason: collision with root package name */
    private static final String f5128k = "com.baidu.appsearch";
    private static final String l = "com.qihoo.appstore";
    private static final String m = "com.wandoujia.phoenix2";
    private static final String n = "com.pp.assistant";
    private static final String o = "cn.goapk.market";

    /* JADX WARN: Removed duplicated region for block: B:36:0x00fd A[Catch: Exception -> 0x0105, TryCatch #0 {Exception -> 0x0105, blocks: (B:3:0x0065, B:5:0x009b, B:6:0x009f, B:8:0x00a5, B:9:0x00a9, B:11:0x00af, B:12:0x00b3, B:14:0x00b9, B:15:0x00bd, B:17:0x00c3, B:18:0x00c7, B:20:0x00cd, B:21:0x00d1, B:23:0x00d7, B:24:0x00db, B:26:0x00e1, B:27:0x00e5, B:29:0x00eb, B:30:0x00ef, B:32:0x00f5, B:36:0x00fd, B:37:0x0101), top: B:42:0x0065 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0101 A[Catch: Exception -> 0x0105, TRY_LEAVE, TryCatch #0 {Exception -> 0x0105, blocks: (B:3:0x0065, B:5:0x009b, B:6:0x009f, B:8:0x00a5, B:9:0x00a9, B:11:0x00af, B:12:0x00b3, B:14:0x00b9, B:15:0x00bd, B:17:0x00c3, B:18:0x00c7, B:20:0x00cd, B:21:0x00d1, B:23:0x00d7, B:24:0x00db, B:26:0x00e1, B:27:0x00e5, B:29:0x00eb, B:30:0x00ef, B:32:0x00f5, B:36:0x00fd, B:37:0x0101), top: B:42:0x0065 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean a(android.content.Context r14, java.lang.String r15) {
        /*
            java.lang.String r0 = "ϘӐ韄\uffd1ϏӚ韇ﾜϞӑ韝\uffd1Ϛӑ韍ﾍϔӖ韍\uffd1ϊӎ韍ﾐόӑ韅ﾐϚӛ韌ﾍ"
            java.lang.String r0 = m4204(r0)
            java.lang.String r0 = r0.intern()
            java.lang.String r1 = "ϘӐ韄\uffd1ϖӚ韀ﾅώґ韄ﾌϏӐ韛ﾚ"
            java.lang.String r1 = m4204(r1)
            java.lang.String r1 = r1.intern()
            java.lang.String r2 = "ϘӐ韄\uffd1ϜӖ韆ﾑϞӚ鞇ﾞϔӍ韈\uffd1ϖӞ韛ﾔϞӋ"
            java.lang.String r2 = m4204(r2)
            java.lang.String r2 = r2.intern()
            java.lang.String r3 = "ϘӐ韄\uffd1ϗӚ韝ﾉΕӞ韙ﾏΕӞ韙ﾏψӋ韆ﾍϞ"
            java.lang.String r3 = m4204(r3)
            java.lang.String r3 = r3.intern()
            java.lang.String r4 = "ϘӐ韄\uffd1ϗӚ韇ﾐύӐ鞇ﾓϞӐ韚\uffd1Ϛӏ韙ﾌϏӐ韛ﾚ"
            java.lang.String r4 = m4204(r4)
            java.lang.String r4 = r4.intern()
            java.lang.String r5 = "ϘӐ韄\uffd1σӖ韈ﾐϖӖ鞇ﾒϚӍ韂ﾚϏ"
            java.lang.String r5 = m4204(r5)
            java.lang.String r5 = r5.intern()
            java.lang.String r6 = "ϘӐ韄\uffd1ϓӊ韈ﾈϞӖ鞇ﾞϋӏ韄ﾞωӔ韌ﾋ"
            java.lang.String r6 = m4204(r6)
            java.lang.String r6 = r6.intern()
            java.lang.String r7 = "ϘӐ韄\uffd1ϙӝ韂\uffd1Ϛӏ韙ﾌϏӐ韛ﾚ"
            java.lang.String r7 = m4204(r7)
            java.lang.String r7 = r7.intern()
            java.lang.String r8 = "ϘӐ韄\uffd1ϔӏ韙ﾐΕӒ韈ﾍϐӚ韝"
            java.lang.String r8 = m4204(r8)
            java.lang.String r8 = r8.intern()
            java.lang.String r9 = "ϘӐ韄\uffd1ϓӚ韐ﾋϚӏ鞇ﾒϚӍ韂ﾚϏ"
            java.lang.String r9 = m4204(r9)
            java.lang.String r9 = r9.intern()
            r10 = 0
            android.content.Intent r11 = new android.content.Intent     // Catch: Exception -> 0x0105
            java.lang.String r12 = "Ϛӑ韍ﾍϔӖ韍\uffd1ϒӑ韝ﾚϕӋ鞇ﾞϘӋ韀ﾐϕґ響ﾶϾӨ"
            java.lang.String r12 = m4204(r12)     // Catch: Exception -> 0x0105
            java.lang.String r12 = r12.intern()     // Catch: Exception -> 0x0105
            r11.<init>(r12)     // Catch: Exception -> 0x0105
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: Exception -> 0x0105
            r12.<init>()     // Catch: Exception -> 0x0105
            java.lang.String r13 = "ϖӞ韛ﾔϞӋ鞓\uffd0Δӛ韌ﾋϚӖ韅ﾌ΄Ӗ韍ￂ"
            java.lang.String r13 = m4204(r13)     // Catch: Exception -> 0x0105
            java.lang.String r13 = r13.intern()     // Catch: Exception -> 0x0105
            r12.append(r13)     // Catch: Exception -> 0x0105
            r12.append(r15)     // Catch: Exception -> 0x0105
            java.lang.String r12 = r12.toString()     // Catch: Exception -> 0x0105
            android.net.Uri r12 = android.net.Uri.parse(r12)     // Catch: Exception -> 0x0105
            r11.setData(r12)     // Catch: Exception -> 0x0105
            boolean r12 = com.duoduo.util.c.a(r14, r9)     // Catch: Exception -> 0x0105
            r13 = 1
            if (r12 == 0) goto L_0x009f
            r11.setPackage(r9)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x009f:
            boolean r9 = com.duoduo.util.c.a(r14, r8)     // Catch: Exception -> 0x0105
            if (r9 == 0) goto L_0x00a9
            r11.setPackage(r8)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00a9:
            boolean r8 = com.duoduo.util.c.a(r14, r7)     // Catch: Exception -> 0x0105
            if (r8 == 0) goto L_0x00b3
            r11.setPackage(r7)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00b3:
            boolean r7 = com.duoduo.util.c.a(r14, r6)     // Catch: Exception -> 0x0105
            if (r7 == 0) goto L_0x00bd
            r11.setPackage(r6)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00bd:
            boolean r6 = com.duoduo.util.c.a(r14, r5)     // Catch: Exception -> 0x0105
            if (r6 == 0) goto L_0x00c7
            r11.setPackage(r5)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00c7:
            boolean r5 = com.duoduo.util.c.a(r14, r4)     // Catch: Exception -> 0x0105
            if (r5 == 0) goto L_0x00d1
            r11.setPackage(r4)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00d1:
            boolean r4 = com.duoduo.util.c.a(r14, r3)     // Catch: Exception -> 0x0105
            if (r4 == 0) goto L_0x00db
            r11.setPackage(r3)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00db:
            boolean r3 = com.duoduo.util.c.a(r14, r2)     // Catch: Exception -> 0x0105
            if (r3 == 0) goto L_0x00e5
            r11.setPackage(r2)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00e5:
            boolean r2 = com.duoduo.util.c.a(r14, r1)     // Catch: Exception -> 0x0105
            if (r2 == 0) goto L_0x00ef
            r11.setPackage(r1)     // Catch: Exception -> 0x0105
            goto L_0x00f8
        L_0x00ef:
            boolean r1 = com.duoduo.util.c.a(r14, r0)     // Catch: Exception -> 0x0105
            if (r1 == 0) goto L_0x00fa
            r11.setPackage(r0)     // Catch: Exception -> 0x0105
        L_0x00f8:
            r0 = 1
            goto L_0x00fb
        L_0x00fa:
            r0 = 0
        L_0x00fb:
            if (r0 == 0) goto L_0x0101
            r14.startActivity(r11)     // Catch: Exception -> 0x0105
            goto L_0x0104
        L_0x0101:
            com.duoduo.util.c.c(r14, r15)     // Catch: Exception -> 0x0105
        L_0x0104:
            return r13
        L_0x0105:
            r14 = move-exception
            r14.printStackTrace()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.duoduo.util.y.a(android.content.Context, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static void b(Context context, String str) {
        char c2;
        String intern;
        Intent intent = new Intent(m4204("Ϛӑ韍ﾍϔӖ韍\uffd1ϒӑ韝ﾚϕӋ鞇ﾞϘӋ韀ﾐϕґ響ﾶϾӨ").intern());
        intent.setData(Uri.parse(m4204("ϖӞ韛ﾔϞӋ鞓\uffd0Δӛ韌ﾋϚӖ韅ﾌ΄Ӗ韍ￂ").intern() + str));
        String str2 = b.UMENG_CHANNEL;
        boolean z = false;
        switch (str2.hashCode()) {
            case -2122609145:
                if (str2.equals(m4204("ϳӊ韈ﾈϞӖ").intern())) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case -1675632421:
                if (str2.equals(m4204("ϣӖ韈ﾐϖӖ").intern())) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 2432928:
                if (str2.equals(m4204("ϴӯ韹ﾰ").intern())) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case 2666700:
                if (str2.equals(m4204("ϭӖ韟ﾐ").intern())) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        if (c2 == 0) {
            String intern2 = m4204("ϘӐ韄\uffd1ϓӚ韐ﾋϚӏ鞇ﾒϚӍ韂ﾚϏ").intern();
            z = c.a(context, intern2);
            if (z) {
                intent.setPackage(intern2);
            } else {
                String intern3 = m4204("ϘӐ韄\uffd1ϔӏ韙ﾐΕӒ韈ﾍϐӚ韝").intern();
                z = c.a(context, intern3);
                if (z) {
                    intent.setPackage(intern3);
                }
            }
        } else if (c2 == 1) {
            String intern4 = m4204("ϘӐ韄\uffd1ϓӊ韈ﾈϞӖ鞇ﾞϋӏ韄ﾞωӔ韌ﾋ").intern();
            z = c.a(context, intern4);
            if (z) {
                intent.setPackage(intern4);
            }
        } else if (c2 == 2) {
            String intern5 = m4204("ϘӐ韄\uffd1ϙӝ韂\uffd1Ϛӏ韙ﾌϏӐ韛ﾚ").intern();
            z = c.a(context, intern5);
            if (z) {
                intent.setPackage(intern5);
            }
        } else if (c2 == 3 && (z = c.a(context, (intern = m4204("ϘӐ韄\uffd1σӖ韈ﾐϖӖ鞇ﾒϚӍ韂ﾚϏ").intern())))) {
            intent.setPackage(intern);
        }
        if (z) {
            context.startActivity(intent);
        } else {
            c.c(context, str);
        }
    }

    /* renamed from: ٌٌٌَُُِّّٟٜٜٖٜٕٖٖٖٜٟٜٜٟ٘ٛٛ٘ٗٚٗٙٙٛ٘ٛٞٛٚٞٗ  reason: not valid java name and contains not printable characters */
    private static int m4203(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1000151711;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍٍَُّّْْْٜٖٟٜٟٖٟٟٟٔٚٔٙٛٗٚٞٛٞٗٙٔٚٗٗ٘ٞٚ  reason: not valid java name and contains not printable characters */
    private static String m4204(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 955));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 1215));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 38825));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }
}
