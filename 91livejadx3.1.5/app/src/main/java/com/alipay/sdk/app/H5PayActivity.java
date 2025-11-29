package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.sys.a;
import com.alipay.sdk.util.c;
import com.alipay.sdk.util.n;
import com.alipay.sdk.widget.g;
import com.alipay.sdk.widget.h;
import com.alipay.sdk.widget.j;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;

/* loaded from: classes2.dex */
public class H5PayActivity extends Activity {

    /* renamed from: a  reason: collision with root package name */
    private g f330a;

    /* renamed from: b  reason: collision with root package name */
    private String f331b;
    private String c;
    private String d;
    private String e;
    private boolean f;
    private String g;

    @Override // android.app.Activity
    protected void onCreate(Bundle bundle) {
        b();
        super.onCreate(bundle);
        try {
            a a2 = a.C0011a.a(getIntent());
            if (a2 == null) {
                finish();
                return;
            }
            if (!com.alipay.sdk.data.a.j().b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f331b = extras.getString("url", null);
                if (!n.d(this.f331b)) {
                    finish();
                    return;
                }
                this.d = extras.getString("cookie", null);
                this.c = extras.getString("method", null);
                this.e = extras.getString(ConstantUtils.WEB_VIEW_TITLE, null);
                this.g = extras.getString(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v1");
                this.f = extras.getBoolean("backisexit", false);
                try {
                    if ("v2".equals(this.g)) {
                        j jVar = new j(this, a2);
                        setContentView(jVar);
                        jVar.a(this.e, this.c, this.f);
                        jVar.a(this.f331b);
                        this.f330a = jVar;
                        return;
                    }
                    this.f330a = new h(this, a2);
                    setContentView(this.f330a);
                    this.f330a.a(this.f331b, this.d);
                    this.f330a.a(this.f331b);
                } catch (Throwable th) {
                    com.alipay.sdk.app.statistic.a.a(a2, "biz", "GetInstalledAppEx", th);
                    finish();
                }
            } catch (Exception unused) {
                finish();
            }
        } catch (Exception unused2) {
            finish();
        }
    }

    private void b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            c.a(th);
        }
    }

    @Override // android.app.Activity
    public void onBackPressed() {
        g gVar = this.f330a;
        if (gVar instanceof h) {
            gVar.b();
            return;
        }
        if (!gVar.b()) {
            super.onBackPressed();
        }
        j.a(j.c());
        finish();
    }

    @Override // android.app.Activity
    public void finish() {
        a();
        super.finish();
    }

    public void a() {
        Object obj = PayTask.f336a;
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
        g gVar = this.f330a;
        if (gVar != null) {
            gVar.a();
        }
    }

    @Override // android.app.Activity
    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable th) {
            try {
                com.alipay.sdk.app.statistic.a.a(a.C0011a.a(getIntent()), "biz", "H5PayDataAnalysisError", th);
            } catch (Throwable unused) {
            }
        }
    }
}
