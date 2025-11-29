package com.huawei.hmf.tasks.p303a;

import com.huawei.hmf.tasks.AbstractC3207b;
import com.huawei.hmf.tasks.AbstractC3208c;
import com.huawei.hmf.tasks.AbstractC3210e;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.b */
/* loaded from: classes.dex */
public final class C3198b<TResult> implements AbstractC3207b<TResult> {

    /* renamed from: a */
    private AbstractC3208c f15271a;

    /* renamed from: b */
    private Executor f15272b;

    /* renamed from: c */
    private final Object f15273c = new Object();

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3198b(Executor executor, AbstractC3208c cVar) {
        this.f15271a = cVar;
        this.f15272b = executor;
    }

    @Override // com.huawei.hmf.tasks.AbstractC3207b
    /* renamed from: a */
    public final void mo9429a() {
        synchronized (this.f15273c) {
            this.f15271a = null;
        }
    }

    @Override // com.huawei.hmf.tasks.AbstractC3207b
    /* renamed from: a */
    public final void mo9428a(final AbstractC3210e<TResult> eVar) {
        if (!eVar.mo9424b() && !eVar.mo9423c()) {
            this.f15272b.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.b.1
                @Override // java.lang.Runnable
                public final void run() {
                    synchronized (C3198b.this.f15273c) {
                        if (C3198b.this.f15271a != null) {
                            C3198b.this.f15271a.onFailure(eVar.mo9421e());
                        }
                    }
                }
            });
        }
    }
}
