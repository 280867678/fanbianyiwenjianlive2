package com.alipay.sdk.app.p079a;

import android.content.Context;
import android.text.TextUtils;
import com.alipay.sdk.app.p079a.C2728a;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.alipay.sdk.app.a.b */
/* loaded from: classes2.dex */
public final class RunnableC2733b implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f5446a;

    /* renamed from: b */
    final /* synthetic */ Context f5447b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC2733b(String str, Context context) {
        this.f5446a = str;
        this.f5447b = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean b;
        boolean b2;
        if (!TextUtils.isEmpty(this.f5446a)) {
            b2 = C2728a.C2731b.m66820b(this.f5447b, this.f5446a);
            if (!b2) {
                return;
            }
        }
        for (int i = 0; i < 4; i++) {
            String a = C2728a.C2729a.m66830a(this.f5447b);
            if (!TextUtils.isEmpty(a)) {
                b = C2728a.C2731b.m66820b(this.f5447b, a);
                if (!b) {
                    return;
                }
            } else {
                return;
            }
        }
    }
}
