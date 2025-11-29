package com.huawei.hmf.tasks.p303a;

import com.huawei.hmf.tasks.AbstractC3207b;
import com.huawei.hmf.tasks.AbstractC3209d;
import com.huawei.hmf.tasks.AbstractC3210e;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.c */
/* loaded from: classes.dex */
public final class C3200c<TResult> implements AbstractC3207b<TResult> {

    /* renamed from: a */
    private AbstractC3209d<TResult> f15276a;

    /* renamed from: b */
    private Executor f15277b;

    /* renamed from: c */
    private final Object f15278c = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3200c(Executor executor, AbstractC3209d<TResult> dVar) {
        this.f15276a = dVar;
        this.f15277b = executor;
    }

    @Override // com.huawei.hmf.tasks.AbstractC3207b
    /* renamed from: a */
    public final void mo9429a() {
        synchronized (this.f15278c) {
            this.f15276a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.AbstractC3207b
    /* renamed from: a */
    public final void mo9428a(final AbstractC3210e<TResult> eVar) {
        if (eVar.mo9424b() && !eVar.mo9423c()) {
            this.f15277b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.c.1
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (C3200c.this.f15278c) {
                        if (C3200c.this.f15276a != null) {
                            C3200c.this.f15276a.onSuccess(eVar.mo9422d());
                        }
                    }
                }
            });
        }
    }
}
