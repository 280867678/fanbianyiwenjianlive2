package com.huawei.hmf.tasks.p303a;

import android.os.Looper;
import com.huawei.hmf.tasks.AbstractC3208c;
import com.huawei.hmf.tasks.AbstractC3209d;
import com.huawei.hmf.tasks.AbstractC3210e;
import com.huawei.hmf.tasks.C3211f;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;

/* renamed from: com.huawei.hmf.tasks.a.e */
/* loaded from: classes.dex */
public final class C3203e {

    /* renamed from: com.huawei.hmf.tasks.a.e$a */
    /* loaded from: classes.dex */
    public static class C3205a<TResult> implements AbstractC3208c, AbstractC3209d<TResult> {

        /* renamed from: a */
        public final CountDownLatch f15290a = new CountDownLatch(1);

        @Override // com.huawei.hmf.tasks.AbstractC3208c
        public final void onFailure(Exception exc) {
            this.f15290a.countDown();
        }

        @Override // com.huawei.hmf.tasks.AbstractC3209d
        public final void onSuccess(TResult tresult) {
            this.f15290a.countDown();
        }
    }

    /* renamed from: a */
    public static <TResult> TResult m9432a(AbstractC3210e<TResult> eVar) throws ExecutionException {
        if (eVar.mo9424b()) {
            return eVar.mo9422d();
        }
        throw new ExecutionException(eVar.mo9421e());
    }

    /* renamed from: a */
    public static void m9431a(String str) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            throw new IllegalStateException(str);
        }
    }

    /* renamed from: a */
    public final <TResult> AbstractC3210e<TResult> m9430a(Executor executor, final Callable<TResult> callable) {
        final C3211f fVar = new C3211f();
        try {
            executor.execute(new Runnable() { // from class: com.huawei.hmf.tasks.a.e.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        fVar.m9417a((C3211f) callable.call());
                    } catch (Exception e) {
                        fVar.m9418a(e);
                    }
                }
            });
        } catch (Exception e) {
            fVar.m9418a(e);
        }
        return fVar.m9420a();
    }
}
