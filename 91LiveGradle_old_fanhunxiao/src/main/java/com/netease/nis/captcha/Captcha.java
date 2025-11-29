package com.netease.nis.captcha;

import android.content.DialogInterface;
import com.netease.nis.captcha.CaptchaConfiguration;

public class Captcha {
    public static final int NO_NETWORK = 2001;
    public static final int SDK_INTERNAL_ERROR = 2000;
    public static final String SDK_VERSION = "3.1.6";
    public static final String TAG = "Captcha";
    public static final int WEB_VIEW_HTTPS_ERROR = 2004;
    public static final int WEB_VIEW_HTTP_ERROR = 2003;
    public static final int WEB_VIEW_REQUEST_ERROR = 2002;

    /* renamed from: a */
    private static Captcha f1613a;

    /* renamed from: b */
    private CaptchaConfiguration f1614b;

    /* renamed from: c */
    private DialogC2340c f1615c;

    /* renamed from: d */
    private DialogC2338b f1616d;

    /* renamed from: e */
    private boolean f1617e = true;

    /* renamed from: f */
    private boolean f1618f;

    private Captcha() {
    }

    /* renamed from: e */
    private void m2002e() {
        this.f1615c = new DialogC2340c(this.f1614b.f1620a);
        this.f1615c.mo35763a(this.f1614b.f1641v);
        this.f1615c.mo35762a(this.f1614b.f1642w);
        this.f1615c.mo35764b(this.f1614b.f1643x);
        this.f1615c.show();
    }

    /* renamed from: f */
    private void m2003f() {
        DialogC2338b bVar = this.f1616d;
        if (bVar != null) {
            bVar.setOnDismissListener(new DialogInterface.OnDismissListener() {
                /* class com.netease.nis.captcha.Captcha.DialogInterface$OnDismissListenerC23281 */

                public void onDismiss(DialogInterface dialogInterface) {
                    if (Captcha.this.f1617e) {
                        if (Captcha.this.f1616d != null) {
                            Captcha.this.f1616d.mo35751a(true);
                        }
                    } else if (!Captcha.this.f1618f && Captcha.this.f1614b != null) {
                        Captcha.this.f1614b.f1632m.onClose();
                    }
                }
            });
        }
    }

    public static Captcha getInstance() {
        if (f1613a == null) {
            synchronized (Captcha.class) {
                if (f1613a == null) {
                    f1613a = new Captcha();
                }
            }
        }
        return f1613a;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo35706a() {
        if (this.f1616d == null) {
            this.f1616d = new DialogC2338b(this.f1614b);
            this.f1616d.mo35750a();
        }
        this.f1616d.mo35752b();
        m2003f();
    }

    /* access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo35707a(boolean z) {
        this.f1618f = z;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: b */
    public DialogC2340c mo35708b() {
        return this.f1615c;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: c */
    public DialogC2338b mo35709c() {
        return this.f1616d;
    }

    /* access modifiers changed from: package-private */
    /* renamed from: d */
    public CaptchaConfiguration mo35710d() {
        return this.f1614b;
    }

    public void destroy() {
        DialogC2340c cVar = this.f1615c;
        if (cVar != null) {
            if (cVar.isShowing()) {
                this.f1615c.dismiss();
            }
            this.f1615c = null;
        }
        DialogC2338b bVar = this.f1616d;
        if (bVar != null) {
            if (bVar.isShowing()) {
                this.f1616d.dismiss();
            }
            this.f1616d = null;
        }
        if (this.f1614b != null) {
            this.f1614b = null;
        }
    }

    public void destroy(boolean z) {
        DialogC2340c cVar = this.f1615c;
        if (cVar != null) {
            if (cVar.isShowing()) {
                this.f1615c.dismiss();
            }
            this.f1615c = null;
        }
        DialogC2338b bVar = this.f1616d;
        if (bVar != null) {
            if (bVar.isShowing()) {
                this.f1616d.dismiss();
            }
            if (z) {
                this.f1616d.mo35754d().pauseTimers();
            }
            this.f1616d = null;
        }
        if (this.f1614b != null) {
            this.f1614b = null;
        }
    }

    public Captcha init(CaptchaConfiguration captchaConfiguration) {
        if (captchaConfiguration == null) {
            throw new IllegalArgumentException("CaptchaConfiguration  is not allowed to be null");
        } else if (captchaConfiguration.f1632m != null) {
            this.f1614b = captchaConfiguration;
            CaptchaConfiguration captchaConfiguration2 = this.f1614b;
            C2342d.m2039a(captchaConfiguration2.f1620a, captchaConfiguration2.f1624e);
            this.f1617e = captchaConfiguration.f1623d == CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE;
            return this;
        } else {
            throw new IllegalStateException("you must set a CaptchaListener before use it");
        }
    }

    public void validate() {
        if (!C2342d.m2044a(this.f1614b.f1620a)) {
            m2002e();
            this.f1615c.mo35766c(C2331R.string.tip_no_network);
            this.f1614b.f1632m.onError(2001, "no network,please check your network");
            return;
        }
        DialogC2338b bVar = this.f1616d;
        if (bVar == null || !bVar.f1663a || this.f1618f) {
            this.f1618f = false;
            this.f1616d = new DialogC2338b(this.f1614b);
            this.f1616d.mo35750a();
            m2002e();
            mo35706a();
            return;
        }
        bVar.show();
        this.f1618f = false;
    }
}
