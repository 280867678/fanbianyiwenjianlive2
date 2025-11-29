package com.ali.auth.third.ui.support;

import android.webkit.WebView;
import com.ali.auth.third.core.trace.SDKLogger;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class WebViewActivitySupport {

    /* renamed from: a  reason: collision with root package name */
    private static final String f1196a = "WebViewActivitySupport";
    public String lastReloadUrl;

    /* renamed from: com.ali.auth.third.ui.support.WebViewActivitySupport$1  reason: invalid class name */
    /* loaded from: classes.dex */
    static /* synthetic */ class AnonymousClass1 {
        /* renamed from: ًٌٍٍََُِْْْٜٕٖٖٜٟٟٜٟٟٜٓٞٛٓ٘ٔٛٛٗٗٝٛٛٝٓٚٙٚ  reason: not valid java name and contains not printable characters */
        private static String m472(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 39536));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 18492));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 24603));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٌٍَُِِِّْْْْٟٖٜٜٕٟٟٟٞٗٞٛٝٞ٘ٔ٘ٞٗٓٔٞٞٝٗ٘ٝ  reason: not valid java name and contains not printable characters */
        private static int m473(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 822920204;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* loaded from: classes.dex */
    private static class a {

        /* renamed from: a  reason: collision with root package name */
        private static final WebViewActivitySupport f1197a = new WebViewActivitySupport(null);

        /* renamed from: ًًًًٌٌٌٌٍٍَُُُُِِّّْْْٟٖٕٖٟٟٔٛ٘ٞٝٔٝٗٞٞٗٔ  reason: not valid java name and contains not printable characters */
        private static String m474(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 42934));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 57512));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 56867));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌَُُُُِِّّّْْٖٖٟٟٟٜٜٕٖٗٚٚٗٛٗٔٗٚ٘ٗٚٛٓ  reason: not valid java name and contains not printable characters */
        private static int m475(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1654000542;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    private WebViewActivitySupport() {
        this.lastReloadUrl = "";
    }

    /* synthetic */ WebViewActivitySupport(AnonymousClass1 r1) {
        this();
    }

    public static WebViewActivitySupport getInstance() {
        return a.f1197a;
    }

    /* renamed from: ًًٌٍٍَُُِِّّّْْْْٖٟٖٖٖٕٖٜٝٞٞٞٛٛٚٔٞٓ٘ٗٚٗٗ  reason: not valid java name and contains not printable characters */
    private static String m470(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 52711));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40710));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 43491));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًًٌٍٍَََُّّْْٖٕٖٜٟٟٕٕٞٗ٘ٗٛٝٚٓٛ٘ٞٓٝٗ٘ٛٙٚ  reason: not valid java name and contains not printable characters */
    private static int m471(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1717423344;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    public void safeReload(WebView webView) {
        String url = webView.getUrl();
        String str = f1196a;
        SDKLogger.d(str, m470("축齣ꦏﾐ춆齢꧃ﾊ축齪꧙\uffdf").intern() + url);
        if (url == null) {
            webView.loadUrl(this.lastReloadUrl);
        } else {
            webView.reload();
        }
    }
}
