package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.ScalarSubscription;
import io.reactivex.p468c.AbstractC17774h;
import io.reactivex.p470e.C17793a;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20359b;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.ax */
/* loaded from: classes3.dex */
public final class C18023ax {
    private C18023ax() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: a */
    public static <T, R> boolean m16842a(AbstractC20359b<T> bVar, AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
        if (!(bVar instanceof Callable)) {
            return false;
        }
        try {
            Object obj = (Object) ((Callable) bVar).call();
            if (obj == 0) {
                EmptySubscription.complete(cVar);
                return true;
            }
            try {
                AbstractC20359b bVar2 = (AbstractC20359b) C17871a.m16931a(hVar.apply(obj), "The mapper returned a null Publisher");
                if (bVar2 instanceof Callable) {
                    try {
                        Object call = ((Callable) bVar2).call();
                        if (call == null) {
                            EmptySubscription.complete(cVar);
                            return true;
                        }
                        cVar.onSubscribe(new ScalarSubscription(cVar, call));
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        EmptySubscription.error(th, cVar);
                        return true;
                    }
                } else {
                    bVar2.subscribe(cVar);
                }
                return true;
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                EmptySubscription.error(th2, cVar);
                return true;
            }
        } catch (Throwable th3) {
            C17797a.m17024b(th3);
            EmptySubscription.error(th3, cVar);
            return true;
        }
    }

    /* renamed from: a */
    public static <T, U> AbstractC18536j<U> m16843a(T t, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends U>> hVar) {
        return C17793a.m17098a(new C18024a(t, hVar));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: io.reactivex.internal.operators.flowable.ax$a */
    /* loaded from: classes.dex */
    public static final class C18024a<T, R> extends AbstractC18536j<R> {

        /* renamed from: b */
        final T f57166b;

        /* renamed from: c */
        final AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> f57167c;

        C18024a(T t, AbstractC17774h<? super T, ? extends AbstractC20359b<? extends R>> hVar) {
            this.f57166b = t;
            this.f57167c = hVar;
        }

        @Override // io.reactivex.AbstractC18536j
        /* renamed from: d */
        public void mo15812d(AbstractC20360c<? super R> cVar) {
            try {
                AbstractC20359b bVar = (AbstractC20359b) C17871a.m16931a(this.f57167c.apply((T) this.f57166b), "The mapper returned a null Publisher");
                if (bVar instanceof Callable) {
                    try {
                        Object call = ((Callable) bVar).call();
                        if (call == null) {
                            EmptySubscription.complete(cVar);
                        } else {
                            cVar.onSubscribe(new ScalarSubscription(cVar, call));
                        }
                    } catch (Throwable th) {
                        C17797a.m17024b(th);
                        EmptySubscription.error(th, cVar);
                    }
                } else {
                    bVar.subscribe(cVar);
                }
            } catch (Throwable th2) {
                EmptySubscription.error(th2, cVar);
            }
        }
    }
}
