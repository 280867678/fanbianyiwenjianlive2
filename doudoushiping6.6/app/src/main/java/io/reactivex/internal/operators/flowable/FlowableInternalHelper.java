package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC17743ah;
import io.reactivex.AbstractC17816i;
import io.reactivex.AbstractC18536j;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.functions.Functions;
import io.reactivex.p467b.AbstractC17764a;
import io.reactivex.p468c.AbstractC17767a;
import io.reactivex.p468c.AbstractC17768b;
import io.reactivex.p468c.AbstractC17769c;
import io.reactivex.p468c.AbstractC17773g;
import io.reactivex.p468c.AbstractC17774h;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes3.dex */
public final class FlowableInternalHelper {
    private FlowableInternalHelper() {
        throw new IllegalStateException("No instances!");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$j */
    /* loaded from: classes.dex */
    public static final class C17955j<T, S> implements AbstractC17769c<S, AbstractC17816i<T>, S> {

        /* renamed from: a */
        final AbstractC17773g<AbstractC17816i<T>> f56850a;

        C17955j(AbstractC17773g<AbstractC17816i<T>> gVar) {
            this.f56850a = gVar;
        }

        /* renamed from: a */
        public S apply(S s, AbstractC17816i<T> iVar) throws Exception {
            this.f56850a.accept(iVar);
            return s;
        }
    }

    /* renamed from: a */
    public static <T, S> AbstractC17769c<S, AbstractC17816i<T>, S> m16889a(AbstractC17773g<AbstractC17816i<T>> gVar) {
        return new C17955j(gVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$i */
    /* loaded from: classes.dex */
    public static final class C17954i<T, S> implements AbstractC17769c<S, AbstractC17816i<T>, S> {

        /* renamed from: a */
        final AbstractC17768b<S, AbstractC17816i<T>> f56849a;

        C17954i(AbstractC17768b<S, AbstractC17816i<T>> bVar) {
            this.f56849a = bVar;
        }

        /* renamed from: a */
        public S apply(S s, AbstractC17816i<T> iVar) throws Exception {
            this.f56849a.accept(s, iVar);
            return s;
        }
    }

    /* renamed from: a */
    public static <T, S> AbstractC17769c<S, AbstractC17816i<T>, S> m16890a(AbstractC17768b<S, AbstractC17816i<T>> bVar) {
        return new C17954i(bVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$f */
    /* loaded from: classes.dex */
    public static final class C17951f<T, U> implements AbstractC17774h<T, AbstractC20359b<T>> {

        /* renamed from: a */
        final AbstractC17774h<? super T, ? extends AbstractC20359b<U>> f56845a;

        C17951f(AbstractC17774h<? super T, ? extends AbstractC20359b<U>> hVar) {
            this.f56845a = hVar;
        }

        /* renamed from: a */
        public AbstractC20359b<T> apply(T t) throws Exception {
            return new C18040bf((AbstractC20359b) C17871a.m16931a(this.f56845a.apply(t), "The itemDelay returned a null Publisher"), 1L).m16034u(Functions.m16967b(t)).m16121g((AbstractC18536j<R>) t);
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC17774h<T, AbstractC20359b<T>> m16888a(AbstractC17774h<? super T, ? extends AbstractC20359b<U>> hVar) {
        return new C17951f(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$m */
    /* loaded from: classes.dex */
    public static final class C17958m<T> implements AbstractC17773g<T> {

        /* renamed from: a */
        final AbstractC20360c<T> f56853a;

        C17958m(AbstractC20360c<T> cVar) {
            this.f56853a = cVar;
        }

        @Override // io.reactivex.p468c.AbstractC17773g
        public void accept(T t) throws Exception {
            this.f56853a.onNext(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$l */
    /* loaded from: classes.dex */
    public static final class C17957l<T> implements AbstractC17773g<Throwable> {

        /* renamed from: a */
        final AbstractC20360c<T> f56852a;

        C17957l(AbstractC20360c<T> cVar) {
            this.f56852a = cVar;
        }

        /* renamed from: a */
        public void accept(Throwable th) throws Exception {
            this.f56852a.onError(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$k */
    /* loaded from: classes.dex */
    public static final class C17956k<T> implements AbstractC17767a {

        /* renamed from: a */
        final AbstractC20360c<T> f56851a;

        C17956k(AbstractC20360c<T> cVar) {
            this.f56851a = cVar;
        }

        @Override // io.reactivex.p468c.AbstractC17767a
        public void run() throws Exception {
            this.f56851a.onComplete();
        }
    }

    /* renamed from: a */
    public static <T> AbstractC17773g<T> m16881a(AbstractC20360c<T> cVar) {
        return new C17958m(cVar);
    }

    /* renamed from: b */
    public static <T> AbstractC17773g<Throwable> m16879b(AbstractC20360c<T> cVar) {
        return new C17957l(cVar);
    }

    /* renamed from: c */
    public static <T> AbstractC17767a m16877c(AbstractC20360c<T> cVar) {
        return new C17956k(cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$d */
    /* loaded from: classes.dex */
    public static final class C17949d<U, R, T> implements AbstractC17774h<U, R> {

        /* renamed from: a */
        private final AbstractC17769c<? super T, ? super U, ? extends R> f56841a;

        /* renamed from: b */
        private final T f56842b;

        C17949d(AbstractC17769c<? super T, ? super U, ? extends R> cVar, T t) {
            this.f56841a = cVar;
            this.f56842b = t;
        }

        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(U u) throws Exception {
            return this.f56841a.apply((T) this.f56842b, u);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$e */
    /* loaded from: classes.dex */
    public static final class C17950e<T, R, U> implements AbstractC17774h<T, AbstractC20359b<R>> {

        /* renamed from: a */
        private final AbstractC17769c<? super T, ? super U, ? extends R> f56843a;

        /* renamed from: b */
        private final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> f56844b;

        C17950e(AbstractC17769c<? super T, ? super U, ? extends R> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar) {
            this.f56843a = cVar;
            this.f56844b = hVar;
        }

        /* renamed from: a */
        public AbstractC20359b<R> apply(T t) throws Exception {
            return new C18014ar((AbstractC20359b) C17871a.m16931a(this.f56844b.apply(t), "The mapper returned a null Publisher"), new C17949d(this.f56843a, t));
        }
    }

    /* renamed from: a */
    public static <T, U, R> AbstractC17774h<T, AbstractC20359b<R>> m16886a(AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar, AbstractC17769c<? super T, ? super U, ? extends R> cVar) {
        return new C17950e(cVar, hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$c */
    /* loaded from: classes.dex */
    public static final class C17948c<T, U> implements AbstractC17774h<T, AbstractC20359b<U>> {

        /* renamed from: a */
        private final AbstractC17774h<? super T, ? extends Iterable<? extends U>> f56840a;

        C17948c(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
            this.f56840a = hVar;
        }

        /* renamed from: a */
        public AbstractC20359b<U> apply(T t) throws Exception {
            return new FlowableFromIterable((Iterable) C17871a.m16931a(this.f56840a.apply(t), "The mapper returned a null Iterable"));
        }
    }

    /* renamed from: b */
    public static <T, U> AbstractC17774h<T, AbstractC20359b<U>> m16880b(AbstractC17774h<? super T, ? extends Iterable<? extends U>> hVar) {
        return new C17948c(hVar);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17764a<T>> m16885a(AbstractC18536j<T> jVar) {
        return new CallableC17952g(jVar);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17764a<T>> m16884a(AbstractC18536j<T> jVar, int i) {
        return new CallableC17946a(jVar, i);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17764a<T>> m16883a(AbstractC18536j<T> jVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new CallableC17947b(jVar, i, j, timeUnit, ahVar);
    }

    /* renamed from: a */
    public static <T> Callable<AbstractC17764a<T>> m16882a(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
        return new CallableC17959n(jVar, j, timeUnit, ahVar);
    }

    /* renamed from: a */
    public static <T, R> AbstractC17774h<AbstractC18536j<T>, AbstractC20359b<R>> m16887a(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, AbstractC17743ah ahVar) {
        return new C17953h(hVar, ahVar);
    }

    /* loaded from: classes3.dex */
    public enum RequestMax implements AbstractC17773g<AbstractC20361d> {
        INSTANCE;

        public void accept(AbstractC20361d dVar) throws Exception {
            dVar.request(Long.MAX_VALUE);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$o */
    /* loaded from: classes.dex */
    public static final class C17960o<T, R> implements AbstractC17774h<List<AbstractC20359b<? extends T>>, AbstractC20359b<? extends R>> {

        /* renamed from: a */
        private final AbstractC17774h<? super Object[], ? extends R> f56858a;

        C17960o(AbstractC17774h<? super Object[], ? extends R> hVar) {
            this.f56858a = hVar;
        }

        /* renamed from: a */
        public AbstractC20359b<? extends R> apply(List<AbstractC20359b<? extends T>> list) {
            return AbstractC18536j.m16375a((Iterable) list, (AbstractC17774h) this.f56858a, false, AbstractC18536j.m16486a());
        }
    }

    /* renamed from: c */
    public static <T, R> AbstractC17774h<List<AbstractC20359b<? extends T>>, AbstractC20359b<? extends R>> m16878c(AbstractC17774h<? super Object[], ? extends R> hVar) {
        return new C17960o(hVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$g */
    /* loaded from: classes.dex */
    public static final class CallableC17952g<T> implements Callable<AbstractC17764a<T>> {

        /* renamed from: a */
        private final AbstractC18536j<T> f56846a;

        CallableC17952g(AbstractC18536j<T> jVar) {
            this.f56846a = jVar;
        }

        /* renamed from: a */
        public AbstractC17764a<T> call() {
            return this.f56846a.m16508F();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$a */
    /* loaded from: classes.dex */
    public static final class CallableC17946a<T> implements Callable<AbstractC17764a<T>> {

        /* renamed from: a */
        private final AbstractC18536j<T> f56833a;

        /* renamed from: b */
        private final int f56834b;

        CallableC17946a(AbstractC18536j<T> jVar, int i) {
            this.f56833a = jVar;
            this.f56834b = i;
        }

        /* renamed from: a */
        public AbstractC17764a<T> call() {
            return this.f56833a.m16117h(this.f56834b);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$b */
    /* loaded from: classes.dex */
    public static final class CallableC17947b<T> implements Callable<AbstractC17764a<T>> {

        /* renamed from: a */
        private final AbstractC18536j<T> f56835a;

        /* renamed from: b */
        private final int f56836b;

        /* renamed from: c */
        private final long f56837c;

        /* renamed from: d */
        private final TimeUnit f56838d;

        /* renamed from: e */
        private final AbstractC17743ah f56839e;

        CallableC17947b(AbstractC18536j<T> jVar, int i, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f56835a = jVar;
            this.f56836b = i;
            this.f56837c = j;
            this.f56838d = timeUnit;
            this.f56839e = ahVar;
        }

        /* renamed from: a */
        public AbstractC17764a<T> call() {
            return this.f56835a.m16480a(this.f56836b, this.f56837c, this.f56838d, this.f56839e);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$n */
    /* loaded from: classes.dex */
    public static final class CallableC17959n<T> implements Callable<AbstractC17764a<T>> {

        /* renamed from: a */
        private final AbstractC18536j<T> f56854a;

        /* renamed from: b */
        private final long f56855b;

        /* renamed from: c */
        private final TimeUnit f56856c;

        /* renamed from: d */
        private final AbstractC17743ah f56857d;

        CallableC17959n(AbstractC18536j<T> jVar, long j, TimeUnit timeUnit, AbstractC17743ah ahVar) {
            this.f56854a = jVar;
            this.f56855b = j;
            this.f56856c = timeUnit;
            this.f56857d = ahVar;
        }

        /* renamed from: a */
        public AbstractC17764a<T> call() {
            return this.f56854a.m16128g(this.f56855b, this.f56856c, this.f56857d);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.FlowableInternalHelper$h */
    /* loaded from: classes.dex */
    public static final class C17953h<T, R> implements AbstractC17774h<AbstractC18536j<T>, AbstractC20359b<R>> {

        /* renamed from: a */
        private final AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> f56847a;

        /* renamed from: b */
        private final AbstractC17743ah f56848b;

        C17953h(AbstractC17774h<? super AbstractC18536j<T>, ? extends AbstractC20359b<R>> hVar, AbstractC17743ah ahVar) {
            this.f56847a = hVar;
            this.f56848b = ahVar;
        }

        /* renamed from: a */
        public AbstractC20359b<R> apply(AbstractC18536j<T> jVar) throws Exception {
            return AbstractC18536j.m16177d((AbstractC20359b) C17871a.m16931a(this.f56847a.apply(jVar), "The selector returned a null Publisher")).m16443a(this.f56848b);
        }
    }
}
