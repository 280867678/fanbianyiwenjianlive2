package com.ali.auth.third.ui;

import android.annotation.TargetApi;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.config.ConfigManager;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.login.bridge.LoginBridge;
import com.ali.auth.third.ui.webview.AuthWebView;
import com.ali.auth.third.ui.webview.BridgeWebChromeClient;
import com.pgl.sys.ces.out.ISdkLite;

/* loaded from: classes.dex */
public class QRView extends LinearLayout {
    public static LoginCallback mLoginCallback;

    /* renamed from: a  reason: collision with root package name */
    private AuthWebView f1144a;

    /* renamed from: b  reason: collision with root package name */
    private int f1145b;

    public QRView(Context context) {
        super(context);
    }

    public QRView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        LayoutInflater.from(context).inflate(R.layout.ali_auth_qrview, (ViewGroup) this, true);
    }

    /* renamed from: ًًًًٌٌٌٍٍََُُِِِّّّْٖٟٜٜٟٖٛٞٝٝٓٚٓٗٞٛٝٛٙٞ  reason: not valid java name and contains not printable characters */
    private static String m380(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 18438));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 41244));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 1346));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًًٌٌٌٌٍٍٍَََََُِِِّّّْْْٟٜٜٟٜٟٖٖٚٙٛٔٚ٘٘ٚ  reason: not valid java name and contains not printable characters */
    private static int m381(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ (-470378327);
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        mLoginCallback = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f1144a = (AuthWebView) findViewById(R.id.ali_auth_webview);
        this.f1144a.setPadding(0, 0, 0, 0);
        this.f1144a.addBridgeObject(m380("䡪ꅳԥﾖ䡨ꅞ\u0530ﾖ䡢ꅻԧ").intern(), new LoginBridge());
        this.f1144a.setWebChromeClient(new BridgeWebChromeClient());
        this.f1144a.setWebViewClient(new WebViewClient() { // from class: com.ali.auth.third.ui.QRView.1
            /* renamed from: ًًًٌٌٌٌٌٍُُُُُِّٜٖٜٟٜ٘ٚٚٚٞٙٓٓٝٙ٘ٚٞٓٝ٘ٞٚ٘  reason: not valid java name and contains not printable characters */
            private static String m382(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 50377));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 12064));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 7789));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًًٌٌٌٌٍٍُُُِّّْْْْٟٞٗٛٞٞٛٗٓٙٔٞٚٞٔٝٞٓٓٝٗٙ  reason: not valid java name and contains not printable characters */
            private static int m383(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-2133983772);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                return super.shouldOverrideUrlLoading(webView, str);
            }
        });
        this.f1144a.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.ali.auth.third.ui.QRView.2
            /* renamed from: ًًًًٌٌٍٍَِّّْْٖٕٜٟٟٕٟٝٔ٘٘ٞٛ٘ٛٞٞٚٛٔٞٗ٘ٞٓٙ  reason: not valid java name and contains not printable characters */
            private static int m384(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1111005210);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًًٌَِّّّْْْٕٕٖٕٜٟٟٖٟٜٖٝٗٝٞٞٓٗٚٙٝٗٔٞٗٝٚ  reason: not valid java name and contains not printable characters */
            private static String m385(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 60964));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 64252));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 19941));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            @TargetApi(16)
            public void onGlobalLayout() {
                QRView.this.f1144a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                QRView qRView = QRView.this;
                qRView.f1145b = qRView.f1144a.getWidth();
            }
        });
    }

    public void showQR(LoginCallback loginCallback) {
        mLoginCallback = loginCallback;
        AuthWebView authWebView = this.f1144a;
        if (authWebView != null) {
            if (this.f1145b == 0) {
                this.f1145b = authWebView.getWidth();
            }
            float f2 = getResources().getDisplayMetrics().density;
            String format = String.format(ConfigManager.qrCodeLoginUrl, KernelContext.getAppKey());
            StringBuilder sb = new StringBuilder();
            sb.append(format);
            sb.append(m380("䠠ꅭ\u0530ﾈ䡯ꅸԶﾗ䠻").intern());
            double d2 = this.f1145b / f2;
            Double.isNaN(d2);
            sb.append((int) (d2 * 0.8d));
            String sb2 = sb.toString();
            SDKLogger.d(m380("䡗ꅎԔﾖ䡣ꅫ").intern(), m380("䡷ꅮբﾈ䡯ꅸԶﾗ䠦ꄡբ").intern() + this.f1144a.getPaddingLeft() + m380("䠦ꄼբ").intern() + this.f1144a.getPaddingTop());
            this.f1144a.loadUrl(sb2);
            requestLayout();
        }
    }
}
