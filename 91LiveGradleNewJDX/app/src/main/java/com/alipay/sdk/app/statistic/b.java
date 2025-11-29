package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class b implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f356a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Context f357b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b(String str, Context context) {
        this.f356a = str;
        this.f357b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean b2;
        boolean b3;
        if (!TextUtils.isEmpty(this.f356a)) {
            b3 = a.b.b(this.f357b, this.f356a);
            if (!b3) {
                return;
            }
        }
        for (int i = 0; i < 4; i++) {
            String a2 = a.C0007a.a(this.f357b);
            if (!TextUtils.isEmpty(a2)) {
                b2 = a.b.b(this.f357b, a2);
                if (!b2) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
