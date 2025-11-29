package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17740ae;
import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17816i;
import io.reactivex.AbstractC18590z;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p469d.AbstractC17786a;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;

/* loaded from: classes3.dex */
public final class ObservableInternalHelper {
    private ObservableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$m */
    /* loaded from: classes.dex */
    public static final class C18208m<T, S> implements AbstractC17769c<S, AbstractC17816i<T>, S> {

        /* renamed from: a */
        final AbstractC17773g<AbstractC17816i<T>> f57846a;

        C18208m(AbstractC17773g<AbstractC17816i<T>> gVar) {
            this.f57846a = gVar;
        }

        /* renamed from: a */
        public S apply(S s, AbstractC17816i<T> iVar) throws Exception {
            this.f57846a.accept(iVar);
            return s;
        }
    }

    /* renamed from: a */
    public static <T, S> AbstractC17769c<S, AbstractC17816i<T>, S> m16766a(AbstractC17773g<AbstractC17816i<T>> gVar) {
        return new C18208m(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$l */
    /* loaded from: classes.dex */
    public static final class C18207l<T, S> implements AbstractC17769c<S, AbstractC17816i<T>, S> {

        /* renamed from: a */
        final AbstractC17768b<S, AbstractC17816i<T>> f57845a;

        C18207l(AbstractC17768b<S, AbstractC17816i<T>> bVar) {
            this.f57845a = bVar;
        }

        /* renamed from: a */
        public S apply(S s, AbstractC17816i<T> iVar) throws Exception {
            this.f57845a.accept(s, iVar);
            return s;
        }
    }

    /* renamed from: a */
    public static <T, S> AbstractC17769c<S, AbstractC17816i<T>, S> m16767a(AbstractC17768b<S, AbstractC17816i<T>> bVar) {
        return new C18207l(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$f */
    /* loaded from: classes.dex */
    public static final class C18201f<T, U> implements AbstractC17774h<T, AbstractC17740ae<T>> {

        /* renamed from: a */
        final AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> f57838a;

        C18201f(AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> hVar) {
            this.f57838a = hVar;
        }

        /* renamed from: a */
        public AbstractC17740ae<T> apply(T t) throws Exception {
            return new C18313bp((AbstractC17740ae) C17871a.m16931a(this.f57838a.apply(t), "The itemDelay returned a null ObservableSource"), 1L).m15073u(Functions.m16967b(t)).m15152g((AbstractC18590z<R>) t);
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC17774h<T, AbstractC17740ae<T>> m16765a(AbstractC17774h<? super T, ? extends AbstractC17740ae<U>> hVar) {
        return new C18201f(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$i */
    /* loaded from: classes.dex */
    public static final class C18204i<T> implements AbstractC17773g<T> {

        /* renamed from: a */
        final AbstractC17742ag<T> f57841a;

        C18204i(AbstractC17742ag<T> agVar) {
            this.f57841a = agVar;
        }

        @Override // io.reactivex.p468c.AbstractC17773g
        public void accept(T t) throws Exception {
            this.f57841a.onNext(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$h */
    /* loaded from: classes.dex */
    public static final class C18203h<T> implements AbstractC17773g<Throwable> {

        /* renamed from: a */
        final AbstractC17742ag<T> f57840a;

        C18203h(AbstractC17742ag<T> agVar) {
            this.f57840a = agVar;
        }

        /* renamed from: a */
        public void accept(Throwable th) throws Exception {
            this.f57840a.onError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$g */
    /* loaded from: classes.dex */
    public static final class C18202g<T> implements AbstractC17767a {

        /* renamed from: a */
        final AbstractC17742ag<T> f57839a;

        C18202g(AbstractC17742ag<T> agVar) {
            this.f57839a = agVar;
        }

        @Override // io.reactivex.p468c.AbstractC17767a
        public void run() throws Exception {
            this.f57839a.onComplete();
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17773g<T> m16768a(AbstractC17742ag<T> agVar) {
        return new C18204i(agVar);
    }

    /* renamed from: b */
    public static <T> AbstractC17773g<Throwable> m16758b(AbstractC17742ag<T> agVar) {
        return new C18203h(agVar);
    }

    /* renamed from: c */
    public static <T> AbstractC17767a m16756c(AbstractC17742ag<T> agVar) {
        return new C18202g(agVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$d */
    /* loaded from: classes.dex */
    public static final class C18199d<U, R, T> implements AbstractC17774h<U, R> {

        /* renamed from: a */
        private final AbstractC17769c<? super T, ? super U, ? extends R> f57834a;

        /* renamed from: b */
        private final T f57835b;

        C18199d(AbstractC17769c<? super T, ? super U, ? extends R> cVar, T t) {
            this.f57834a = cVar;
            this.f57835b = t;
        }

        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(U u) throws Exception {
            return this.f57834a.apply((T) this.f57835b, u);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$e */
    /* loaded from: classes.dex */
    public static final class C18200e<T, R, U> implements AbstractC17774h<T, AbstractC17740ae<R>> {

        /* renamed from: a */
        private final AbstractC17769c<? super T, ? super U, ? extends R> f57836a;

        /* renamed from: b */
        private final AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> f57837b;

        C18200e(AbstractC17769c<? super T, ? super U, ? extends R> cVar, AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar) {
            this.f57836a = cVar;
            this.f57837b = hVar;
        }

        /* renamed from: a */
        public AbstractC17740ae<R> apply(T t) throws Exception {
            return new C18277ax((AbstractC17740ae) C17871a.m16931a(this.f57837b.apply(t), "The mapper returned a null ObservableSource"), new C18199d(this.f57836a, t));
        }
    }

    /* renamed from: a */
    public static <T, U, R> AbstractC17774h<T, AbstractC17740ae<R>> m16763a(AbstractC17774h<? super T, ? extends AbstractC17740ae<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        return new C18200e(cVar, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$c */
    /* loaded from: classes.dex */
    public static final class C18198c<T, U> implements AbstractC17774h<T, AbstractC17740ae<U>> {

        /* renamed from: a */
        private final AbstractC17774h<? super T, ? extends Iterable<? extends U>> f57833a;

        C18198c(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
            this.f57833a = hVar;
        }

        /* renamed from: a */
        public AbstractC17740ae<U> apply(T t) throws Exception {
            return new C18258am((Iterable) C17871a.m16931a(this.f57833a.apply(t), "The mapper returned a null Iterable"));
        }
    }

    /* renamed from: b */
    public static <T, U> AbstractC17774h<T, AbstractC17740ae<U>> m16757b(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        return new C18198c(hVar);
    }

    /* loaded from: classes.dex */
    enum MapToInt implements AbstractC17774h<Object, Object> {
        INSTANCE;

        @Override // io.reactivex.p468c.AbstractC17774h
        public Object apply(Object obj) throws Exception {
            return 0;
        }
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17786a<T>> m16762a(AbstractC18590z<T> zVar) {
        return new CallableC18205j(zVar);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17786a<T>> m16761a(AbstractC18590z<T> zVar, int i) {
        return new CallableC18196a(zVar, i);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17786a<T>> m16760a(AbstractC18590z<T> zVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new CallableC18197b(zVar, i, j, timeUnit, ahVar);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17786a<T>> m16759a(AbstractC18590z<T> zVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new CallableC18209n(zVar, j, timeUnit, ahVar);
    }

    /* renamed from: a */
    public static <T, R> AbstractC17774h<AbstractC18590z<T>, AbstractC17740ae<R>> m16764a(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, AbstractC17743ah ahVar) {
        return new C18206k(hVar, ahVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$o */
    /* loaded from: classes.dex */
    public static final class C18210o<T, R> implements AbstractC17774h<List<AbstractC17740ae<? extends T>>, AbstractC17740ae<? extends R>> {

        /* renamed from: a */
        private final AbstractC17774h<? super Object[], ? extends R> f57851a;

        C18210o(AbstractC17774h<? super Object[], ? extends R> hVar) {
            this.f57851a = hVar;
        }

        /* renamed from: a */
        public AbstractC17740ae<? extends R> apply(List<AbstractC17740ae<? extends T>> list) {
            return AbstractC18590z.m15370a((Iterable) list, (AbstractC17774h) this.f57851a, false, AbstractC18590z.m15232d());
        }
    }

    /* renamed from: c */
    public static <T, R> AbstractC17774h<List<AbstractC17740ae<? extends T>>, AbstractC17740ae<? extends R>> m16755c(AbstractC17774h<? super Object[], ? extends R> hVar) {
        return new C18210o(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$j */
    /* loaded from: classes.dex */
    public static final class CallableC18205j<T> implements Callable<AbstractC17786a<T>> {

        /* renamed from: a */
        private final AbstractC18590z<T> f57842a;

        CallableC18205j(AbstractC18590z<T> zVar) {
            this.f57842a = zVar;
        }

        /* renamed from: a */
        public AbstractC17786a<T> call() {
            return this.f57842a.m15521E();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$a */
    /* loaded from: classes.dex */
    public static final class CallableC18196a<T> implements Callable<AbstractC17786a<T>> {

        /* renamed from: a */
        private final AbstractC18590z<T> f57826a;

        /* renamed from: b */
        private final int f57827b;

        CallableC18196a(AbstractC18590z<T> zVar, int i) {
            this.f57826a = zVar;
            this.f57827b = i;
        }

        /* renamed from: a */
        public AbstractC17786a<T> call() {
            return this.f57826a.m15231d(this.f57827b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$b */
    /* loaded from: classes.dex */
    public static final class CallableC18197b<T> implements Callable<AbstractC17786a<T>> {

        /* renamed from: a */
        private final AbstractC18590z<T> f57828a;

        /* renamed from: b */
        private final int f57829b;

        /* renamed from: c */
        private final long f57830c;

        /* renamed from: d */
        private final TimeUnit f57831d;

        /* renamed from: e */
        private final AbstractC17743ah f57832e;

        CallableC18197b(AbstractC18590z<T> zVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f57828a = zVar;
            this.f57829b = i;
            this.f57830c = j;
            this.f57831d = timeUnit;
            this.f57832e = ahVar;
        }

        /* renamed from: a */
        public AbstractC17786a<T> call() {
            return this.f57828a.m15494a(this.f57829b, this.f57830c, this.f57831d, this.f57832e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$n */
    /* loaded from: classes.dex */
    public static final class CallableC18209n<T> implements Callable<AbstractC17786a<T>> {

        /* renamed from: a */
        private final AbstractC18590z<T> f57847a;

        /* renamed from: b */
        private final long f57848b;

        /* renamed from: c */
        private final TimeUnit f57849c;

        /* renamed from: d */
        private final AbstractC17743ah f57850d;

        CallableC18209n(AbstractC18590z<T> zVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f57847a = zVar;
            this.f57848b = j;
            this.f57849c = timeUnit;
            this.f57850d = ahVar;
        }

        /* renamed from: a */
        public AbstractC17786a<T> call() {
            return this.f57847a.m15161g(this.f57848b, this.f57849c, this.f57850d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.observable.ObservableInternalHelper$k */
    /* loaded from: classes.dex */
    public static final class C18206k<T, R> implements AbstractC17774h<AbstractC18590z<T>, AbstractC17740ae<R>> {

        /* renamed from: a */
        private final AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> f57843a;

        /* renamed from: b */
        private final AbstractC17743ah f57844b;

        C18206k(AbstractC17774h<? super AbstractC18590z<T>, ? extends AbstractC17740ae<R>> hVar, AbstractC17743ah ahVar) {
            this.f57843a = hVar;
            this.f57844b = ahVar;
        }

        /* renamed from: a */
        public AbstractC17740ae<R> apply(AbstractC18590z<T> zVar) throws Exception {
            return AbstractC18590z.m15136i((AbstractC17740ae) C17871a.m16931a(this.f57843a.apply(zVar), "The selector returned a null ObservableSource")).m15425a(this.f57844b);
        }
    }
}
