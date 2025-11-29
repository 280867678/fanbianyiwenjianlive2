package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.app.statistic.C2568a;
import com.alipay.sdk.data.C2578a;
import com.alipay.sdk.sys.C2605a;
import com.alipay.sdk.util.C2613c;
import com.alipay.sdk.util.C2625k;
import com.alipay.sdk.widget.AbstractC2635c;
import com.alipay.sdk.widget.C2636d;
import com.hex.wanshiwu.v2.nidongde.videolist.NiDongDeListActivity;
import com.lody.virtual.server.p371pm.VUserManagerService;

/* loaded from: classes.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    public AbstractC2635c f8760a;

    /* renamed from: b */
    public String f8761b;

    /* renamed from: c */
    public String f8762c;

    /* renamed from: d */
    public String f8763d;

    /* renamed from: e */
    public String f8764e;

    /* renamed from: f */
    public boolean f8765f;

    /* renamed from: g */
    public String f8766g;

    /* renamed from: a */
    public void mo35713a() {
        Object obj = PayTask.f8792a;
        synchronized (obj) {
            try {
                obj.notify();
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: b */
    public final void m35712b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            C2613c.m35466a(th);
        }
    }

    @Override // android.app.Activity
    public void finish() {
        mo35713a();
        super.finish();
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC2635c cVar = this.f8760a;
        if (cVar == null) {
            finish();
        } else if (cVar.m35370c()) {
            cVar.mo35362b();
        } else {
            if (!cVar.mo35362b()) {
                super.onBackPressed();
            }
            C2566b.m35676a(C2566b.m35673c());
            finish();
        }
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    @Override // android.app.Activity
    public void onCreate(Bundle bundle) {
        m35712b();
        super.onCreate(bundle);
        try {
            C2605a a = C2605a.C2606a.m35507a(getIntent());
            if (a == null) {
                finish();
                return;
            }
            if (!C2578a.m35606p().m35621b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f8761b = extras.getString("url", null);
                if (!C2625k.m35397d(this.f8761b)) {
                    finish();
                    return;
                }
                this.f8763d = extras.getString("cookie", null);
                this.f8762c = extras.getString("method", null);
                this.f8764e = extras.getString(NiDongDeListActivity.TITLE, null);
                this.f8766g = extras.getString(VUserManagerService.ATTR_USER_VERSION, "v1");
                this.f8765f = extras.getBoolean("backisexit", false);
                try {
                    C2636d dVar = new C2636d(this, a, this.f8766g);
                    setContentView(dVar);
                    dVar.m35364a(this.f8764e, this.f8762c, this.f8765f);
                    dVar.m35371a(this.f8761b, this.f8763d);
                    dVar.m35366a(this.f8761b);
                    this.f8760a = dVar;
                } catch (Throwable th) {
                    C2568a.m35664a(a, "biz", "GetInstalledAppEx", th);
                    finish();
                }
            } catch (Exception unused) {
                finish();
            }
        } catch (Exception unused2) {
            finish();
        }
    }

    @Override // android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        AbstractC2635c cVar = this.f8760a;
        if (cVar != null) {
            cVar.mo35369a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                C2568a.m35664a(C2605a.C2606a.m35507a(getIntent()), "biz", "H5PayDataAnalysisError", th);
            } catch (Throwable unused) {
            }
        }
    }
}
