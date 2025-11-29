package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.data.C1004a;
import com.alipay.sdk.packet.AbstractC1022e;
import com.alipay.sdk.sys.C1031a;
import com.alipay.sdk.util.C1040c;
import com.alipay.sdk.util.C1052n;
import com.alipay.sdk.widget.AbstractC1062g;
import com.alipay.sdk.widget.C1063h;
import com.alipay.sdk.widget.C1065j;
import com.youdao.sdk.common.YoudaoParams;

/* loaded from: classes.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    private AbstractC1062g f246a;

    /* renamed from: b */
    private String f247b;

    /* renamed from: c */
    private String f248c;

    /* renamed from: d */
    private String f249d;

    /* renamed from: e */
    private String f250e;

    /* renamed from: f */
    private boolean f251f;

    /* renamed from: g */
    private String f252g;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        m2302b();
        super.onCreate(bundle);
        try {
            C1031a a = C1031a.C1032a.m2091a(getIntent());
            if (a == null) {
                finish();
                return;
            }
            if (!C1004a.m2192j().m2201b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f247b = extras.getString("url", null);
                if (!C1052n.m1962d(this.f247b)) {
                    finish();
                    return;
                }
                this.f249d = extras.getString("cookie", null);
                this.f248c = extras.getString(AbstractC1022e.f549q, null);
                this.f250e = extras.getString("title", null);
                this.f252g = extras.getString("version", "v1");
                this.f251f = extras.getBoolean("backisexit", false);
                try {
                    if (YoudaoParams.API_VERSION_AUTH.equals(this.f252g)) {
                        C1065j jVar = new C1065j(this, a);
                        setContentView(jVar);
                        jVar.m1929a(this.f250e, this.f248c, this.f251f);
                        jVar.mo1931a(this.f247b);
                        this.f246a = jVar;
                        return;
                    }
                    this.f246a = new C1063h(this, a);
                    setContentView(this.f246a);
                    this.f246a.m1936a(this.f247b, this.f249d);
                    this.f246a.mo1931a(this.f247b);
                } catch (Throwable th) {
                    C0994a.m2246a(a, C1000c.f373b, "GetInstalledAppEx", th);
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
    private void m2302b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            C1040c.m2031a(th);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC1062g gVar = this.f246a;
        if (gVar instanceof C1063h) {
            gVar.mo1927b();
            return;
        }
        if (!gVar.mo1927b()) {
            super.onBackPressed();
        }
        C0992j.m2261a(C0992j.m2258c());
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        mo2303a();
        super.finish();
    }

    /* renamed from: a */
    public void mo2303a() {
        Object obj = PayTask.f276a;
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
        AbstractC1062g gVar = this.f246a;
        if (gVar != null) {
            gVar.mo1934a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                C0994a.m2246a(C1031a.C1032a.m2091a(getIntent()), C1000c.f373b, C1000c.f392u, th);
            } catch (Throwable unused) {
            }
        }
    }
}
