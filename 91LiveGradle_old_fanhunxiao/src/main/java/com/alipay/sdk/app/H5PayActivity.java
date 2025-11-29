package com.alipay.sdk.app;

import android.app.Activity;
import android.content.res.Configuration;
import android.os.Bundle;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.data.C0952a;
import com.alipay.sdk.sys.C0978a;
import com.alipay.sdk.util.C0986c;
import com.alipay.sdk.util.C0998n;
import com.alipay.sdk.widget.AbstractC1008g;
import com.alipay.sdk.widget.C1009h;
import com.alipay.sdk.widget.C1011j;
import com.j256.ormlite.field.DatabaseFieldConfigLoader;
import com.slzhibo.library.utils.ConstantUtils;

public class H5PayActivity extends Activity {

    /* renamed from: a */
    private AbstractC1008g f904a;

    /* renamed from: b */
    private String f905b;

    /* renamed from: c */
    private String f906c;

    /* renamed from: d */
    private String f907d;

    /* renamed from: e */
    private String f908e;

    /* renamed from: f */
    private boolean f909f;

    /* renamed from: g */
    private String f910g;

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        m1052b();
        super.onCreate(bundle);
        try {
            C0978a a = C0978a.C0979a.m1271a(getIntent());
            if (a == null) {
                finish();
                return;
            }
            if (!C0952a.m1149j().mo12676b()) {
                setRequestedOrientation(1);
            } else {
                setRequestedOrientation(3);
            }
            try {
                Bundle extras = getIntent().getExtras();
                this.f905b = extras.getString("url", null);
                if (!C0998n.m1383d(this.f905b)) {
                    finish();
                    return;
                }
                this.f907d = extras.getString("cookie", null);
                this.f906c = extras.getString("method", null);
                this.f908e = extras.getString(ConstantUtils.WEB_VIEW_TITLE, null);
                this.f910g = extras.getString(DatabaseFieldConfigLoader.FIELD_NAME_VERSION, "v1");
                this.f909f = extras.getBoolean("backisexit", false);
                try {
                    if ("v2".equals(this.f910g)) {
                        C1011j jVar = new C1011j(this, a);
                        setContentView(jVar);
                        jVar.mo12758a(this.f908e, this.f906c, this.f909f);
                        jVar.mo12752a(this.f905b);
                        this.f904a = jVar;
                        return;
                    }
                    this.f904a = new C1009h(this, a);
                    setContentView(this.f904a);
                    this.f904a.mo12753a(this.f905b, this.f907d);
                    this.f904a.mo12752a(this.f905b);
                } catch (Throwable th) {
                    C0944a.m1108a(a, "biz", "GetInstalledAppEx", th);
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
    private void m1052b() {
        try {
            super.requestWindowFeature(1);
        } catch (Throwable th) {
            C0986c.m1317a(th);
        }
    }

    public void onBackPressed() {
        AbstractC1008g gVar = this.f904a;
        if (gVar instanceof C1009h) {
            gVar.mo12754b();
            return;
        }
        if (!gVar.mo12754b()) {
            super.onBackPressed();
        }
        C0942j.m1094a(C0942j.m1097c());
        finish();
    }

    public void finish() {
        mo12621a();
        super.finish();
    }

    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0009 */
    /* renamed from: a */
    public void mo12621a() {
        Object obj = PayTask.f916a;
        synchronized (obj) {
            obj.notify();
        }
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        AbstractC1008g gVar = this.f904a;
        if (gVar != null) {
            gVar.mo12751a();
        }
    }

    public void setRequestedOrientation(int i) {
        try {
            super.setRequestedOrientation(i);
        } catch (Throwable unused) {
        }
    }
}
