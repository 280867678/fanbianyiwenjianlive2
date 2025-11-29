package com.netease.nis.captcha;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebView;
import com.netease.nis.captcha.CaptchaConfiguration;
import com.slzhibo.library.http.utils.EncryptUtil;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;

/* renamed from: com.netease.nis.captcha.b */
public class DialogC2338b extends Dialog {

    /* renamed from: A */
    private String f1662A;

    /* renamed from: a */
    boolean f1663a = false;

    /* renamed from: b */
    boolean f1664b;

    /* renamed from: c */
    private final String f1665c;

    /* renamed from: d */
    private final Context f1666d;

    /* renamed from: e */
    private final String f1667e;

    /* renamed from: f */
    private final CaptchaConfiguration.ModeType f1668f;

    /* renamed from: g */
    private final CaptchaConfiguration.LangType f1669g;

    /* renamed from: h */
    private final float f1670h;

    /* renamed from: i */
    private final String f1671i;

    /* renamed from: j */
    private final String f1672j;

    /* renamed from: k */
    private final String f1673k;

    /* renamed from: l */
    private final int f1674l;

    /* renamed from: m */
    private final int f1675m;

    /* renamed from: n */
    private final int f1676n;

    /* renamed from: o */
    private final boolean f1677o = true;

    /* renamed from: p */
    private final boolean f1678p;

    /* renamed from: q */
    private final boolean f1679q;

    /* renamed from: r */
    private final long f1680r;

    /* renamed from: s */
    private final int f1681s;

    /* renamed from: t */
    private final int f1682t = 270;

    /* renamed from: u */
    private final CaptchaListener f1683u;

    /* renamed from: v */
    private CaptchaWebView f1684v;

    /* renamed from: w */
    private View f1685w;

    /* renamed from: x */
    private String f1686x;

    /* renamed from: y */
    private String f1687y;

    /* renamed from: z */
    private boolean f1688z;

    public DialogC2338b(CaptchaConfiguration captchaConfiguration) {
        super(captchaConfiguration.f1620a, C2331R.C2336style.CaptchaDialogStyle);
        boolean z = true;
        this.f1666d = captchaConfiguration.f1620a;
        this.f1667e = captchaConfiguration.f1621b;
        this.f1665c = captchaConfiguration.f1622c;
        this.f1668f = captchaConfiguration.f1623d;
        this.f1669g = captchaConfiguration.f1624e;
        this.f1670h = captchaConfiguration.f1625f;
        this.f1671i = captchaConfiguration.f1626g;
        this.f1672j = captchaConfiguration.f1627h;
        this.f1673k = captchaConfiguration.f1628i;
        this.f1674l = captchaConfiguration.f1629j;
        this.f1675m = captchaConfiguration.f1630k;
        int i = captchaConfiguration.f1631l;
        this.f1676n = i == 0 ? m2015a(0) : i;
        this.f1678p = captchaConfiguration.f1635p;
        this.f1679q = captchaConfiguration.f1636q;
        this.f1680r = captchaConfiguration.f1633n;
        this.f1681s = captchaConfiguration.f1637r;
        this.f1683u = captchaConfiguration.f1632m;
        this.f1686x = captchaConfiguration.f1638s;
        this.f1687y = captchaConfiguration.f1639t;
        this.f1688z = captchaConfiguration.f1623d != CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE ? false : z;
        this.f1664b = captchaConfiguration.f1634o;
        this.f1662A = captchaConfiguration.f1640u;
        m2018g();
    }

    /* renamed from: a */
    private int m2015a(int i) {
        DisplayMetrics displayMetrics = this.f1666d.getResources().getDisplayMetrics();
        int i2 = displayMetrics.widthPixels;
        int i3 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        if (i >= 270) {
            return i;
        }
        if (i3 < i2) {
            i2 = (i3 * 3) / 4;
        }
        int i4 = (i2 * 4) / 5;
        return ((int) (((float) i4) / f)) < 270 ? (int) (f * 270.0f) : i4;
    }

    /* renamed from: f */
    private void m2017f() {
        float f;
        Window window;
        C2342d.m2041a("%s", "设置ContentView");
        View view = this.f1685w;
        if (view != null) {
            setContentView(view);
        } else {
            setContentView(C2331R.C2335layout.dailog_captcha);
        }
        if (this.f1684v == null) {
            this.f1684v = (CaptchaWebView) findViewById(C2331R.C2334id.web_view);
            this.f1684v.setCaptchaListener(this.f1683u);
        }
        findViewById(C2331R.C2334id.img_btn_close).setOnClickListener(new View.OnClickListener() {
            /* class com.netease.nis.captcha.DialogC2338b.View$OnClickListenerC23391 */

            public void onClick(View view) {
                if (DialogC2338b.this.f1688z) {
                    this.hide();
                    DialogC2338b.this.f1663a = true;
                    return;
                }
                this.dismiss();
            }
        });
        this.f1685w.setVisibility(4);
        if (this.f1664b) {
            findViewById(C2331R.C2334id.img_btn_close).setVisibility(4);
        }
        if (this.f1668f == CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE) {
            window = getWindow();
            f = 0.0f;
        } else {
            window = getWindow();
            f = this.f1670h;
        }
        window.setDimAmount(f);
        setCanceledOnTouchOutside(this.f1678p);
    }

