package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.app.statistic.C0944a;
import com.alipay.sdk.sys.C0978a;

public class H5OpenAuthActivity extends H5PayActivity {

    /* renamed from: a */
    private boolean f903a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    /* renamed from: a */
    public void mo12621a() {
    }

    public void startActivity(Intent intent) {
        try {
            C0978a a = C0978a.C0979a.m1271a(intent);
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
                C0944a.m1109a(a, "biz", "StartActivityEx", th, (intent == null || intent.getData() == null) ? "null" : intent.getData().toString());
                this.f903a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    /* access modifiers changed from: protected */
    @Override // com.alipay.sdk.app.H5PayActivity
    public void onDestroy() {
        if (this.f903a) {
            try {
                C0978a a = C0978a.C0979a.m1271a(getIntent());
                if (a != null) {
                    C0944a.m1111b(this, a, "", a.f1026p);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }
}
