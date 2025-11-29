package com.bytedance.sdk.openadsdk.utils;

import android.annotation.TargetApi;
import android.os.Build;
import android.webkit.WebView;
import com.pgl.sys.ces.out.ISdkLite;

/* compiled from: LoadUrlUtils.java */
/* loaded from: classes.dex */
public class r {

    /* renamed from: a  reason: collision with root package name */
    private static final a f3534a;

    /* compiled from: LoadUrlUtils.java */
    /* renamed from: com.bytedance.sdk.openadsdk.utils.r$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًًًًًٌٌٌٍَُِِِّّْْْٜٖٖٜٞ٘ٗٝٗٚٞٙٗٔٝٔ٘ٛٔٙٗ  reason: not valid java name and contains not printable characters */
        private static int m2509(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1848245416;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًٌٌٍُِِّْْٖٜٕٕٖٕٝٝٗ٘ٙٗٗٙٙٛٛ٘ٗٙٞٝٝ٘ٛٝٙٛ  reason: not valid java name and contains not printable characters */
        private static String m2510(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 15421));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 56000));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 53576));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }
    }

    /* compiled from: LoadUrlUtils.java */
    /* loaded from: classes.dex */
    private static class a {
        private a() {
        }

        /* renamed from: ًًًٌٌٍٍٍٍََُُِِّٟٖٖٕٟٜٖٟٛٛٔٓٓٓٝٗٚٔٛٙٛٙٛٙ  reason: not valid java name and contains not printable characters */
        private static int m2511(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 163327026;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٍٍٍٍٍُِِِِِِّْْْٟٟٕٜٜٞٗٚٝٗٗٛٗٓٙٙٝٛٞٞٙ  reason: not valid java name and contains not printable characters */
        private static String m2512(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 5727));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 7615));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 8746));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        public void a(WebView webView, String str) {
            if (webView != null) {
                try {
                    webView.loadUrl(str);
                } catch (Throwable unused) {
                }
            }
        }

        /* synthetic */ a(AnonymousClass1 r1) {
            this();
        }
    }

    /* compiled from: LoadUrlUtils.java */
    @TargetApi(19)
    /* loaded from: classes.dex */
    private static class b extends a {
        private b() {
            super(null);
        }

        /* renamed from: ًٌٌٌَََُُُِّّّْْْْٕٖٟٕٖٖٚٙٔٚٓٔٔ٘ٚٛٞٝٝ٘ٝٓ  reason: not valid java name and contains not printable characters */
        private static String m2513(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 52684));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 49460));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 33910));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًٌٌٍٍُِّّّْْٖٖٕٖٟٜٟٚٔٞ٘ٓٓٝٗٓٗٛٓٝٔٛٛٗ٘ٓ  reason: not valid java name and contains not printable characters */
        private static int m2514(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-725789070);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // com.bytedance.sdk.openadsdk.utils.r.a
        public void a(WebView webView, String str) {
            if (webView != null) {
                boolean z = false;
                if (str != null && str.startsWith(m2513("춦셕萀ﾞ춿셗萄ﾖ춼셀葌").intern())) {
                    try {
                        webView.evaluateJavascript(str, null);
                        z = true;
                    } catch (Throwable th) {
                        boolean z2 = th instanceof IllegalStateException;
                    }
                }
                if (!z) {
                    try {
                        webView.loadUrl(str);
                    } catch (Throwable unused) {
                    }
                }
            }
        }

        /* synthetic */ b(AnonymousClass1 r1) {
            this();
        }
    }

    static {
        if (Build.VERSION.SDK_INT >= 19) {
            f3534a = new b(null);
        } else {
            f3534a = new a(null);
        }
    }

    public static void a(WebView webView, String str) {
        f3534a.a(webView, str);
    }

    /* renamed from: ًٌٌٌٌٍٍٍٍٍَََِّْٕٟٖٜٕٖٖٖٟٖٓ٘ٝ٘٘٘٘ٛٙٔٚٙٝٓ  reason: not valid java name and contains not printable characters */
    private static String m2507(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 48094));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 11006));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 12298));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٍٍََُُُِِِِّْْْْٟٟٖٟٟٖٖٗ٘ٗٓٗٗٙٓٝٙٛٓٙٛ  reason: not valid java name and contains not printable characters */
    private static int m2508(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1323244385);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }
}
