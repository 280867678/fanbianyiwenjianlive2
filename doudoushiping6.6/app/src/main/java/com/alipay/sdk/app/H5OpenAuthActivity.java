package com.alipay.sdk.app;

import android.content.Intent;
import android.net.Uri;
import com.alipay.sdk.app.p079a.C2728a;
import com.alipay.sdk.app.p079a.C2734c;
import com.alipay.sdk.p086g.C2773a;
import com.amazonaws.services.p092s3.internal.Constants;

/* loaded from: classes2.dex */
public class H5OpenAuthActivity extends H5PayActivity {

    /* renamed from: a */
    private boolean f5391a = false;

    @Override // com.alipay.sdk.app.H5PayActivity
    /* renamed from: a */
    public void mo66875a() {
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public void startActivity(Intent intent) {
        try {
            C2773a a = C2773a.C2774a.m66666a(intent);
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
                C2728a.m66834a(a, C2734c.f5493b, C2734c.f5483ai, th, (intent == null || intent.getData() == null) ? Constants.f8361n : intent.getData().toString());
                this.f5391a = true;
                throw th;
            }
        } catch (Throwable unused) {
            finish();
        }
    }

    @Override // com.alipay.sdk.app.H5PayActivity, android.app.Activity
    protected void onDestroy() {
        if (this.f5391a) {
            try {
                C2773a a = C2773a.C2774a.m66666a(getIntent());
                if (a != null) {
                    C2728a.m66832b(this, a, "", a.f5678p);
                }
            } catch (Throwable unused) {
            }
        }
        super.onDestroy();
    }
}
