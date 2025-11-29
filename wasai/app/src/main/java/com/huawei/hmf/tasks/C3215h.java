package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p303a.C3203e;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;

/* renamed from: com.huawei.hmf.tasks.h */
/* loaded from: classes.dex */
public class C3215h {

    /* renamed from: a */
    private static C3203e f15299a = new C3203e();

    /* renamed from: a */
    public static <TResult> AbstractC3210e<TResult> m9413a(Callable<TResult> callable) {
        return f15299a.m9430a(C3213g.m9415b(), callable);
    }

    /* renamed from: a */
    public static <TResult> TResult m9414a(AbstractC3210e<TResult> eVar) throws ExecutionException, InterruptedException {
        C3203e.m9431a("await must not be called on the UI thread");
        if (eVar.mo9427a()) {
            return (TResult) C3203e.m9432a(eVar);
        }
        C3203e.C3205a aVar = new C3203e.C3205a();
        eVar.mo9425a((AbstractC3209d) aVar).mo9426a((AbstractC3208c) aVar);
        aVar.f15290a.await();
        return (TResult) C3203e.m9432a(eVar);
    }
}
