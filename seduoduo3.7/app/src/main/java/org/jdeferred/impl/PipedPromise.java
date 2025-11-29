package org.jdeferred.impl;

import org.jdeferred.DoneCallback;
import org.jdeferred.DonePipe;
import org.jdeferred.FailCallback;
import org.jdeferred.FailPipe;
import org.jdeferred.ProgressCallback;
import org.jdeferred.ProgressPipe;
import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class PipedPromise<D, F, P, D_OUT, F_OUT, P_OUT> extends DeferredObject<D_OUT, F_OUT, P_OUT> implements Promise<D_OUT, F_OUT, P_OUT> {

    /* renamed from: org.jdeferred.impl.PipedPromise$1 */
    /* loaded from: classes3.dex */
    public class C53601 implements ProgressCallback<P> {

        /* renamed from: a */
        public final /* synthetic */ ProgressPipe f44387a;
        public final /* synthetic */ PipedPromise this$0;

        @Override // org.jdeferred.ProgressCallback
        /* renamed from: a */
        public void mo313a(P p) {
            ProgressPipe progressPipe = this.f44387a;
            if (progressPipe != null) {
                this.this$0.m319a((Promise) progressPipe.m353a(p));
            } else {
                this.this$0.m330f(p);
            }
        }
    }

    /* renamed from: org.jdeferred.impl.PipedPromise$2 */
    /* loaded from: classes3.dex */
    public class C53612 implements FailCallback<F> {

        /* renamed from: a */
        public final /* synthetic */ FailPipe f44388a;
        public final /* synthetic */ PipedPromise this$0;

        @Override // org.jdeferred.FailCallback
        /* renamed from: a */
        public void mo312a(F f) {
            FailPipe failPipe = this.f44388a;
            if (failPipe != null) {
                this.this$0.m319a((Promise) failPipe.m354a(f));
            } else {
                this.this$0.mo331b((PipedPromise) f);
            }
        }
    }

    /* renamed from: org.jdeferred.impl.PipedPromise$3 */
    /* loaded from: classes3.dex */
    public class C53623 implements DoneCallback<D> {

        /* renamed from: a */
        public final /* synthetic */ DonePipe f44389a;
        public final /* synthetic */ PipedPromise this$0;

        @Override // org.jdeferred.DoneCallback
        /* renamed from: a */
        public void mo314a(D d) {
            DonePipe donePipe = this.f44389a;
            if (donePipe != null) {
                this.this$0.m319a((Promise) donePipe.m355a(d));
            } else {
                this.this$0.mo332a((PipedPromise) d);
            }
        }
    }

    /* renamed from: a */
    public Promise<D_OUT, F_OUT, P_OUT> m319a(Promise<D_OUT, F_OUT, P_OUT> promise) {
        promise.mo326b(new DoneCallback<D_OUT>() { // from class: org.jdeferred.impl.PipedPromise.6
            @Override // org.jdeferred.DoneCallback
            /* renamed from: a */
            public void mo314a(D_OUT d_out) {
                PipedPromise.this.mo332a((PipedPromise) d_out);
            }
        }).mo328a(new FailCallback<F_OUT>() { // from class: org.jdeferred.impl.PipedPromise.5
            @Override // org.jdeferred.FailCallback
            /* renamed from: a */
            public void mo312a(F_OUT f_out) {
                PipedPromise.this.mo331b((PipedPromise) f_out);
            }
        }).mo327a(new ProgressCallback<P_OUT>() { // from class: org.jdeferred.impl.PipedPromise.4
            @Override // org.jdeferred.ProgressCallback
            /* renamed from: a */
            public void mo313a(P_OUT p_out) {
                PipedPromise.this.m330f(p_out);
            }
        });
        return promise;
    }
}
