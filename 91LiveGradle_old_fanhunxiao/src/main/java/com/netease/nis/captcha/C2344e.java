package com.netease.nis.captcha;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import com.netease.nis.captcha.CaptchaConfiguration;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.netease.nis.captcha.e */
public class C2344e {

    /* renamed from: a */
    private Captcha f1702a = Captcha.getInstance();

    /* renamed from: b */
    private Context f1703b;

    /* renamed from: c */
    private final DialogC2338b f1704c = this.f1702a.mo35709c();

    /* renamed from: d */
    private final CaptchaConfiguration f1705d = this.f1702a.mo35710d();

    /* renamed from: e */
    private final CaptchaListener f1706e = this.f1705d.f1632m;

    /* renamed from: f */
    private final CaptchaWebView f1707f = ((CaptchaWebView) this.f1704c.mo35754d());

    /* renamed from: g */
    private final DialogC2340c f1708g = this.f1702a.mo35708b();

    public C2344e(Context context) {
        this.f1703b = context;
    }

    /* renamed from: a */
    private void m2047a() {
        ((Activity) this.f1703b).runOnUiThread(new Runnable() {
            /* class com.netease.nis.captcha.C2344e.RunnableC23473 */

            public void run() {
                if (!C2344e.this.f1704c.isShowing()) {
                    C2344e.this.f1704c.show();
                }
            }
        });
    }

    /* renamed from: b */
    private void m2049b() {
        if (this.f1707f != null) {
            C2342d.m2041a("%s", "智能无感知调用captchaVerify");
            ((Activity) this.f1703b).runOnUiThread(new Runnable() {
                /* class com.netease.nis.captcha.C2344e.RunnableC23484 */

                public void run() {
                    C2344e.this.f1707f.loadUrl("javascript:captchaVerify()");
                }
            });
        }
    }

    /* renamed from: c */
    private void m2051c() {
        ((Activity) this.f1703b).runOnUiThread(new Runnable() {
            /* class com.netease.nis.captcha.C2344e.RunnableC23495 */

            public void run() {
                if (C2344e.this.f1705d.f1623d == CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE) {
                    C2344e.this.f1704c.getWindow().setDimAmount(C2344e.this.f1705d.f1625f);
                }
                if (C2344e.this.f1704c.mo35757e().getVisibility() == 4) {
                    C2342d.m2041a("%s", "显示验证码视图");
                    C2344e.this.f1704c.mo35757e().setVisibility(0);
                }
            }
        });
    }

    /* renamed from: d */
    private void m2053d() {
        if (this.f1702a.mo35708b() != null) {
            this.f1702a.mo35708b().dismiss();
        }
    }

    @JavascriptInterface
    public void onError(String str) {
        C2342d.m2041a("%s", "onError is callback" + str);
        this.f1704c.dismiss();
        try {
            JSONObject jSONObject = new JSONObject(str);
            int i = jSONObject.getInt("code");
            String string = jSONObject.getString("message");
            if (this.f1706e != null) {
                this.f1706e.onError(i, string);
            }
        } catch (JSONException e) {
            e.printStackTrace();
            C2342d.m2041a("%s", "onError is callback" + str);
            CaptchaListener captchaListener = this.f1706e;
            if (captchaListener != null) {
                captchaListener.onError(2000, e.toString());
            }
        }
        if (this.f1708g != null) {
            ((Activity) this.f1703b).runOnUiThread(new Runnable() {
                /* class com.netease.nis.captcha.C2344e.RunnableC23462 */

                public void run() {
                    if (!C2344e.this.f1708g.isShowing()) {
                        C2344e.this.f1708g.show();
                    }
                    C2344e.this.f1708g.mo35766c(C2331R.string.tip_load_failed);
                }
            });
        }
    }

    @JavascriptInterface
    public void onLoad() {
        C2342d.m2041a("%s", "onLoad is callback");
        if (this.f1705d.f1623d == CaptchaConfiguration.ModeType.MODE_CAPTCHA) {
            ((Activity) this.f1703b).runOnUiThread(new Runnable() {
                /* class com.netease.nis.captcha.C2344e.RunnableC23451 */

                public void run() {
                    C2344e.this.f1707f.loadUrl("javascript:popupCaptcha()");
                }
            });
        }
    }

    @JavascriptInterface
    public void onReady(int i, int i2) {
        C2342d.m2041a("%s", "onReady is callback");
        m2047a();
        m2053d();
        CaptchaListener captchaListener = this.f1706e;
        if (captchaListener != null) {
            captchaListener.onReady();
        }
        if (this.f1705d.f1623d == CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE) {
            m2049b();
        } else {
            m2051c();
        }
    }

    @JavascriptInterface
    public void onValidate(String str, String str2, String str3, String str4) {
        C2342d.m2041a("result=%s validate =%s message =%s next=%s", str, str2, str3, str4);
        if (!TextUtils.isEmpty(str4) && str4.equals("true")) {
            m2051c();
        } else if (!TextUtils.isEmpty(str2)) {
            this.f1702a.mo35707a(true);
            this.f1702a.mo35709c().dismiss();
        }
        if (this.f1706e != null && !str4.equals("true")) {
            DialogC2340c cVar = this.f1708g;
            if (cVar != null && !cVar.isShowing()) {
                this.f1708g.dismiss();
            }
            this.f1706e.onValidate(str, str2, str3);
        }
        DialogC2340c cVar2 = this.f1708g;
        if (cVar2 != null && cVar2.isShowing()) {
            this.f1708g.dismiss();
        }
    }
}
