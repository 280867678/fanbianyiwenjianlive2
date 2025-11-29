package com.xiaomi.p445b.p447b;

import com.xiaomi.push.C17088m;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.b.b.g */
/* loaded from: classes3.dex */
public class C16676g extends C17088m.AbstractRunnableC17089a {

    /* renamed from: a */
    final /* synthetic */ C16671b f52434a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C16676g(C16671b bVar) {
        this.f52434a = bVar;
    }

    @Override // com.xiaomi.push.C17088m.AbstractRunnableC17089a
    /* renamed from: a */
    public String mo19187a() {
        return "100889";
    }

    @Override // java.lang.Runnable
    public void run() {
        int h;
        ExecutorService executorService;
        h = this.f52434a.m21949h();
        if (h > 0) {
            executorService = this.f52434a.f52420c;
            executorService.execute(new RunnableC16677h(this));
        }
    }
}
