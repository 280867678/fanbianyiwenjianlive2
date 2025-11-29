package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.app.statistic.c;
import com.alipay.sdk.sys.a;
import com.amazonaws.services.s3.internal.Constants;

/* loaded from: classes.dex */
public class H5OpenAuthActivity extends H5PayActivity {
    private boolean a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    public void a() {
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            a a = a.C0014a.a(intent);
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
                com.alipay.sdk.app.statistic.a.a(a, c.b, c.ai, th, (intent == null || intent.getData() == null) ? Constants.NULL_VERSION_ID : intent.getData().toString());
                this.a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    protected void onDestroy() {
        if (this.a) {
            try {
                a a = a.C0014a.a(getIntent());
                if (a != null) {
                    com.alipay.sdk.app.statistic.a.b(this, a, "", a.p);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }
}
