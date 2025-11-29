package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p108b.C1446a;
import com.alipay.sdk.p114g.C1473a;
import com.alipay.sdk.util.C1487e;
import com.alipay.sdk.util.C1498l;
import com.alipay.sdk.widget.AbstractC1508c;
import com.alipay.sdk.widget.C1509d;
import com.lzy.okgo.cookie.SerializableCookie;

/* loaded from: classes.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    private AbstractC1508c f9621a;

    /* renamed from: b */
    private String f9622b;

    /* renamed from: c */
    private String f9623c;

    /* renamed from: d */
    private String f9624d;

    /* renamed from: e */
    private String f9625e;

    /* renamed from: f */
    private boolean f9626f;

    /* renamed from: g */
    private String f9627g;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        m28984b();
        super.onCreate(bundle);
        try {
            C1473a a = C1473a.C1474a.m28772a(getIntent());
            if (a == null) {
                finish();
                return;
            }
            if (!C1446a.m28867p().m28882b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f9622b = extras.getString("url", null);
                if (!C1498l.m28618d(this.f9622b)) {
                    finish();
                    return;
                }
                this.f9624d = extras.getString(SerializableCookie.COOKIE, null);
                this.f9623c = extras.getString("method", null);
                this.f9625e = extras.getString("title", null);
                this.f9627g = extras.getString("version", AbstractC1508c.f10046b);
                this.f9626f = extras.getBoolean("backisexit", false);
                try {
                    C1509d dVar = new C1509d(this, a, this.f9627g);
                    setContentView(dVar);
                    dVar.m28581a(this.f9625e, this.f9623c, this.f9626f);
                    dVar.m28588a(this.f9622b, this.f9624d);
                    dVar.mo28583a(this.f9622b);
                    this.f9621a = dVar;
                } catch (Throwable th) {
                    C1436a.m28941a(a, C1442b.f9735b, "GetInstalledAppEx", th);
                    finish();
                }
            } catch (Exception unused) {
                finish();
            }
        } catch (Exception unused2) {
            finish();
        }
    }

    /* renamed from: b */
    private void m28984b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            C1487e.m28689a(th);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC1508c cVar = this.f9621a;
        if (cVar == null) {
            finish();
        } else if (cVar.m28587c()) {
            cVar.mo28579b();
        } else {
            if (!cVar.mo28579b()) {
                super.onBackPressed();
            }
            C1443b.m28901a(C1443b.m28898c());
            finish();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        mo28985a();
        super.finish();
    }

    /* renamed from: a */
    public void mo28985a() {
        Object obj = PayTask.f9657a;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC1508c cVar = this.f9621a;
        if (cVar != null) {
            cVar.mo28586a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                C1436a.m28941a(C1473a.C1474a.m28772a(getIntent()), C1442b.f9735b, C1442b.f9755v, th);
            } catch (Throwable unused) {
            }
        }
    }
}
