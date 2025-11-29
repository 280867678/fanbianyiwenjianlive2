package org.jdeferred.impl;

import org.jdeferred.DoneCallback;
import org.jdeferred.DoneFilter;
import org.jdeferred.FailCallback;
import org.jdeferred.FailFilter;
import org.jdeferred.ProgressCallback;
import org.jdeferred.ProgressFilter;
import org.jdeferred.Promise;

/* loaded from: classes3.dex */
public class FilteredPromise<D, F, P, D_OUT, F_OUT, P_OUT> extends DeferredObject<D_OUT, F_OUT, P_OUT> implements Promise<D_OUT, F_OUT, P_OUT> {

    /* renamed from: i */
    public static final NoOpDoneFilter f44380i = new NoOpDoneFilter();

    /* renamed from: j */
    public static final NoOpFailFilter f44381j = new NoOpFailFilter();

    /* renamed from: k */
    public static final NoOpProgressFilter f44382k = new NoOpProgressFilter();

    /* renamed from: l */
    public final DoneFilter<D, D_OUT> f44383l;

    /* renamed from: m */
    public final FailFilter<F, F_OUT> f44384m;

    /* renamed from: n */
    public final ProgressFilter<P, P_OUT> f44385n;

    /* renamed from: org.jdeferred.impl.FilteredPromise$1 */
    /* loaded from: classes3.dex */
    public class C53571 implements ProgressCallback<P> {
        public final /* synthetic */ FilteredPromise this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.jdeferred.ProgressCallback
        /* renamed from: a */
        public void mo313a(P p) {
            FilteredPromise filteredPromise = this.this$0;
            filteredPromise.m330f(filteredPromise.f44385n.mo320a(p));
        }
    }

    /* renamed from: org.jdeferred.impl.FilteredPromise$2 */
    /* loaded from: classes3.dex */
    public class C53582 implements FailCallback<F> {
        public final /* synthetic */ FilteredPromise this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.jdeferred.FailCallback
        /* renamed from: a */
        public void mo312a(F f) {
            FilteredPromise filteredPromise = this.this$0;
            filteredPromise.mo331b((FilteredPromise) filteredPromise.f44384m.mo321a(f));
        }
    }

    /* renamed from: org.jdeferred.impl.FilteredPromise$3 */
    /* loaded from: classes3.dex */
    public class C53593 implements DoneCallback<D> {
        public final /* synthetic */ FilteredPromise this$0;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.jdeferred.DoneCallback
        /* renamed from: a */
        public void mo314a(D d) {
            FilteredPromise filteredPromise = this.this$0;
            filteredPromise.mo332a((FilteredPromise) filteredPromise.f44383l.mo322a(d));
        }
    }

    /* loaded from: classes3.dex */
    public static final class NoOpDoneFilter<D> implements DoneFilter<D, D> {
        @Override // org.jdeferred.DoneFilter
        /* renamed from: a */
        public D mo322a(D d) {
            return d;
        }
    }

    /* loaded from: classes3.dex */
    public static final class NoOpFailFilter<F> implements FailFilter<F, F> {
        @Override // org.jdeferred.FailFilter
        /* renamed from: a */
        public F mo321a(F f) {
            return f;
        }
    }

    /* loaded from: classes3.dex */
    public static final class NoOpProgressFilter<P> implements ProgressFilter<P, P> {
        @Override // org.jdeferred.ProgressFilter
        /* renamed from: a */
        public P mo320a(P p) {
            return p;
        }
    }
}
