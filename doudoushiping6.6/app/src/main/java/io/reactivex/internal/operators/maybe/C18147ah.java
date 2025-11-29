package io.reactivex.internal.operators.maybe;

import io.reactivex.AbstractC18571q;
import io.reactivex.AbstractC18584t;
import io.reactivex.AbstractC18587w;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.maybe.C18135aa;
import io.reactivex.internal.operators.maybe.MaybeZipArray;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Arrays;

/* renamed from: io.reactivex.internal.operators.maybe.ah */
/* loaded from: classes.dex */
public final class C18147ah<T, R> extends AbstractC18571q<R> {

    /* renamed from: a */
    final Iterable<? extends AbstractC18587w<? extends T>> f57598a;

    /* renamed from: b */
    final AbstractC17774h<? super Object[], ? extends R> f57599b;

    public C18147ah(Iterable<? extends AbstractC18587w<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        this.f57598a = iterable;
        this.f57599b = hVar;
    }

    @Override // io.reactivex.AbstractC18571q
    /* renamed from: b */
    protected void mo15638b(AbstractC18584t<? super R> tVar) {
        AbstractC18587w[] wVarArr = new AbstractC18587w[8];
        try {
            AbstractC18587w[] wVarArr2 = wVarArr;
            int i = 0;
            for (AbstractC18587w<? extends T> wVar : this.f57598a) {
                if (wVar == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), tVar);
                    return;
                }
                if (i == wVarArr2.length) {
                    wVarArr2 = (AbstractC18587w[]) Arrays.copyOf(wVarArr2, (i >> 2) + i);
                }
                i++;
                wVarArr2[i] = wVar;
            }
            if (i == 0) {
                EmptyDisposable.complete(tVar);
            } else if (i == 1) {
                wVarArr2[0].mo15538a(new C18135aa.C18136a(tVar, new C18148a()));
            } else {
                MaybeZipArray.ZipCoordinator zipCoordinator = new MaybeZipArray.ZipCoordinator(tVar, i, this.f57599b);
                tVar.onSubscribe(zipCoordinator);
                for (int i2 = 0; i2 < i && !zipCoordinator.isDisposed(); i2++) {
                    wVarArr2[i2].mo15538a(zipCoordinator.observers[i2]);
                }
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, tVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.maybe.ah$a */
    /* loaded from: classes.dex */
    final class C18148a implements AbstractC17774h<T, R> {
        C18148a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return (R) C17871a.m16931a(C18147ah.this.f57599b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }
}
