package tencent.p578rr;

import java.util.NoSuchElementException;
import java.util.Objects;
import tencent.p111cs.ObservableMap;
import tencent.p111cs.ObservableObserveOn;
import tencent.p111cs.ObservableSubscribeOn;
import tencent.p111cs.ObservableZip;
import tencent.p300is.ExceptionHelper;
import tencent.p331js.RxJavaPlugins;
import tencent.p485or.C4209e;
import tencent.p640tr.Disposable;
import tencent.p702vr.AbstractC5960c;
import tencent.p702vr.AbstractC5961d;
import tencent.p702vr.Action;
import tencent.p702vr.BiFunction;
import tencent.p764xr.C6840a;
import tencent.p764xr.ObjectHelper;
import tencent.p826zr.BlockingFirstObserver;
import tencent.p826zr.LambdaObserver;

/* renamed from: tencent.rr.g */
/* loaded from: classes.dex */
public abstract class Observable<T> implements ObservableSource<T> {
    /* renamed from: m */
    public static <T1, T2, R> Observable<R> m3718m(ObservableSource<? extends T1> hVar, ObservableSource<? extends T2> hVar2, BiFunction<? super T1, ? super T2, ? extends R> bVar) {
        Objects.requireNonNull(hVar, "source1 is null");
        Objects.requireNonNull(hVar2, "source2 is null");
        Objects.requireNonNull(bVar, "f is null");
        C6840a.C6841a aVar = new C6840a.C6841a(bVar);
        int i = Flowable.f20054a;
        ObservableSource[] hVarArr = {hVar, hVar2};
        ObjectHelper.m1188a(i, "bufferSize");
        return new ObservableZip(hVarArr, null, aVar, i, false);
    }

    @Override // tencent.p578rr.ObservableSource
    /* renamed from: f */
    public final void mo3717f(AbstractC5236i<? super T> iVar) {
        Objects.requireNonNull(iVar, "observer is null");
        try {
            mo3720k(iVar);
        } catch (NullPointerException e) {
            throw e;
        } catch (Throwable th) {
            C4209e.m5271h(th);
            RxJavaPlugins.m7678m(th);
            NullPointerException nullPointerException = new NullPointerException("Actually not, but can't throw other exceptions due to RS");
            nullPointerException.initCause(th);
            throw nullPointerException;
        }
    }

    /* renamed from: g */
    public final T m3724g() {
        BlockingFirstObserver cVar = new BlockingFirstObserver();
        mo3717f(cVar);
        if (cVar.getCount() != 0) {
            try {
                cVar.await();
            } catch (InterruptedException e) {
                cVar.mo21f();
                throw ExceptionHelper.m8069a(e);
            }
        }
        Throwable th = cVar.f27621b;
        if (th == null) {
            T t = cVar.f27620a;
            if (t != null) {
                return t;
            }
            throw new NoSuchElementException();
        }
        throw ExceptionHelper.m8069a(th);
    }

    /* renamed from: h */
    public final <R> Observable<R> m3723h(AbstractC5961d<? super T, ? extends R> dVar) {
        return new ObservableMap(this, dVar);
    }

    /* renamed from: i */
    public final Observable<T> m3722i(AbstractC5237j jVar) {
        int i = Flowable.f20054a;
        ObjectHelper.m1188a(i, "bufferSize");
        return new ObservableObserveOn(this, jVar, false, i);
    }

    /* renamed from: j */
    public final Disposable m3721j(AbstractC5960c<? super T> cVar, AbstractC5960c<? super Throwable> cVar2, Action aVar, AbstractC5960c<? super Disposable> cVar3) {
        Objects.requireNonNull(cVar, "onNext is null");
        Objects.requireNonNull(cVar2, "onError is null");
        LambdaObserver hVar = new LambdaObserver(cVar, cVar2, aVar, cVar3);
        mo3717f(hVar);
        return hVar;
    }

    /* renamed from: k */
    public abstract void mo3720k(AbstractC5236i<? super T> iVar);

    /* renamed from: l */
    public final Observable<T> m3719l(AbstractC5237j jVar) {
        Objects.requireNonNull(jVar, "scheduler is null");
        return new ObservableSubscribeOn(this, jVar);
    }
}
