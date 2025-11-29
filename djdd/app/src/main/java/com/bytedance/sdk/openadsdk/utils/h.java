package com.bytedance.sdk.openadsdk.utils;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.IListenerManager;
import com.bytedance.sdk.openadsdk.activity.TTDelegateActivity;
import com.bytedance.sdk.openadsdk.core.n;
import com.bytedance.sdk.openadsdk.multipro.b;
import com.pgl.sys.ces.out.ISdkLite;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: CommonPermissionUtils.java */
/* loaded from: classes.dex */
public class h {

    /* renamed from: a  reason: collision with root package name */
    private static final Map<String, a> f3516a = Collections.synchronizedMap(new HashMap());

    /* renamed from: b  reason: collision with root package name */
    private static IListenerManager f3517b;

    /* compiled from: CommonPermissionUtils.java */
    /* loaded from: classes.dex */
    public interface a {
        /* renamed from: ًًٌٌََُُُّّّّْْْٕٟٟٖٖٟٜٛٛٔ٘ٙٙٚٝٝٚٞٞ٘٘ٓٗ٘  reason: not valid java name and contains not printable characters */
        private static String m2475(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15739));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 13665));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 45241));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍَََُِِِّّّْٜٖٕٖٟٜٜٜٜٟٟٜٔٔٝٝٚٔٞٚٓٗٞٞٗ  reason: not valid java name and contains not printable characters */
        private static int m2476(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-86388532);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        void a();

        void a(String str);
    }

    private static a b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return f3516a.remove(str);
    }

    /* renamed from: ًًًٌٌٌٍٍٍٍَُُِِِّْْٜٖٖٟٕٟٜٖٟٕٔٗٗٔ٘ٛٙٞٗٝٗ  reason: not valid java name and contains not printable characters */
    private static String m2467(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48610));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 61126));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 57898));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٍََُُِّّّْْْٜٟٟٖٗٙٝٝٔٓٗٗٗٓٚٛٛٗٗ٘٘ٝٙٛٚٞٝ  reason: not valid java name and contains not printable characters */
    private static int m2468(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1400844917);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public static void a(String str, String[] strArr, a aVar) {
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            a(str, aVar);
            TTDelegateActivity.a(str, strArr);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static IListenerManager b() {
        if (f3517b == null) {
            f3517b = IListenerManager.Stub.asInterface(com.bytedance.sdk.openadsdk.multipro.aidl.a.a(n.a()).a(4));
        }
        return f3517b;
    }

    public static void a(final String str) {
        if (!TextUtils.isEmpty(str)) {
            if (b.b()) {
                new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.h.1
                    /* renamed from: ٌٌٍٍٍََِِّّّّْٖٜٟٖٜٕٕٜ٘ٓٓٝٔٝٚٗٝٔٙٚٞٚٔٙٔٗ  reason: not valid java name and contains not printable characters */
                    private static int m2469(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 543183719;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    /* renamed from: ًٌٌٌٌَُُِّْْْٕٖٕٖٟٕٜٜٜٚٝٚٚٞٔٓٔٗٝٝٚٞٙٝٝٙٔ  reason: not valid java name and contains not printable characters */
                    private static String m2470(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 16404));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 47101));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 59273));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String intern = m2470("䁙랈\ue7e5ﾋ䁽랭\ue7fbﾐ䁷래\ue7faﾌ").intern();
                            s.b(intern, m2470("䁼랜\ue7e7ﾛ䁸래\ue7d0ﾚ䁧럐\ue7b8ó䁿래\ue7f0ￂ").intern() + str);
                            h.b().broadcastPermissionListener(str, null);
                        } catch (Throwable unused) {
                        }
                    }
                }).start();
                return;
            }
            a b2 = b(str);
            if (b2 != null) {
                b2.a();
            }
        }
    }

    public static void a(final String str, final String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (b.b()) {
                new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.h.2
                    /* renamed from: ًًٌٍٍَّّٖٟٕٖٖٖٜ٘ٚٛٔٔٔٝٔٗٔٚٚٔ٘ٓٙٛ٘ٝٝٓ٘ٛٝٛ  reason: not valid java name and contains not printable characters */
                    private static String m2471(String str3) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str3.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 1314));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 4283));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 63528));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ٌٌٌٍٍَََُُُُِّّْْٖٖٟٜٟٛ٘ٛٞٝٙٛ٘ٔٞٙ٘ٞٛٓٔٝٙ  reason: not valid java name and contains not printable characters */
                    private static int m2472(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 1915611900;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            String intern = m2471("կ\u10ce\uf844ﾋՋძ\uf85aﾐՁპ\uf85bﾌ").intern();
                            s.b(intern, m2471("Պლ\uf846ﾛՎპ\uf866ﾐԏႊܤﾔՇჂ\uf815").intern() + str + m2471("郞\u10cb\uf84dﾍՏგ\uf85bﾌՋე\uf846ￂ").intern() + str2);
                            h.b().broadcastPermissionListener(str, str2);
                        } catch (Throwable unused) {
                        }
                    }
                }).start();
                return;
            }
            a b2 = b(str);
            if (b2 != null) {
                b2.a(str2);
            }
        }
    }

    private static void a(final String str, final a aVar) {
        if (!TextUtils.isEmpty(str) && aVar != null) {
            if (b.b()) {
                new Thread(new Runnable() { // from class: com.bytedance.sdk.openadsdk.utils.h.3
                    /* renamed from: ًًًٌٌٍَََُُُُِِّّْٜٖٕٖٜٖٟٓٛ٘ٞٓٔ٘ٝٓٚٞ٘ٔٔٞ  reason: not valid java name and contains not printable characters */
                    private static String m2473(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 26090));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 29347));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 61614));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ٍٍٍََُُُِِِِّّّّّْْٖٕٖٖٕٜٕٕٓٙٛ٘ٛ٘ٚٝٞٙٝٝٝ  reason: not valid java name and contains not printable characters */
                    private static int m2474(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ (-886160410);
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        String intern = m2473("斧狖\uf0c2ﾋ斃狳\uf0dcﾐ斉狆\uf0ddﾌ").intern();
                        try {
                            s.e(intern, m2473("斍狆\uf0daﾳ斃狐\uf0daﾚ斄狆\uf0dcﾲ斋狍\uf0cfﾘ斏狑\uf086ￖ旄狑\uf0cbﾘ斃狐\uf0daﾚ斘狳\uf0cbﾍ文狊\uf0ddﾌ斃狌\uf0c0ﾳ斃狐\uf0daﾚ斄狆\uf0dc\uffd1旄犍").intern());
                            h.b().registerPermissionListener(str, new com.bytedance.sdk.openadsdk.multipro.aidl.b.b(aVar));
                        } catch (Throwable th) {
                            th.printStackTrace();
                            s.e(intern, th.toString());
                        }
                    }
                }).start();
            } else {
                f3516a.put(str, aVar);
            }
        }
    }
}
