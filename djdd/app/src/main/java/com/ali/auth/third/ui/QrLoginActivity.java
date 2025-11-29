package com.ali.auth.third.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.ali.auth.third.core.MemberSDK;
import com.ali.auth.third.core.callback.LoginCallback;
import com.ali.auth.third.core.model.ResultCode;
import com.ali.auth.third.core.model.Session;
import com.ali.auth.third.core.util.ResourceUtils;
import com.ali.auth.third.login.LoginService;
import com.ali.auth.third.login.bridge.LoginBridge;
import com.ali.auth.third.login.util.LoginStatus;
import com.ali.auth.third.ui.webview.AuthWebView;
import com.ali.auth.third.ui.webview.BridgeWebChromeClient;
import com.pgl.sys.ces.out.ISdkLite;
import com.stub.StubApp;

/* loaded from: classes.dex */
public class QrLoginActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private AuthWebView f1148a;

    /* renamed from: b  reason: collision with root package name */
    private String f1149b;
    protected ImageView backButton;
    protected ImageView closeButton;
    protected RelativeLayout titleBar;
    protected TextView titleText;

    static {
        StubApp.interface11(2517);
    }

    private void a() {
        LinearLayout linearLayout = new LinearLayout(this);
        Context origApplicationContext = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern = m386("臿꒙ꛠﾠ臿ꒀ\ua6fdﾗ臁ꒆ\ua6f9ﾞ臽꒐ꛖￌ膮꓅").intern();
        linearLayout.setLayoutParams(new FrameLayout.LayoutParams((int) ResourceUtils.getDimen(origApplicationContext, intern), (int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), intern)));
        linearLayout.setOrientation(1);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), m386("臿꒙ꛠﾠ臿ꒀ\ua6fdﾗ臁ꒁꛠﾋ臲꒐ꛫﾞ臬꒪ꛡﾚ臷꒒ꛡﾋ").intern()));
        this.titleBar = new RelativeLayout(this);
        this.titleBar.setBackgroundColor(Color.parseColor(m386("膽꒳ꚱﾹ膦꒳ꚱ").intern()));
        this.backButton = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams2.addRule(9);
        layoutParams2.addRule(15);
        Context origApplicationContext2 = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern2 = m386("臿꒙ꛠﾠ臿ꒀ\ua6fdﾗ臁ꒆ\ua6f9ﾞ臽꒐ꛖￎ膮").intern();
        layoutParams2.leftMargin = (int) ResourceUtils.getDimen(origApplicationContext2, intern2);
        this.backButton.setScaleType(ImageView.ScaleType.CENTER);
        ImageView imageView = this.backButton;
        Context origApplicationContext3 = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern3 = m386("臺ꒇꛨﾈ臿꒗ꛥﾚ").intern();
        imageView.setImageResource(ResourceUtils.getIdentifier(origApplicationContext3, intern3, m386("臽꒚ꛤﾠ自꒔ꛦﾝ臿꒚ꛖﾋ臿꒐ꛖﾌ臺꒞ꛖﾈ臻꒗ꛖﾉ臷꒐\ua6feﾠ自꒜\ua6fdﾓ臻꒪ꛫﾞ臬꒪ꛫﾞ臽꒞").intern()));
        ImageView imageView2 = this.backButton;
        Context origApplicationContext4 = StubApp.getOrigApplicationContext(getApplicationContext());
        String intern4 = m386("臿꒙ꛠﾠ臿ꒀ\ua6fdﾗ臁ꒆ\ua6f9ﾞ臽꒐ꛖￍ膮").intern();
        imageView2.setPadding(0, 0, (int) ResourceUtils.getDimen(origApplicationContext4, intern4), 0);
        this.titleText = new TextView(this);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(13);
        this.titleText.setMaxWidth((int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), m386("臿꒙ꛠﾠ臿ꒀ\ua6fdﾗ臁ꒆ\ua6f9ﾞ臽꒐ꛖￎ膨꓅").intern()));
        this.titleText.setMaxLines(1);
        this.titleText.setTextColor(Color.parseColor(m386("膽꓆ꛭￋ膬꓁ꚼ").intern()));
        this.titleText.setTextSize(2, 18.0f);
        this.closeButton = new ImageView(this);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -1);
        layoutParams4.addRule(11);
        layoutParams4.addRule(15);
        layoutParams4.rightMargin = (int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), intern2);
        this.closeButton.setScaleType(ImageView.ScaleType.CENTER);
        this.closeButton.setImageResource(ResourceUtils.getIdentifier(StubApp.getOrigApplicationContext(getApplicationContext()), intern3, m386("臽꒚ꛤﾠ自꒔ꛦﾝ臿꒚ꛖﾋ臿꒐ꛖﾌ臺꒞ꛖﾈ臻꒗ꛖﾉ臷꒐\ua6feﾠ自꒜\ua6fdﾓ臻꒪ꛫﾞ臬꒪ꛪﾓ臱ꒆꛬ").intern()));
        this.closeButton.setPadding((int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), intern4), 0, 0, 0);
        this.titleBar.addView(this.titleText, layoutParams3);
        this.titleBar.addView(this.closeButton, layoutParams4);
        linearLayout.addView(this.titleBar, layoutParams);
        LinearLayout linearLayout2 = new LinearLayout(this);
        linearLayout2.setLayoutParams(new LinearLayout.LayoutParams(-1, (int) ResourceUtils.getDimen(StubApp.getOrigApplicationContext(getApplicationContext()), intern)));
        linearLayout2.setOrientation(0);
        this.f1148a = createTaeWebView();
        AuthWebView authWebView = this.f1148a;
        if (authWebView == null) {
            LoginStatus.resetLoginFlag();
            finish();
            return;
        }
        authWebView.addBridgeObject(m386("臲꒚ꛮﾖ臰꒷\ua6fbﾖ臺꒒ꛬ").intern(), new LoginBridge());
        this.f1148a.addBridgeObject(m386("臿꒖ꛪﾐ臫꒛\ua6fdﾽ臬꒜ꛭﾘ臻").intern(), new LoginBridge());
        this.f1148a.setWebChromeClient(new BridgeWebChromeClient());
        this.f1148a.setWebViewClient(new WebViewClient() { // from class: com.ali.auth.third.ui.QrLoginActivity.1
            /* renamed from: ًًًًًٌٌََُُِّّّّْْٕٖٟٖٕٜٜٖٓٛٗٔٚٝٝٞ٘ٞ٘ٔٛٞ  reason: not valid java name and contains not printable characters */
            private static int m388(int i2) {
                int[] iArr = new int[4];
                iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                iArr[0] = i2 & ISdkLite.REGION_UNSET;
                for (int i3 = 0; i3 < iArr.length; i3++) {
                    iArr[i3] = iArr[i3] ^ 1453726422;
                }
                return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
            }

            /* renamed from: ًٍٍٍٍٍََُِّّّّْٟٕٕٖٖٟٟٕٗٞٔٓٞٚٗ٘ٞٝٚٓٙٓٙٔٔ  reason: not valid java name and contains not printable characters */
            private static String m389(String str) {
                StringBuilder sb = new StringBuilder();
                char[] charArray = str.toCharArray();
                for (int i2 = 0; i2 < charArray.length; i2++) {
                    switch (i2 % 4) {
                        case 0:
                            sb.append((char) (charArray[i2] ^ 53378));
                            break;
                        case 1:
                            sb.append((char) (charArray[i2] ^ 56160));
                            break;
                        case 2:
                            sb.append((char) (charArray[i2] ^ 13207));
                            break;
                        default:
                            sb.append((char) (charArray[i2] ^ 65535));
                            break;
                    }
                }
                return sb.toString();
            }

            @Override // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(final WebView webView, String str) {
                if (!((LoginService) MemberSDK.getService(LoginService.class)).isLoginUrl(str)) {
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                ((LoginService) MemberSDK.getService(LoginService.class)).auth(new LoginCallback() { // from class: com.ali.auth.third.ui.QrLoginActivity.1.1
                    /* renamed from: ًًًًٌٍٍُُْْْٕٜٜٜٖٟٕٟٞٙٙٚٔٝٞٙٓٚٚٙٓٛٓٔ٘ٓٔٔ  reason: not valid java name and contains not printable characters */
                    private static String m390(String str2) {
                        StringBuilder sb = new StringBuilder();
                        char[] charArray = str2.toCharArray();
                        for (int i2 = 0; i2 < charArray.length; i2++) {
                            switch (i2 % 4) {
                                case 0:
                                    sb.append((char) (charArray[i2] ^ 60094));
                                    break;
                                case 1:
                                    sb.append((char) (charArray[i2] ^ 46856));
                                    break;
                                case 2:
                                    sb.append((char) (charArray[i2] ^ 5916));
                                    break;
                                default:
                                    sb.append((char) (charArray[i2] ^ 65535));
                                    break;
                            }
                        }
                        return sb.toString();
                    }

                    /* renamed from: ًٍٍَُُِّّْْْْٖٟٟٕٟٖٕٟٕٔٙٗٞٙٗٞ٘ٚٗٝٗٗٞٔٛٝٓ  reason: not valid java name and contains not printable characters */
                    private static int m391(int i2) {
                        int[] iArr = new int[4];
                        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
                        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
                        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
                        iArr[0] = i2 & ISdkLite.REGION_UNSET;
                        for (int i3 = 0; i3 < iArr.length; i3++) {
                            iArr[i3] = iArr[i3] ^ 1877724861;
                        }
                        return (iArr[0] & ISdkLite.REGION_UNSET) | ((iArr[1] & ISdkLite.REGION_UNSET) << 8) | ((iArr[2] & ISdkLite.REGION_UNSET) << 16) | ((iArr[3] & ISdkLite.REGION_UNSET) << 24);
                    }

                    @Override // com.ali.auth.third.core.callback.FailureCallback
                    public void onFailure(int i2, String str2) {
                    }

                    @Override // com.ali.auth.third.core.callback.LoginCallback
                    public void onSuccess(Session session) {
                        webView.reload();
                    }
                });
                return true;
            }
        });
        this.f1148a.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout2.addView(this.f1148a);
        linearLayout.addView(linearLayout2);
        setContentView(linearLayout);
    }

    /* renamed from: ًٌٌٌٌٍٍٍُُُِْْٕٜٖٖٖٙٗٗٚٗٞٛٛٛٛٗٚٙٞٞٓ٘ٛٞ٘ٔ  reason: not valid java name and contains not printable characters */
    private static String m386(String str) {
        StringBuilder sb = new StringBuilder();
        char[] charArray = str.toCharArray();
        for (int i2 = 0; i2 < charArray.length; i2++) {
            switch (i2 % 4) {
                case 0:
                    sb.append((char) (charArray[i2] ^ 33182));
                    break;
                case 1:
                    sb.append((char) (charArray[i2] ^ 42229));
                    break;
                case 2:
                    sb.append((char) (charArray[i2] ^ 42633));
                    break;
                default:
                    sb.append((char) (charArray[i2] ^ 65535));
                    break;
            }
        }
        return sb.toString();
    }

    /* renamed from: ًََُُِِّّْْْْٜٕٟٕٟٖٖٖٙٓٛٙٝٝ٘٘ٞ٘ٓٚٝٙٛٗٞٝٓ  reason: not valid java name and contains not printable characters */
    private static int m387(int i2) {
        int[] iArr = new int[4];
        iArr[3] = (i2 >> 24) & ISdkLite.REGION_UNSET;
        iArr[2] = (i2 >> 16) & ISdkLite.REGION_UNSET;
        iArr[1] = (i2 >> 8) & ISdkLite.REGION_UNSET;
        iArr[0] = i2 & ISdkLite.REGION_UNSET;
        for (int i3 = 0; i3 < iArr.length; i3++) {
            iArr[i3] = iArr[i3] ^ 1982985184;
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

    @Override // android.app.Activity
    protected native void onCreate(Bundle bundle);

    @Override // android.app.Activity
    protected void onDestroy() {
        AuthWebView authWebView = this.f1148a;
        if (authWebView != null) {
            ViewGroup viewGroup = (ViewGroup) authWebView.getParent();
            if (viewGroup != null) {
                viewGroup.removeView(this.f1148a);
            }
            this.f1148a.removeAllViews();
            this.f1148a.destroy();
        }
        LoginStatus.resetLoginFlag();
        super.onDestroy();
    }

    @Override // android.app.Activity
    public boolean onTouchEvent(MotionEvent motionEvent) {
        setResult(ResultCode.USER_CANCEL.code, new Intent());
        LoginStatus.resetLoginFlag();
        finish();
        return true;
    }
}
