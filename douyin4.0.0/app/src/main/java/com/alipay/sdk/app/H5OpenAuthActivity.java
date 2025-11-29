package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.app.p114a.C1648a;
import com.alipay.sdk.app.p114a.C1654b;
import com.alipay.sdk.p121g.C1685a;

/* loaded from: classes.dex */
public class H5OpenAuthActivity extends H5PayActivity {

    /* renamed from: a */
    private boolean f11150a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    /* renamed from: a */
    public void mo32829a() {
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            C1685a a = C1685a.C1686a.m32616a(intent);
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
                C1648a.m32784a(a, C1654b.f11265b, C1654b.f11255ak, th, (intent == null || intent.getData() == null) ? "null" : intent.getData().toString());
                this.f11150a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f11150a) {
            try {
                C1685a a = C1685a.C1686a.m32616a(getIntent());
                if (a != null) {
                    C1648a.m32782b(this, a, "", a.f11453q);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }
}
