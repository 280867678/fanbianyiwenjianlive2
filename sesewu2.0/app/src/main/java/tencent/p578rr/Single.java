package tencent.p578rr;

import java.util.Objects;
import tencent.p079bs.FlowableFlatMapPublisher;
import tencent.p079bs.FlowableFromIterable;
import tencent.p143ds.SingleInternalHelper;
import tencent.p143ds.SingleMap;
import tencent.p143ds.SingleObserveOn;
import tencent.p143ds.SingleSubscribeOn;
import tencent.p143ds.SingleZipArray;
import tencent.p300is.ExceptionHelper;
import tencent.p485or.C4209e;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p702vr.BiFunction;
import tencent.p764xr.C6840a;
import tencent.p826zr.BlockingMultiObserver;
import tencent.p826zr.ConsumerSingleObserver;

/* renamed from: tencent.rr.k */
/* loaded from: classes.dex */
public abstract class Single<T> implements SingleSource<T> {
    /* renamed from: d */
    public static <T> Flowable<T> m3711d(Iterable<? extends SingleSource<? extends T>> iterable) {
        int i = Flowable.f20054a;
        return new FlowableFlatMapPublisher(new FlowableFromIterable(iterable), SingleInternalHelper.INSTANCE, true, Integer.MAX_VALUE, Flowable.f20054a);
    }

    /* renamed from: i */
    public static <T1, T2, R> Single<R> m3706i(SingleSource<? extends T1> oVar, SingleSource<? extends T2> oVar2, BiFunction<? super T1, ? super T2, ? extends R> bVar) {
        Objects.requireNonNull(oVar, "source1 is null");
        Objects.requireNonNull(oVar2, "source2 is null");
        return new SingleZipArray(new SingleSource[]{oVar, oVar2}, new C6840a.C6841a(bVar));
    }

    @Override // tencent.p578rr.SingleSource
    /* renamed from: a */
    public final void mo3705a(SingleObserver<? super T> mVar) {
        Objects.requireNonNull(mVar, "observer is null");
        try {
            mo3708g(mVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C4209e.m5271h(th);
            NullPointerException nullPointerException = new NullPointerException("subscribeActual failed");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: b */
    public final T m3713b() {
        BlockingMultiObserver dVar = new BlockingMultiObserver();
        mo3705a(dVar);
        if (dVar.getCount() != 0) {
            try {
                dVar.await();
            } catch (InterruptedException e) {
                dVar.f27627d = true;
                Disposable bVar = dVar.f27626c;
                if (bVar != null) {
                    bVar.mo21f();
                }
                throw ExceptionHelper.m8069a(e);
            }
        }
        Throwable th = dVar.f27625b;
        if (th == null) {
            return dVar.f27624a;
        }
        throw ExceptionHelper.m8069a(th);
    }

    /* renamed from: c */
    public final <R> Single<R> m3712c(AbstractC5961d<? super T, ? extends R> dVar) {
        return new SingleMap(this, dVar);
    }

    /* renamed from: e */
    public final Single<T> m3710e(AbstractC5237j jVar) {
        Objects.requireNonNull(jVar, "scheduler is null");
        return new SingleObserveOn(this, jVar);
    }

    /* renamed from: f */
    public final Disposable m3709f(AbstractC5960c<? super T> cVar, AbstractC5960c<? super Throwable> cVar2) {
        Objects.requireNonNull(cVar, "onSuccess is null");
        ConsumerSingleObserver fVar = new ConsumerSingleObserver(cVar, cVar2);
        mo3705a(fVar);
        return fVar;
    }

    /* renamed from: g */
    public abstract void mo3708g(SingleObserver<? super T> mVar);

    /* renamed from: h */
    public final Single<T> m3707h(AbstractC5237j jVar) {
        Objects.requireNonNull(jVar, "scheduler is null");
        return new SingleSubscribeOn(this, jVar);
    }
}
