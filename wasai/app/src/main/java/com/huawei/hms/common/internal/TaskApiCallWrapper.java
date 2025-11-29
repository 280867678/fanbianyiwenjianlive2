package com.huawei.hms.common.internal;

import com.huawei.hmf.tasks.C3211f;

/* renamed from: com.huawei.hms.common.internal.n */
/* loaded from: classes.dex */
public class TaskApiCallWrapper<TResult> extends BaseContentWrapper {

    /* renamed from: a */
    private final TaskApiCall<? extends AnyClient, TResult> f15560a;

    /* renamed from: b */
    private final C3211f<TResult> f15561b;

    public TaskApiCallWrapper(TaskApiCall<? extends AnyClient, TResult> mVar, C3211f<TResult> fVar) {
        super(1);
        this.f15560a = mVar;
        this.f15561b = fVar;
    }

    /* renamed from: a */
    public TaskApiCall<? extends AnyClient, TResult> m9045a() {
        return this.f15560a;
    }

    /* renamed from: b */
    public C3211f<TResult> m9044b() {
        return this.f15561b;
    }
}
