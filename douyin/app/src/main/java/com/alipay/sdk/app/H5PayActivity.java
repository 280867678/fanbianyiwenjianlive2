package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import c.a.b.i.a;
import com.alipay.sdk.app.c.b;
import com.alipay.sdk.util.e;
import com.alipay.sdk.util.l;
import com.alipay.sdk.widget.c;
import com.alipay.sdk.widget.d;
import com.lzy.okgo.cookie.SerializableCookie;

/* loaded from: classes.dex */
public class H5PayActivity extends Activity {
    private c o0;
    private String p0;
    private String q0;
    private String r0;
    private String s0;
    private boolean t0;
    private String u0;

    private void b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            e.a(th);
        }
    }

    public void a() {
        Object obj = PayTask.h;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Activity
    public void finish() {
        a();
        super.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        c cVar = this.o0;
        if (cVar == null) {
            finish();
        } else if (cVar.c()) {
            cVar.b();
        } else {
            if (!cVar.b()) {
                super.onBackPressed();
            }
            b.a(b.c());
            finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        b();
        super.onCreate(bundle);
        try {
            a a2 = a.C0092a.a(getIntent());
            if (a2 == null) {
                finish();
                return;
            }
            if (!c.a.b.d.a.p().b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.p0 = extras.getString("url", null);
                if (!l.d(this.p0)) {
                    finish();
                    return;
                }
                this.r0 = extras.getString(SerializableCookie.COOKIE, null);
                this.q0 = extras.getString("method", null);
                this.s0 = extras.getString("title", null);
                this.u0 = extras.getString("version", c.q0);
                this.t0 = extras.getBoolean("backisexit", false);
                try {
                    d dVar = new d(this, a2, this.u0);
                    setContentView(dVar);
                    dVar.a(this.s0, this.q0, this.t0);
                    dVar.a(this.p0, this.r0);
                    dVar.a(this.p0);
                    this.o0 = dVar;
                } catch (Throwable th) {
                    com.alipay.sdk.app.c.a.a(a2, b.l, "GetInstalledAppEx", th);
                    finish();
                }
            } catch (Exception unused) {
                finish();
            }
        } catch (Exception unused2) {
            finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        c cVar = this.o0;
        if (cVar != null) {
            cVar.a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                com.alipay.sdk.app.c.a.a(a.C0092a.a(getIntent()), b.l, b.F, th);
            } catch (Throwable unused) {
            }
        }
    }
}
