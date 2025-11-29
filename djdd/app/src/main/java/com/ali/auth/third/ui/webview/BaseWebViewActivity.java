package com.ali.auth.third.ui.webview;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ali.auth.third.core.context.KernelContext;
import com.ali.auth.third.core.cookies.CookieManagerWrapper;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.trace.SDKLogger;
import com.ali.auth.third.core.util.CommonUtils;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.support.ActivityResultHandler;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;
import java.util.Collections;

/* loaded from: classes.dex */
public class BaseWebViewActivity extends Activity {
    public static final String TAG = BaseWebViewActivity.class.getSimpleName();
    protected AuthWebView authWebView;
    protected ImageView backButton;
    public boolean canReceiveTitle;
    protected ImageView closeButton;
    protected RelativeLayout titleBar;
    protected TextView titleText;

    /* renamed from: com.ali.auth.third.ui.webview.BaseWebViewActivity$1  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass1 implements View.OnClickListener {
        AnonymousClass1() {
        }

        /* renamed from: ٌٌٍََُُُُُِِّّّْْْٕٟٖٕٜٜٟٕٜٕٓٝٚٗٗٙٛٔٚٗٓٔ  reason: not valid java name and contains not printable characters */
        private static String m480(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 61063));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 44933));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 61512));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًًًٌٍٍَََُِِّّْٕٕٖٜٟٟٜٔٗ٘ٗٔ٘ٝٗ٘ٔٚٓٔ٘ٔٔٔ  reason: not valid java name and contains not printable characters */
        private static int m481(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 329460465;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseWebViewActivity.this.onBackHistory();
        }
    }

    /* renamed from: com.ali.auth.third.ui.webview.BaseWebViewActivity$2  reason: invalid class name */
    /* loaded from: classes.dex */
    class AnonymousClass2 implements View.OnClickListener {
        AnonymousClass2() {
        }

        /* renamed from: ًًًًٌُُِِِِِّّْْْٟٜٕٜٖٛ٘ٝٔٙ٘ٔٓٔٓٛ٘ٝ٘ٓٚٛ٘  reason: not valid java name and contains not printable characters */
        private static String m482(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 1637));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 59683));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 37197));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* renamed from: ًًٌٌٌٍَََُُّْْْٖٖٕٜٟٟٖٜٜٕ٘ٚٚٝ٘ٔٝٙٓٔٓٛ٘ٙٓ  reason: not valid java name and contains not printable characters */
        private static int m483(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 2107087483;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            BaseWebViewActivity.this.finish();
        }
    }

    /* loaded from: classes.dex */
    class a extends AsyncTask<String, Void, Void> {

        /* renamed from: b  reason: collision with root package name */
        private String f1206b;

        a() {
        }

        /* renamed from: ًًًًٌٌٍٍٍَُِِِِّّّّّْْْٖٖٕٜٕٕٗٛٙٞٓٗٓٛٝٔٓ  reason: not valid java name and contains not printable characters */
        private static int m486(int i2) {
            int[] iArr = new int[4];
            iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
            iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
            iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
            iArr[0] = i2 & ISdkLite.REGION_UNSET;
            for (int i3 = 0; i3 < iArr.length; i3++) {
                iArr[i3] = iArr[i3] ^ 1327263802;
            }
            return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
        }

        /* renamed from: ًًًًٌََََُُُِّّّْْْْٖٜٜٕٟٚٝٗٔٓٚٙٛٝٔٙ٘ٝٞٓ  reason: not valid java name and contains not printable characters */
        private static String m487(String str) {
            StringBuilder sb = new StringBuilder();
            char[] charArray = str.toCharArray();
            for (int i2 = 0; i2 < charArray.length; i2++) {
                switch (i2 % 4) {
                    case 0:
                        sb.append((char) (charArray[i2] ^ 62223));
                        break;
                    case 1:
                        sb.append((char) (charArray[i2] ^ 10335));
                        break;
                    case 2:
                        sb.append((char) (charArray[i2] ^ 43630));
                        break;
                    default:
                        sb.append((char) (charArray[i2] ^ 65535));
                        break;
                }
            }
            return sb.toString();
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public Void doInBackground(String... strArr) {
            this.f1206b = strArr[0];
            CookieManagerWrapper.INSTANCE.refreshCookie();
            return null;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        /* renamed from: a */
        public void onPostExecute(Void r2) {
            super.onPostExecute(r2);
            if (!CommonUtils.isNetworkAvailable()) {
                CommonUtils.toast(m487("\uf36c⠰ꨃﾠ\uf37b⠾ꨁﾝ\uf36e⠰ꨱﾋ\uf36e⠺ꨱﾌ\uf36b⠴ꨱﾑ\uf36a⠫ꨙﾐ\uf37d⠴ꨱﾑ\uf360⠫ꨱﾞ\uf379⠾ꨇﾓ\uf36e⠽ꨂﾚ\uf350⠲ꨋﾌ\uf37c⠾ꨉﾚ").intern());
                return;
            }
            try {
                BaseWebViewActivity.this.authWebView.resumeTimers();
                if (Build.VERSION.SDK_INT >= 11) {
                    BaseWebViewActivity.this.authWebView.onResume();
                }
            } catch (Exception unused) {
            }
            BaseWebViewActivity.this.authWebView.loadUrl(this.f1206b);
        }
    }

    static {
        StubApp.interface11(2565);
    }

    private void a() {
        LinearLayout linearLayout = new LinearLayout(this);
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), m478("젧\u9fce훏ﾠ젧\u9fd7훒ﾗ젙\u9fd6훏ﾋ젪鿇후ﾞ젴\u9ffd훎ﾚ젯鿅훎ﾋ").intern()));
        this.titleBar = new RelativeLayout(this);
        this.titleBar.setBackgroundColor(Color.parseColor(m478("졥\u9fe4횞ﾹ졾\u9fe4횞").intern()));
        linearLayout.addView(this.titleBar, layoutParams);
        this.backButton = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        Context origApplicationContext = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern = m478("젧\u9fce훏ﾠ젧\u9fd7훒ﾗ젙\u9fd1훖ﾞ젥鿇훹ￎ졶").intern();
        layoutParams2.leftMargin = (int) ResourceUtils.getDimen(origApplicationContext, intern);
        this.backButton.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView = this.backButton;
        Context origApplicationContext2 = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern2 = m478("젢\u9fd0훇ﾈ젧鿀훊ﾚ").intern();
        imageView.setImageResource(ResourceUtils.getIdentifier(origApplicationContext2, intern2, m478("젥\u9fcd훋ﾠ젲鿃훉ﾝ젧\u9fcd훹ﾋ젧鿇훹ﾌ젢鿉훹ﾈ젣鿀훹ﾉ젯鿇훑ﾠ젲鿋훒ﾓ젣\u9ffd후ﾞ젴\u9ffd후ﾞ젥鿉").intern()));
        ImageView imageView2 = this.backButton;
        Context origApplicationContext3 = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern3 = m478("젧\u9fce훏ﾠ젧\u9fd7훒ﾗ젙\u9fd1훖ﾞ젥鿇훹ￍ졶").intern();
        imageView2.setPadding(0, 0, (int) ResourceUtils.getDimen(origApplicationContext3, intern3), 0);
        this.titleText = new TextView(this);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        this.titleText.setMaxWidth((int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), m478("젧\u9fce훏ﾠ젧\u9fd7훒ﾗ젙\u9fd1훖ﾞ젥鿇훹ￎ조龒").intern()));
        this.titleText.setMaxLines(1);
        this.titleText.setTextColor(Color.parseColor(m478("졥龑훂ￋ존龖횓").intern()));
        this.titleText.setTextSize(2, 18.0f);
        this.closeButton = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        layoutParams4.rightMargin = (int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), intern);
        this.closeButton.setScaleType(ImageView.ScaleType.CENTER);
        this.closeButton.setImageResource(ResourceUtils.getIdentifier(StubApp.getOrigApplicationContext(getApplicationContext()), intern2, m478("젥\u9fcd훋ﾠ젲鿃훉ﾝ젧\u9fcd훹ﾋ젧鿇훹ﾌ젢鿉훹ﾈ젣鿀훹ﾉ젯鿇훑ﾠ젲鿋훒ﾓ젣\u9ffd후ﾞ젴\u9ffd훅ﾓ젩\u9fd1훃").intern()));
        this.closeButton.setPadding((int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), intern3), 0, 0, 0);
        this.titleBar.addView(this.backButton, layoutParams2);
        this.titleBar.addView(this.titleText, layoutParams3);
        this.titleBar.addView(this.closeButton, layoutParams4);
        this.authWebView = createTaeWebView();
        AuthWebView authWebView = this.authWebView;
        if (authWebView == null) {
            LoginStatus.resetLoginFlag();
            finish();
            return;
        }
        authWebView.setWebViewClient(createWebViewClient());
        this.authWebView.setWebChromeClient(createWebChromeClient());
        if (Build.VERSION.SDK_INT >= 19) {
            WebView.setWebContentsDebuggingEnabled(SDKLogger.isDebugEnabled());
        }
        linearLayout.addView(this.authWebView, new LinearLayout.LayoutParams(-1, -1));
        setContentView(linearLayout);
    }

    /* renamed from: ًًًٌٌٌٌَََََُِِِِْٕٜٖٕٖٖٖٜٛٝٚ٘ٚٚٙٚٓٗٝٗٓٞ  reason: not valid java name and contains not printable characters */
    private static String m478(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 51270));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 40866));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 54950));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًٌٌٌٍََََُُُِّْْٜٕٜٜٖٟٖٟٟٛٞٙٞ٘ٙٙٓ٘ٔٙٝٙٞٗ  reason: not valid java name and contains not printable characters */
    private static int m479(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1515737536;
        }
        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
    }

    protected AuthWebView createTaeWebView() {
        try {
            return new AuthWebView(this);
        } catch (Throwable unused) {
            return null;
        }
    }

    protected WebChromeClient createWebChromeClient() {
        return new BridgeWebChromeClient() { // from class: com.ali.auth.third.ui.webview.BaseWebViewActivity.3
            /* renamed from: ًًًٌٌٍٍَََََُُِِِّٟٖٜٟٖٟٚٞٛٔٛٓٝ٘ٞٚٓٝٙٚٓٛ  reason: not valid java name and contains not printable characters */
            private static int m484(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1691606866;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًًًٌٌٍَََََُِِّّْْْٜٜٕٜٟٜٖٕٜٓٙٚٝٛٙٛٝٞٓٗٓ  reason: not valid java name and contains not printable characters */
            private static String m485(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 65338));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 35190));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 51527));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView, String str) {
                BaseWebViewActivity baseWebViewActivity = BaseWebViewActivity.this;
                if (baseWebViewActivity.canReceiveTitle) {
                    baseWebViewActivity.titleText.setText(str);
                }
            }
        };
    }

    protected WebViewClient createWebViewClient() {
        return new BaseWebViewClient(this);
    }

    @Override // android.app.Activity
    protected void onActivityResult(int i2, int i3, Intent intent) {
        super.onActivityResult(i2, i3, intent);
        ActivityResultHandler activityResultHandler = (ActivityResultHandler) KernelContext.getService(ActivityResultHandler.class, Collections.singletonMap(m478("젴鿇훗ﾊ젣\u9fd1훒ﾼ젩鿆훃ﾴ젣\u9fdb").intern(), String.valueOf(i2)));
        if (activityResultHandler != null) {
            activityResultHandler.onActivityResult(2, i2, i3, intent, this, null, this.authWebView);
        }
    }

    protected void onBackHistory() {
        setResult(ResultCode.USER_CANCEL.code, new Intent());
        LoginStatus.resetLoginFlag();
        finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        onBackHistory();
    }

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        AuthWebView authWebView = this.authWebView;
        if (authWebView != null) {
            ViewGroup viewGroup = (ViewGroup) authWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.authWebView);
            }
            this.authWebView.removeAllViews();
            this.authWebView.destroy();
        }
        super.onDestroy();
    }

    protected void onFailure(ResultCode resultCode) {
        finish();
    }

    @Override // android.app.Activity
    protected void onResume() {
        super.onResume();
        AuthWebView authWebView = this.authWebView;
        if (authWebView != null) {
            try {
                authWebView.resumeTimers();
                if (Build.VERSION.SDK_INT >= 11) {
                    this.authWebView.onResume();
                }
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Activity
    protected void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putString(m478("젳\u9fd0훊").intern(), this.authWebView.getUrl());
        bundle.putString(m478("젲鿋훒ﾓ젣").intern(), this.titleText.getText().toString());
        bundle.putSerializable(m478("젳鿋훹ﾜ젩鿌훒ﾚ젾\u9fd6훶ﾞ젴鿃훋ﾌ").intern(), this.authWebView.getContextParameters());
    }

    public void setResult(ResultCode resultCode) {
        onFailure(resultCode);
    }
}
