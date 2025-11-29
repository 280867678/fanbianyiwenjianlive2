package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import c.a.b.i.a;
import com.alipay.sdk.app.c.b;

/* loaded from: classes.dex */
public class H5OpenAuthActivity extends H5PayActivity {
    private boolean v0 = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    public void a() {
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    protected void onDestroy() {
        if (this.v0) {
            try {
                a a2 = a.C0092a.a(getIntent());
                if (a2 != null) {
                    com.alipay.sdk.app.c.a.b(this, a2, "", a2.f2635d);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            a a2 = a.C0092a.a(intent);
            if (a2 == null) {
                finish();
                return;
            }
            try {
                super.startActivity(intent);
                Uri data = intent != null ? intent.getData() : null;
                if (data != null && data.toString().startsWith("alipays://platformapi/startapp")) {
                    finish();
                }
            } catch (Throwable th) {
                com.alipay.sdk.app.c.a.a(a2, b.l, b.u0, th, (intent == null || intent.getData() == null) ? "null" : intent.getData().toString());
                this.v0 = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }
}
