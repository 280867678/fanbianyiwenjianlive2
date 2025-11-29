package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p115b.C1658a;
import com.alipay.sdk.p121g.C1685a;
import com.alipay.sdk.util.C1699e;
import com.alipay.sdk.util.C1710l;
import com.alipay.sdk.widget.AbstractC1720c;
import com.alipay.sdk.widget.C1721d;
import com.lzy.okgo.cookie.SerializableCookie;

/* loaded from: classes.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    private AbstractC1720c f11151a;

    /* renamed from: b */
    private String f11152b;

    /* renamed from: c */
    private String f11153c;

    /* renamed from: d */
    private String f11154d;

    /* renamed from: e */
    private String f11155e;

    /* renamed from: f */
    private boolean f11156f;

    /* renamed from: g */
    private String f11157g;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        m32828b();
        super.onCreate(bundle);
        try {
            C1685a a = C1685a.C1686a.m32616a(getIntent());
            if (a == null) {
                finish();
                return;
            }
            if (!C1658a.m32711p().m32726b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f11152b = extras.getString("url", null);
                if (!C1710l.m32462d(this.f11152b)) {
                    finish();
                    return;
                }
                this.f11154d = extras.getString(SerializableCookie.COOKIE, null);
                this.f11153c = extras.getString("method", null);
                this.f11155e = extras.getString("title", null);
                this.f11157g = extras.getString("version", AbstractC1720c.f11576b);
                this.f11156f = extras.getBoolean("backisexit", false);
                try {
                    C1721d dVar = new C1721d(this, a, this.f11157g);
                    setContentView(dVar);
                    dVar.m32425a(this.f11155e, this.f11153c, this.f11156f);
                    dVar.m32432a(this.f11152b, this.f11154d);
                    dVar.mo32427a(this.f11152b);
                    this.f11151a = dVar;
                } catch (Throwable th) {
                    C1648a.m32785a(a, C1654b.f11265b, "GetInstalledAppEx", th);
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
    private void m32828b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            C1699e.m32533a(th);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC1720c cVar = this.f11151a;
        if (cVar == null) {
            finish();
        } else if (cVar.m32431c()) {
            cVar.mo32423b();
        } else {
            if (!cVar.mo32423b()) {
                super.onBackPressed();
            }
            C1655b.m32745a(C1655b.m32742c());
            finish();
        }
    }

    @Override // android.app.Activity
    public void finish() {
        mo32829a();
        super.finish();
    }

    /* renamed from: a */
    public void mo32829a() {
        Object obj = PayTask.f11187a;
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
        AbstractC1720c cVar = this.f11151a;
        if (cVar != null) {
            cVar.mo32430a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                C1648a.m32785a(C1685a.C1686a.m32616a(getIntent()), C1654b.f11265b, C1654b.f11285v, th);
            } catch (Throwable unused) {
            }
        }
    }
}
