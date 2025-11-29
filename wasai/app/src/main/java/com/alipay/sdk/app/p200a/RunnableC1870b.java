package com.alipay.sdk.app.p200a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.p205f.p206a.C1907c;
import com.alipay.sdk.p210j.C1927h;
import java.io.IOException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.a.b */
/* loaded from: classes.dex */
public final class RunnableC1870b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Context f8190a;

    /* renamed from: b */
    final /* synthetic */ String f8191b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC1870b(Context context, String str) {
        this.f8190a = context;
        this.f8191b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1907c cVar = new C1907c();
        try {
            String b = C1927h.m16369b(this.f8190a, "alipay_cashier_statistic_record", null);
            if (!TextUtils.isEmpty(b) && cVar.mo16426a(this.f8190a, b) != null) {
                C1927h.m16371a(this.f8190a, "alipay_cashier_statistic_record");
            }
        } catch (Throwable unused) {
        }
        try {
            if (!TextUtils.isEmpty(this.f8191b)) {
                cVar.mo16426a(this.f8190a, this.f8191b);
            }
        } catch (IOException unused2) {
            C1927h.m16370a(this.f8190a, "alipay_cashier_statistic_record", this.f8191b);
        } catch (Throwable unused3) {
        }
    }
}
