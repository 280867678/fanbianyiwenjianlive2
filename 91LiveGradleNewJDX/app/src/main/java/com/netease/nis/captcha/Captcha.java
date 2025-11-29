package com.netease.nis.captcha;

import android.content.DialogInterface;
import com.netease.nis.captcha.CaptchaConfiguration;

/* loaded from: classes3.dex */
public class Captcha {
    public static final int NO_NETWORK = 2001;
    public static final int SDK_INTERNAL_ERROR = 2000;
    public static final String SDK_VERSION = "3.1.6";
    public static final String TAG = "Captcha";
    public static final int WEB_VIEW_HTTPS_ERROR = 2004;
    public static final int WEB_VIEW_HTTP_ERROR = 2003;
    public static final int WEB_VIEW_REQUEST_ERROR = 2002;

    /* renamed from: a  reason: collision with root package name */
    private static Captcha f559a;

    /* renamed from: b  reason: collision with root package name */
    private CaptchaConfiguration f560b;
    private c c;
    private b d;
    private boolean e = true;
    private boolean f;

    private Captcha() {
    }

    private void e() {
        this.c = new c(this.f560b.f562a);
        this.c.a(this.f560b.v);
        this.c.a(this.f560b.w);
        this.c.b(this.f560b.x);
        this.c.show();
    }

    private void f() {
        b bVar = this.d;
        if (bVar != null) {
            bVar.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.netease.nis.captcha.Captcha.1
                @Override // android.content.DialogInterface.OnDismissListener
                public void onDismiss(DialogInterface dialogInterface) {
                    if (Captcha.this.e) {
                        if (Captcha.this.d != null) {
                            Captcha.this.d.a(true);
                        }
                    } else if (!Captcha.this.f && Captcha.this.f560b != null) {
                        Captcha.this.f560b.m.onClose();
                    }
                }
            });
        }
    }

    public static Captcha getInstance() {
        if (f559a == null) {
            synchronized (Captcha.class) {
                if (f559a == null) {
                    f559a = new Captcha();
                }
            }
        }
        return f559a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a() {
        if (this.d == null) {
            this.d = new b(this.f560b);
            this.d.a();
        }
        this.d.b();
        f();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void a(boolean z) {
        this.f = z;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public c b() {
        return this.c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public b c() {
        return this.d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public CaptchaConfiguration d() {
        return this.f560b;
    }

    public void destroy() {
        c cVar = this.c;
        if (cVar != null) {
            if (cVar.isShowing()) {
                this.c.dismiss();
            }
            this.c = null;
        }
        b bVar = this.d;
        if (bVar != null) {
            if (bVar.isShowing()) {
                this.d.dismiss();
            }
            this.d = null;
        }
        if (this.f560b != null) {
            this.f560b = null;
        }
    }

    public void destroy(boolean z) {
        c cVar = this.c;
        if (cVar != null) {
            if (cVar.isShowing()) {
                this.c.dismiss();
            }
            this.c = null;
        }
        b bVar = this.d;
        if (bVar != null) {
            if (bVar.isShowing()) {
                this.d.dismiss();
            }
            if (z) {
                this.d.d().pauseTimers();
            }
            this.d = null;
        }
        if (this.f560b != null) {
            this.f560b = null;
        }
    }

    public Captcha init(CaptchaConfiguration captchaConfiguration) {
        if (captchaConfiguration == null) {
            throw new IllegalArgumentException("CaptchaConfiguration  is not allowed to be null");
        } else if (captchaConfiguration.m != null) {
            this.f560b = captchaConfiguration;
            CaptchaConfiguration captchaConfiguration2 = this.f560b;
            d.a(captchaConfiguration2.f562a, captchaConfiguration2.e);
            this.e = captchaConfiguration.d == CaptchaConfiguration.ModeType.MODE_INTELLIGENT_NO_SENSE;
            return this;
        } else {
            throw new IllegalStateException("you must set a CaptchaListener before use it");
        }
    }

    public void validate() {
        if (!d.a(this.f560b.f562a)) {
            e();
            this.c.c(R.string.tip_no_network);
            this.f560b.m.onError(2001, "no network,please check your network");
            return;
        }
        b bVar = this.d;
        if (bVar == null || !bVar.f569a || this.f) {
            this.f = false;
            this.d = new b(this.f560b);
            this.d.a();
            e();
            a();
            return;
        }
        bVar.show();
        this.f = false;
    }
}
