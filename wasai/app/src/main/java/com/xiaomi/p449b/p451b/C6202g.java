package com.xiaomi.p449b.p451b;

import com.xiaomi.push.C6302ai;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.b.b.g */
/* loaded from: classes2.dex */
public class C6202g extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6197b f23788a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6202g(C6197b bVar) {
        this.f23788a = bVar;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "100889";
    }

    @Override // java.lang.Runnable
    public void run() {
        int h;
        ExecutorService executorService;
        h = this.f23788a.m3103h();
        if (h > 0) {
            executorService = this.f23788a.f23774c;
            executorService.execute(new RunnableC6203h(this));
        }
    }
}
