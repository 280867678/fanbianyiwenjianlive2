package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.app.statistic.C0994a;
import com.alipay.sdk.app.statistic.C1000c;
import com.alipay.sdk.sys.C1031a;
import com.amazonaws.services.p025s3.internal.Constants;

/* loaded from: classes.dex */
public class H5OpenAuthActivity extends H5PayActivity {

    /* renamed from: a */
    private boolean f245a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    /* renamed from: a */
    public void mo2303a() {
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            C1031a a = C1031a.C1032a.m2091a(intent);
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
                C0994a.m2245a(a, C1000c.f373b, C1000c.f363ai, th, (intent == null || intent.getData() == null) ? Constants.NULL_VERSION_ID : intent.getData().toString());
                this.f245a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f245a) {
            try {
                C1031a a = C1031a.C1032a.m2091a(getIntent());
                if (a != null) {
                    C0994a.m2243b(this, a, "", a.f579p);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }
}
