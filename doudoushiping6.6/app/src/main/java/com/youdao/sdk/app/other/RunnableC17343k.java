package com.youdao.sdk.app.other;

import android.content.Context;
import com.youdao.sdk.p449a.AsyncTaskC17311d;
import com.youdao.sdk.p449a.C17313e;
import com.youdao.sdk.p449a.C17316h;
import com.youdao.sdk.p449a.p450a.C17307a;

/* renamed from: com.youdao.sdk.app.other.k */
/* loaded from: classes5.dex */
public final class RunnableC17343k implements Runnable {

    /* renamed from: a */
    final /* synthetic */ Iterable f55139a;

    /* renamed from: b */
    final /* synthetic */ Context f55140b;

    /* renamed from: c */
    final /* synthetic */ AsyncTaskC17311d.AbstractC17312a f55141c;

    public RunnableC17343k(Iterable iterable, Context context, AsyncTaskC17311d.AbstractC17312a aVar) {
        this.f55139a = iterable;
        this.f55140b = context;
        this.f55141c = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (String str : this.f55139a) {
            try {
                C17307a.m18821a(new AsyncTaskC17311d(this.f55141c), C17313e.m18803a(str, this.f55140b));
            } catch (Exception unused) {
                C17316h.m18787c("Failed to hit tracking endpoint: " + str);
            }
        }
    }
}
