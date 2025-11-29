package com.duoduo.dj;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.duoduo.data.model.m;
import com.duoduo.util.o0;
import com.pgl.sys.ces.out.ISdkLite;
import com.shoujiduoduo.dj.R;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class WebVideoActivity extends Activity {

    /* renamed from: g  reason: collision with root package name */
    private static final String f3948g = "WebVideoActivity";

    /* renamed from: a  reason: collision with root package name */
    private WebView f3949a;

    /* renamed from: b  reason: collision with root package name */
    protected View f3950b;

    /* renamed from: c  reason: collision with root package name */
    protected View f3951c;

    /* renamed from: d  reason: collision with root package name */
    protected boolean f3952d = true;

    /* renamed from: e  reason: collision with root package name */
    protected boolean f3953e = false;

    /* renamed from: f  reason: collision with root package name */
    private View.OnClickListener f3954f = new c();

    /* loaded from: classes.dex */
    class a extends WebChromeClient {
        a() {
        }

        /* renamed from: ًًًٍَُِْْْٕٖٟٜٟٜٜٟٓٙٗ٘ٙٛٛٚ٘ٓٙٙٔٙٞٙٗٛٙٝ٘ٗ  reason: not valid java name and contains not printable characters */
        private static String m2813(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 21346));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 43968));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 2108));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٍٍٍََُُُُُِِِّّْْْٖٖٕٜٛٔٚٞٓٓٝٗٗٝٗٙٓٞٛٞ  reason: not valid java name and contains not printable characters */
        private static int m2814(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1951072825;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }
    }

    /* loaded from: classes.dex */
    class b extends WebViewClient {
        b() {
        }

        /* renamed from: ًٌٌٌٌٌٌٍٍََُُُُِِّْْْٖٟٕٖٟٖٟٖٖٚ٘ٞٗٞ٘ٓٞٔ٘  reason: not valid java name and contains not printable characters */
        private static String m2815(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 28739));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 50145));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 15721));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًٌٍََُِِِّّّْْٕٖٜٟٙٓٔٗٔ٘ٞٛٛٗٔٔٝٗ٘ٙٚٗٗٔٞٝ  reason: not valid java name and contains not printable characters */
        private static int m2816(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-1658797673);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            WebVideoActivity.this.f3950b.setVisibility(8);
            WebVideoActivity.this.f3951c.setVisibility(8);
            WebVideoActivity.this.f3949a.setVisibility(0);
            WebVideoActivity webVideoActivity = WebVideoActivity.this;
            webVideoActivity.f3953e = true;
            webVideoActivity.f3952d = false;
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i2, String str, String str2) {
            com.duoduo.util.v0.a.b(m2815("瀔쎄㴋ﾩ瀪쎅㴌ﾐ瀂쎂㴝ﾖ瀵쎈㴝ﾆ").intern(), str + m2815("灯쏁㴜ﾍ瀯쏁㵔\uffdf").intern() + str2);
            WebVideoActivity.this.f3950b.setVisibility(8);
            WebVideoActivity.this.f3951c.setVisibility(0);
            WebVideoActivity.this.f3952d = false;
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) {
            webView.loadUrl(str);
            return true;
        }
    }

    /* loaded from: classes.dex */
    class c implements View.OnClickListener {
        c() {
        }

        /* renamed from: ًًًٌٍٍَُُُُِِّّْْٟٜٜٟٖٕٜٖٜٗٞ٘ٗٞٙٚٞٗٚٔٞٙٙ  reason: not valid java name and contains not printable characters */
        private static int m2817(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ (-746774350);
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًٌٌٌٍََُُُِِِِّّّّْٕٖٜٝٓٙ٘ٗٓٗٛ٘ٛٗٗٞٛٙٙٞٔ  reason: not valid java name and contains not printable characters */
        private static String m2818(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 6264));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 33352));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 156));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (view.getId() == R.id.btn_reload) {
                WebVideoActivity.this.a();
            }
        }
    }

    static {
        StubApp.interface11(4943);
    }

    /* renamed from: ًًًًٌٍٍٍََُِِْْْٟٖٟٕٟٜٗٙٚٛٚٔٓٔٝٝٛٓٔٔٗ٘ٓ٘  reason: not valid java name and contains not printable characters */
    private static int m2811(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 132625477;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٌٌٌٍَُُِِّْْٖٕٜٟٕٟٚٛٞٝٞٞٔٝٝٝٗٝٔٞٗٔٔ٘ٞ  reason: not valid java name and contains not printable characters */
    private static String m2812(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 25239));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 14877));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 49888));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    @Override // android.app.Activity
    @SuppressLint({"SetJavaScriptEnabled"})
    public native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        WebView webView = this.f3949a;
        if (webView != null) {
            webView.destroy();
            this.f3949a = null;
        }
    }

    @Override // android.app.Activity
    protected void onPause() {
        super.onPause();
        WebView webView = this.f3949a;
        if (webView != null) {
            webView.onPause();
        }
        o0.a((Activity) this);
        o0.b(m2812("拚㩋슰ﾓ拶㩤슅ﾍ拖㩾슔ﾖ拡㩴슔ﾆ").intern());
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        WebView webView = this.f3949a;
        if (webView != null) {
            webView.onResume();
        }
        o0.b(this);
        o0.c(m2812("拚㩋슰ﾓ拶㩤슅ﾍ拖㩾슔ﾖ拡㩴슔ﾆ").intern());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        m mVar = d.e.b.a.CUR_MV;
        if (mVar != null) {
            this.f3952d = true;
            if (mVar.Q == 1) {
                WebView webView = this.f3949a;
                webView.loadUrl(mVar.M + m2812("抱㩾슉ﾛ抪㩬슃ﾠ抦㨭싕ￎ抦㨤슿ￌ抧㨭싕ￊ抣㨻슆ﾊ拻㩱슓ﾜ拥㩸슅ﾑ抪㨬").intern());
                return;
            }
            this.f3949a.loadUrl(mVar.M);
        }
    }
}
