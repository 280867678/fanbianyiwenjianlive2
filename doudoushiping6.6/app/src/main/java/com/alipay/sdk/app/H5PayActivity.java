package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p080b.C2746a;
import com.alipay.sdk.p086g.C2773a;
import com.alipay.sdk.util.C2788e;
import com.alipay.sdk.util.C2799o;
import com.alipay.sdk.widget.AbstractC2809g;
import com.alipay.sdk.widget.C2810h;
import com.alipay.sdk.widget.C2812j;
import com.youdao.sdk.p449a.C17318i;

/* loaded from: classes2.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a */
    private AbstractC2809g f5392a;

    /* renamed from: b */
    private String f5393b;

    /* renamed from: c */
    private String f5394c;

    /* renamed from: d */
    private String f5395d;

    /* renamed from: e */
    private String f5396e;

    /* renamed from: f */
    private boolean f5397f;

    /* renamed from: g */
    private String f5398g;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        m66874b();
        super.onCreate(bundle);
        try {
            C2773a a = C2773a.C2774a.m66666a(getIntent());
            if (a == null) {
                finish();
                return;
            }
            if (!C2746a.m66762j().m66771b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f5393b = extras.getString("url", null);
                if (!C2799o.m66511d(this.f5393b)) {
                    finish();
                    return;
                }
                this.f5395d = extras.getString("cookie", null);
                this.f5394c = extras.getString("method", null);
                this.f5396e = extras.getString("title", null);
                this.f5398g = extras.getString("version", "v1");
                this.f5397f = extras.getBoolean("backisexit", false);
                try {
                    if (C17318i.f55063l.equals(this.f5398g)) {
                        C2812j jVar = new C2812j(this, a);
                        setContentView(jVar);
                        jVar.m66478a(this.f5396e, this.f5394c, this.f5397f);
                        jVar.mo66480a(this.f5393b);
                        this.f5392a = jVar;
                        return;
                    }
                    this.f5392a = new C2810h(this, a);
                    setContentView(this.f5392a);
                    this.f5392a.m66485a(this.f5393b, this.f5395d);
                    this.f5392a.mo66480a(this.f5393b);
                } catch (Throwable th) {
                    C2728a.m66835a(a, C2734c.f5493b, "GetInstalledAppEx", th);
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
    private void m66874b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            C2788e.m66577a(th);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        AbstractC2809g gVar = this.f5392a;
        if (gVar instanceof C2810h) {
            gVar.mo66476b();
            return;
        }
        if (!gVar.mo66476b()) {
            super.onBackPressed();
        }
        C2743j.m66790a(C2743j.m66787c());
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        mo66875a();
        super.finish();
    }

    /* renamed from: a */
    public void mo66875a() {
        Object obj = PayTask.f5426a;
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
        AbstractC2809g gVar = this.f5392a;
        if (gVar != null) {
            gVar.mo66483a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                C2728a.m66835a(C2773a.C2774a.m66666a(getIntent()), C2734c.f5493b, C2734c.f5512u, th);
            } catch (Throwable unused) {
            }
        }
    }
}
