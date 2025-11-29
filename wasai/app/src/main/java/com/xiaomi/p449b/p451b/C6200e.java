package com.xiaomi.p449b.p451b;

import com.xiaomi.push.C6302ai;
import java.util.concurrent.ExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.b.b.e */
/* loaded from: classes2.dex */
public class C6200e extends C6302ai.AbstractRunnableC6303a {

    /* renamed from: a */
    final /* synthetic */ C6197b f23786a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C6200e(C6197b bVar) {
        this.f23786a = bVar;
    }

    @Override // com.xiaomi.push.C6302ai.AbstractRunnableC6303a
    /* renamed from: a */
    public String mo26299a() {
        return "100888";
    }

    @Override // java.lang.Runnable
    public void run() {
        int g;
        ExecutorService executorService;
        g = this.f23786a.m3104g();
        if (g > 0) {
            executorService = this.f23786a.f23774c;
            executorService.execute(new RunnableC6201f(this));
        }
    }
}
