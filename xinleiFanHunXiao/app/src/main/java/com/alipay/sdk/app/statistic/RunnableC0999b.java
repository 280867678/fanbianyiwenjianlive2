package com.alipay.sdk.app.statistic;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.statistic.C0994a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.statistic.b */
/* loaded from: classes.dex */
public final class RunnableC0999b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f326a;

    /* renamed from: b */
    final /* synthetic */ Context f327b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC0999b(String str, Context context) {
        this.f326a = str;
        this.f327b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean b;
        boolean b2;
        if (!TextUtils.isEmpty(this.f326a)) {
            b2 = C0994a.C0997b.m2358b(this.f327b, this.f326a);
            if (!b2) {
                return;
            }
        }
        for (int i = 0; i < 4; i++) {
            String a = C0994a.C0995a.m2368a(this.f327b);
            if (!TextUtils.isEmpty(a)) {
                b = C0994a.C0997b.m2358b(this.f327b, a);
                if (!b) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
