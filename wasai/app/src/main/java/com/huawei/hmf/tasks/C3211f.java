package com.huawei.hmf.tasks;

import com.huawei.hmf.tasks.p303a.C3202d;

/* renamed from: com.huawei.hmf.tasks.f */
/* loaded from: classes.dex */
public class C3211f<TResult> {

    /* renamed from: a */
    private final C3202d<TResult> f15293a = new C3202d<>();

    public C3211f() {
    }

    public C3211f(AbstractC3195a aVar) {
        aVar.m9446a(new Runnable() { // from class: com.huawei.hmf.tasks.f.1
            @Override // java.lang.Runnable
            public void run() {
                C3211f.this.f15293a.m9434f();
            }
        });
    }

    /* renamed from: a */
    public AbstractC3210e<TResult> m9420a() {
        return this.f15293a;
    }

    /* renamed from: a */
    public void m9418a(Exception exc) {
        this.f15293a.m9438a(exc);
    }

    /* renamed from: a */
    public void m9417a(TResult tresult) {
        this.f15293a.m9437a((C3202d<TResult>) tresult);
    }
}
