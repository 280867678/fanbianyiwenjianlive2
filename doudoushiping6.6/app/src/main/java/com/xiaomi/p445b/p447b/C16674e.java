package com.xiaomi.p445b.p447b;

import com.xiaomi.push.C17088m;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.b.b.e */
/* loaded from: classes3.dex */
public class C16674e extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C16671b f52432a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16674e(C16671b bVar) {
        this.f52432a = bVar;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "100888";
    }

    @Override // java.lang.Runnable
    public void run() {
        int g;
        ExecutorService executorService;
        g = this.f52432a.m21950g();
        if (g > 0) {
            executorService = this.f52432a.f52420c;
            executorService.execute(new RunnableC16675f(this));
        }
    }
}
