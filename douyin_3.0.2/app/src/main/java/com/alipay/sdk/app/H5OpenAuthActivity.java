package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.app.p107a.C1436a;
import com.alipay.sdk.app.p107a.C1442b;
import com.alipay.sdk.p114g.C1473a;

/* loaded from: classes.dex */
public class H5OpenAuthActivity extends H5PayActivity {

    /* renamed from: a */
    private boolean f9620a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    /* renamed from: a */
    public void mo28985a() {
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            C1473a a = C1473a.C1474a.m28772a(intent);
            if (a == null) {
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
                C1436a.m28940a(a, C1442b.f9735b, C1442b.f9725ak, th, (intent == null || intent.getData() == null) ? "null" : intent.getData().toString());
                this.f9620a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f9620a) {
            try {
                C1473a a = C1473a.C1474a.m28772a(getIntent());
                if (a != null) {
                    C1436a.m28938b(this, a, "", a.f9923q);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }
}