    /* renamed from: g */
    private void m2018g() {
        C2342d.m2041a("set dialog position x:%d y:%d width:%d", Integer.valueOf(this.f1674l), Integer.valueOf(this.f1675m), Integer.valueOf(this.f1676n));
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        int i = this.f1674l;
        if (i != -1) {
            attributes.gravity = 3 | attributes.gravity;
            attributes.x = i;
        }
        int i2 = this.f1675m;
        if (i2 != -1) {
            attributes.gravity |= 48;
            attributes.y = i2;
        }
        int i3 = this.f1676n;
        if (i3 != 0) {
            attributes.width = i3;
        }
        attributes.gravity = 17;
        getWindow().setAttributes(attributes);
    }

    /* renamed from: h */
    private String m2019h() {
        float f = getContext().getResources().getDisplayMetrics().density;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("file:///android_asset/" + C2337a.m2013a(this.f1666d).mo35749a());
        stringBuffer.append("?captchaId=" + this.f1667e);
        if (this.f1668f == CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE) {
            stringBuffer.append("&mode=bind");
        }
        stringBuffer.append("&os=android");
        stringBuffer.append("&osVer=" + Build.VERSION.RELEASE);
        stringBuffer.append("&sdkVer=3.1.6");
        float f2 = ((float) this.f1676n) / f;
        try {
            stringBuffer.append("&popupStyles.width=" + URLEncoder.encode(String.valueOf(f2), EncryptUtil.CHARSET));
        } catch (UnsupportedEncodingException e) {
            e.printStackTrace();
            stringBuffer.append("&popupStyles.width=" + f2);
        }
        String a = C2342d.m2038a(this.f1669g);
        if (!TextUtils.isEmpty(a)) {
            stringBuffer.append("&lang=" + a);
        }
        if (!TextUtils.isEmpty(this.f1671i)) {
            stringBuffer.append("&slideIcon=" + this.f1671i);
        }
        if (!TextUtils.isEmpty(this.f1672j)) {
            stringBuffer.append("&slideIconMoving=" + this.f1672j);
        }
        if (!TextUtils.isEmpty(this.f1673k)) {
            stringBuffer.append("&slideIconError=" + this.f1673k);
        }
        stringBuffer.append("&defaultFallback=" + this.f1679q);
        stringBuffer.append("&errorFallbackCount=" + this.f1681s);
        stringBuffer.append("&mobileTimeout=" + this.f1680r);
        if (!TextUtils.isEmpty(this.f1686x)) {
            stringBuffer.append("&apiServer=" + this.f1686x);
        }
        if (!TextUtils.isEmpty(this.f1687y)) {
            stringBuffer.append("&staticServer=" + this.f1687y);
        }
        if (!TextUtils.isEmpty(this.f1662A)) {
            stringBuffer.append("&protocol=" + this.f1662A);
        }
        return stringBuffer.toString();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo35750a() {
        this.f1685w = LayoutInflater.from(this.f1666d).inflate(C2331R.C2335layout.dailog_captcha, (ViewGroup) null);
        this.f1684v = (CaptchaWebView) this.f1685w.findViewById(C2331R.C2334id.web_view);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo35751a(boolean z) {
        this.f1663a = z;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo35752b() {
        ViewGroup.LayoutParams layoutParams = this.f1684v.getLayoutParams();
        int i = this.f1676n;
        if (i != 0) {
            layoutParams.width = i;
        }
        layoutParams.height = -2;
        this.f1684v.setLayoutParams(layoutParams);
        C2342d.m2041a("%s", "request url is:" + m2019h());
        this.f1684v.addJavascriptInterface(new C2344e(this.f1666d), "JSInterface");
        this.f1684v.loadUrl(m2019h());
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo35753c() {
        String h = m2019h();
        C2342d.m2041a("%s", "reload url is:" + h);
        this.f1684v.loadUrl(h);
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public WebView mo35754d() {
        return this.f1684v;
    }

    public void dismiss() {
        try {
            if (this.f1666d != null && !((Activity) this.f1666d).isFinishing()) {
                super.dismiss();
            }
        } catch (Exception e) {
            C2342d.m2045b(Captcha.TAG, "Captcha  Dialog dismiss Error: %s", e.toString());
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!this.f1664b || keyEvent.getKeyCode() != 4) {
            return super.dispatchKeyEvent(keyEvent);
        }
        return true;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: e */
    public View mo35757e() {
        return this.f1685w;
    }

    public void onBackPressed() {
        super.onBackPressed();
        if (this.f1688z) {
            hide();
            this.f1663a = true;
        }
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        m2017f();
    }

    public void show() {
        try {
            if (this.f1666d != null && !((Activity) this.f1666d).isFinishing()) {
                super.show();
            }
        } catch (Exception e) {
            C2342d.m2045b("Captcha  Dialog show Error:%s", e.toString());
        }
    }
}
