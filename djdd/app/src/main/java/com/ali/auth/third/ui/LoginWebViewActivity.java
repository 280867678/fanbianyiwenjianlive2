package com.ali.auth.third.ui;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.login.LoginService;
import com.ali.auth.third.login.task.LoginByIVTokenTask;
import com.ali.auth.third.login.task.RefreshSidTask;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.webview.AuthWebView;
import com.ali.auth.third.ui.webview.BaseWebViewActivity;
import com.ali.auth.third.ui.webview.BaseWebViewClient;
import com.ali.auth.third.ui.webview.BridgeWebChromeClient;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class LoginWebViewActivity extends BaseWebViewActivity {
    public static final String CALLBACK = "https://www.alipay.com/webviewbridge";
    public static final String TAG = BaseWebViewActivity.class.getSimpleName();
    public static LoginCallback mLoginCallback;
    public static String scene;
    public static String token;

    /* renamed from: a  reason: collision with root package name */
    private LoginService f1105a;

    static {
        StubApp.interface11(2496);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(Uri uri) {
        Bundle serialBundle = serialBundle(uri.getQuery());
        if (serialBundle == null) {
            serialBundle = new Bundle();
        }
        serialBundle.getString(m345("譩徏ᘰﾞ譯徏ᘙﾒ譮後ᘯﾓ譤徱ᘴﾚ警徱ᘩﾋ譩律ᘴﾨ譤後ᘐﾖ譤徙").intern());
        String string = serialBundle.getString(m345("譠徍ᘲﾖ譮往").intern());
        serialBundle.getString(m345("譭征ᘡﾖ譯徧ᘢ").intern());
        if (TextUtils.isEmpty(string) || m345("議徛ᘯﾋ").intern().equals(string)) {
            setResult(ResultCode.SUCCESS.code, getIntent().putExtra(m345("譨徘ᘙﾋ譮待ᘣﾑ").intern(), serialBundle.getString(m345("譩徏ᘰﾞ譯徏ᘙﾖ護徱ᘲﾐ譪律ᘨ").intern())));
            finish();
            return true;
        } else if (m345("譳律ᘪﾐ警徇ᘨ").intern().equals(string)) {
            finish();
            return true;
        } else if (m345("譬征ᘤﾖ譭律ᘙﾜ譮往ᘠﾖ譳徃ᘙﾓ譮徉ᘯﾑ").intern().equals(string) || m345("譵徜ᘳﾌ譵徢ᘩﾘ譨往").intern().equals(string)) {
            return true;
        } else {
            if (m345("譢征ᘨﾋ譨往ᘳﾚ譍征ᘡﾖ譯").intern().equals(string)) {
                return a(uri, serialBundle);
            }
            if (!m345("譭征ᘡﾖ譯徯ᘠﾋ譤徜ᘔﾚ警徇ᘵﾋ譤徜").intern().equals(string)) {
                return false;
            }
            new LoginByIVTokenTask(this, mLoginCallback, true).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, serialBundle.getString(m345("譵征ᘭﾚ譯").intern()), m345("謰忞ᙷￍ").intern(), "");
            return true;
        }
    }

    public static Bundle serialBundle(String str) {
        if (str == null || str.length() <= 0) {
            return null;
        }
        String[] split = str.split(m345("謧").intern());
        Bundle bundle = new Bundle();
        for (String str2 : split) {
            int indexOf = str2.indexOf(m345("謼").intern());
            if (indexOf > 0 && indexOf < str2.length() - 1) {
                bundle.putString(str2.substring(0, indexOf), str2.substring(indexOf + 1));
            }
        }
        return bundle;
    }

    /* renamed from: ًًًٍٍُِِّْْٖٜٟٜٖٜٜٟٟ٘ٝٓٚٓٙٗٓٔٚٚ٘ٔٞٙٛٓٗٛٛ  reason: not valid java name and contains not printable characters */
    private static int m344(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 214676115;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    /* renamed from: ًًٌٍٍٍَُِِّّّْْٖٜٖٖٕٟٖٖٖ٘ٚٞٛٙٚٚٙٞٓٙٚٚٛٞ٘  reason: not valid java name and contains not printable characters */
    private static String m345(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 35585));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 24558));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 5702));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    protected boolean a(Uri uri, Bundle bundle) {
        bundle.putString(m345("譠徂ᘯﾊ譲律ᘴﾌ譥待ᘙﾗ謴徟ᘳﾚ譳得ᘵﾋ譳徇ᘨﾘ").intern(), uri.getQuery());
        bundle.putString(m345("譵征ᘭﾚ譯").intern(), token);
        bundle.putString(m345("譲徍ᘣﾑ譤").intern(), scene);
        setResult(ResultCode.CHECK.code, getIntent().putExtras(bundle));
        finish();
        return true;
    }

    public boolean checkWebviewBridge(String str) {
        Uri parse = Uri.parse(str);
        StringBuilder sb = new StringBuilder();
        sb.append(parse.getAuthority());
        sb.append(parse.getPath());
        return m345("譩徚ᘲﾏ譲忔ᙩ\uffd0譶徙ᘱ\uffd1譠徂ᘯﾏ譠得ᙨﾜ譮徃ᙩﾈ譤後ᘰﾖ譤徙ᘤﾍ譨徊ᘡﾚ").intern().contains(sb.toString());
    }

    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity
    protected WebChromeClient createWebChromeClient() {
        return new BridgeWebChromeClient() { // from class: com.ali.auth.third.ui.LoginWebViewActivity.2
            /* renamed from: ًًًًًٌٌٍٍٍٍٍََُُِِّْْْٟٕٕٟٜٖٔٙٙٝٛٝٓٛٝٔٗٓ  reason: not valid java name and contains not printable characters */
            private static String m348(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 11348));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 37953));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51727));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌَََُُّّْْْٜٟٜٖٕٜٜٖٖٚٛٛٔٛٔٔٛٙٙٔٚٝٚٗٚٓٓ٘  reason: not valid java name and contains not printable characters */
            private static int m349(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 661891914;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                if (!LoginWebViewActivity.this.canReceiveTitle) {
                    return;
                }
                if ((str == null || !str.contains(m348("久쇝ꄭ").intern())) && str != null) {
                    ((BaseWebViewActivity) LoginWebViewActivity.this).titleText.setText(str);
                }
            }
        };
    }

    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity
    protected WebViewClient createWebViewClient() {
        return new BaseWebViewClient(this) { // from class: com.ali.auth.third.ui.LoginWebViewActivity.1
            /* renamed from: ًًٌٍَُِِّّّّْْٟٕٖٟٕٕٕٞٞٓٛٞٛٝٙٗ٘٘ٙٝٚٛٓٝٙ٘  reason: not valid java name and contains not printable characters */
            private static String m346(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 55419));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 48138));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 32930));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            /* renamed from: ًٌٌٌٍٍٍٍََُِِّّّْْْْٟٜٖٟٜٖٕٕٗٙٞٙٗٓٙ٘ٔٛٚ٘  reason: not valid java name and contains not printable characters */
            private static int m347(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ (-1014646572);
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            @Override // android.webkit.WebViewClient
            public void onLoadResource(WebView webView, String str) {
                super.onLoadResource(webView, str);
                String str2 = LoginWebViewActivity.TAG;
                SDKLogger.d(str2, m346("\ud814뱤胮ﾐ\ud81a뱮胰ﾚ\ud808뱥胗ﾍ\ud818뱯肂ﾊ\ud809뱦肟").intern() + str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageFinished(WebView webView, String str) {
                super.onPageFinished(webView, str);
                String str2 = LoginWebViewActivity.TAG;
                SDKLogger.d(str2, m346("\ud814뱤胲ﾞ\ud81c뱯胤ﾖ\ud815뱣胑ﾗ\ud81e뱮肂ﾊ\ud809뱦肟").intern() + str);
            }

            @Override // android.webkit.WebViewClient
            public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                super.onPageStarted(webView, str, bitmap);
                String str2 = LoginWebViewActivity.TAG;
                SDKLogger.d(str2, m346("\ud814뱤胲ﾞ\ud81c뱯胱ﾋ\ud81a뱸胖ﾚ\ud81f밪胗ﾍ\ud817밷").intern() + str);
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView, String str) {
                String str2 = LoginWebViewActivity.TAG;
                SDKLogger.d(str2, m346("\ud808뱢胍ﾊ\ud817뱮胭ﾉ\ud81e뱸胐ﾖ\ud81f뱯胷ﾍ\ud817뱆胍ﾞ\ud81f뱣背ﾘ\ud85b뱿胐ﾓ\ud846").intern() + str);
                Uri parse = Uri.parse(str);
                if (LoginWebViewActivity.this.f1105a.isLoginUrl(str)) {
                    new RefreshSidTask(((BaseWebViewActivity) LoginWebViewActivity.this).authWebView).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new String[0]);
                    return true;
                } else if (LoginWebViewActivity.this.checkWebviewBridge(str)) {
                    return LoginWebViewActivity.this.a(parse);
                } else {
                    if (webView instanceof AuthWebView) {
                        webView = (AuthWebView) webView;
                    }
                    webView.loadUrl(str);
                    return true;
                }
            }
        };
    }

    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity
    public void onBackHistory() {
        if (!this.authWebView.canGoBack() || (!this.authWebView.getUrl().contains(m345("譠徛ᘲﾗ譮徜ᘯﾅ譠徚ᘯﾐ譯心ᘨﾐ譵徇ᘥﾚ").intern()) && !this.authWebView.getUrl().contains(m345("譠徉ᘴﾚ譤徃ᘣﾑ譵").intern()))) {
            setResult(ResultCode.USER_CANCEL.code, new Intent());
            LoginStatus.resetLoginFlag();
            finish();
            return;
        }
        this.authWebView.goBack();
    }

    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity, android.app.Activity
    protected native void onCreate(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.ali.auth.third.ui.webview.BaseWebViewActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        LoginStatus.resetLoginFlag();
    }
}
