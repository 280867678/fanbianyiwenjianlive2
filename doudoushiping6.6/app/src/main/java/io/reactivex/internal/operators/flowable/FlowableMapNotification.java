package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.exceptions.C17797a;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import io.reactivex.p468c.AbstractC17774h;
import java.util.concurrent.Callable;
import org.p551b.AbstractC20360c;

/* loaded from: classes3.dex */
public final class FlowableMapNotification<T, R> extends AbstractC17985a<T, R> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends R> f56874c;

    /* renamed from: d */
    final AbstractC17774h<? super Throwable, ? extends R> f56875d;

    /* renamed from: e */
    final Callable<? extends R> f56876e;

    public FlowableMapNotification(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends R> hVar, AbstractC17774h<? super Throwable, ? extends R> hVar2, Callable<? extends R> callable) {
        super(jVar);
        this.f56874c = hVar;
        this.f56875d = hVar2;
        this.f56876e = callable;
    }

    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    protected void mo15812d(AbstractC20360c<? super R> cVar) {
        this.f57088b.m16385a((AbstractC18541o) new MapNotificationSubscriber(cVar, this.f56874c, this.f56875d, this.f56876e));
    }

    /* loaded from: classes.dex */
    static final class MapNotificationSubscriber<T, R> extends SinglePostCompleteSubscriber<T, R> {
        private static final long serialVersionUID = 2757120512858778108L;
        final Callable<? extends R> onCompleteSupplier;
        final AbstractC17774h<? super Throwable, ? extends R> onErrorMapper;
        final AbstractC17774h<? super T, ? extends R> onNextMapper;

        MapNotificationSubscriber(AbstractC20360c<? super R> cVar, AbstractC17774h<? super T, ? extends R> hVar, AbstractC17774h<? super Throwable, ? extends R> hVar2, Callable<? extends R> callable) {
            super(cVar);
            this.onNextMapper = hVar;
            this.onErrorMapper = hVar2;
            this.onCompleteSupplier = callable;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            try {
                Object a = C17871a.m16931a(this.onNextMapper.apply(t), "The onNext publisher returned is null");
                this.produced++;
                this.actual.onNext(a);
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.p551b.AbstractC20360c
        public void onError(Throwable th) {
            try {
                complete(C17871a.m16931a(this.onErrorMapper.apply(th), "The onError publisher returned is null"));
            } catch (Throwable th2) {
                C17797a.m17024b(th2);
                this.actual.onError(new CompositeException(th, th2));
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // org.p551b.AbstractC20360c
        public void onComplete() {
            try {
                complete(C17871a.m16931a(this.onCompleteSupplier.call(), "The onComplete publisher returned is null"));
            } catch (Throwable th) {
                C17797a.m17024b(th);
                this.actual.onError(th);
            }
        }
    }
}
