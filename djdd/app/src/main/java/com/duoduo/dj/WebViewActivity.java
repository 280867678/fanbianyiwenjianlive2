package com.duoduo.dj;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.support.v4.app.FragmentActivity;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class WebViewActivity extends FragmentActivity {

    /* renamed from: a  reason: collision with root package name */
    private WebView f3958a;

    /* renamed from: b  reason: collision with root package name */
    private String f3959b;

    /* renamed from: c  reason: collision with root package name */
    private String f3960c = "";

    /* loaded from: classes.dex */
    class a implements View.OnClickListener {
        a() {
        }

        /* renamed from: ًًًًٌٌٍَََُِِّّْْٕٖٟٖٜٟٗٞٔٛٔٞ٘ٗٓٗٓ٘ٙٚٗٙٛ  reason: not valid java name and contains not printable characters */
        private static int m2821(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 619245656;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًٌٌٌٌٍٍٍََِّّّّْٜٖٜٕٖٟٟٕٙٝ٘ٚٙٔٓٝٛٙٚٓٗٗٙ  reason: not valid java name and contains not printable characters */
        private static String m2822(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 48188));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 36386));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 35455));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [com.duoduo.dj.WebViewActivity, android.app.Activity] */
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            WebViewActivity.this.finish();
        }
    }

    /* loaded from: classes.dex */
    class b extends WebChromeClient {
        b() {
        }

        /* renamed from: ًًًًًًٌََِِّّْٜٖٕٜٖٕٓٚ٘ٝٛٔ٘ٛٔٗٛٗٗٞٞ٘ٝٔ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m2823(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 64586));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 8125));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 36269));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ٌٍُِّّّْْٕٜٟٕٜٜٜٞٗٛٝٞٝٛٓٓٗٝٗٞٞٙٗٔٙٔٝٔٚٙٛ  reason: not valid java name and contains not printable characters */
        private static int m2824(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-488710316);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* loaded from: classes.dex */
    class c extends WebViewClient {
        c() {
        }

        /* renamed from: ًًٌٍٍٍٍٍَََُُِّْٖٕٖٟٟٜٖٓٚٓ٘ٞٗٓٝٗٚٓٞٞٝٞ٘ٓ  reason: not valid java name and contains not printable characters */
        private static String m2825(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6475));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 41302));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 40621));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍَََُُُّّّّٜٟٕٖٖٕٖٖٕٟٗٚٞٞٛٗٝٚٛٛٔٓ٘ٙٚٞٙ  reason: not valid java name and contains not printable characters */
        private static int m2826(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-332375858);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
        }

        @Override // android.webkit.WebViewClient
        public void onScaleChanged(WebView webView, float f2, float f3) {
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            return false;
        }
    }

    static {
        StubApp.interface11(4947);
    }

    public static void a(Activity activity, String str, String str2) {
        Intent intent = new Intent(activity, WebViewActivity.class);
        intent.putExtra(m2820("系➟看ﾚ").intern(), str);
        intent.putExtra(m2820("糠➌眊").intern(), str2);
        activity.startActivity(intent);
    }

    /* renamed from: ًًًٌََُُِّّّْْٟٟٕٟٖٖٜٖٜٛٗٙٞٚٛٝٝٓٛ٘ٝٙ٘٘ٛٗ  reason: not valid java name and contains not printable characters */
    private static int m2819(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-1674388901);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًٌٍٍََُُِِِِِِّْْٖٜٜٖٟٜٗ٘ٞٓٔٞٝ٘ٚ٘ٚٔٝٗ٘ٙٞ  reason: not valid java name and contains not printable characters */
    private static String m2820(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 31893));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 10238));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 30566));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected native void onCreate(Bundle bundle);
}
