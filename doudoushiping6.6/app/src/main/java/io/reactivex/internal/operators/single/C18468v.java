package io.reactivex.internal.operators.single;

import io.reactivex.AbstractC17748ai;
import io.reactivex.AbstractC17751al;
import io.reactivex.AbstractC17761ao;
import io.reactivex.exceptions.C17797a;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.operators.single.C18463s;
import io.reactivex.internal.operators.single.SingleZipArray;
import io.reactivex.p468c.AbstractC17774h;
import java.util.Arrays;
import java.util.NoSuchElementException;

/* renamed from: io.reactivex.internal.operators.single.v */
/* loaded from: classes.dex */
public final class C18468v<T, R> extends AbstractC17748ai<R> {

    /* renamed from: a */
    final Iterable<? extends AbstractC17761ao<? extends T>> f58780a;

    /* renamed from: b */
    final AbstractC17774h<? super Object[], ? extends R> f58781b;

    public C18468v(Iterable<? extends AbstractC17761ao<? extends T>> iterable, AbstractC17774h<? super Object[], ? extends R> hVar) {
        this.f58780a = iterable;
        this.f58781b = hVar;
    }

    @Override // io.reactivex.AbstractC17748ai
    /* renamed from: b */
    protected void mo15609b(AbstractC17751al<? super R> alVar) {
        AbstractC17761ao[] aoVarArr = new AbstractC17761ao[8];
        try {
            AbstractC17761ao[] aoVarArr2 = aoVarArr;
            int i = 0;
            for (AbstractC17761ao<? extends T> aoVar : this.f58780a) {
                if (aoVar == null) {
                    EmptyDisposable.error(new NullPointerException("One of the sources is null"), alVar);
                    return;
                }
                if (i == aoVarArr2.length) {
                    aoVarArr2 = (AbstractC17761ao[]) Arrays.copyOf(aoVarArr2, (i >> 2) + i);
                }
                i++;
                aoVarArr2[i] = aoVar;
            }
            if (i == 0) {
                EmptyDisposable.error(new NoSuchElementException(), alVar);
            } else if (i == 1) {
                aoVarArr2[0].mo17163a(new C18463s.C18464a(alVar, new C18469a()));
            } else {
                SingleZipArray.ZipCoordinator zipCoordinator = new SingleZipArray.ZipCoordinator(alVar, i, this.f58781b);
                alVar.onSubscribe(zipCoordinator);
                for (int i2 = 0; i2 < i && !zipCoordinator.isDisposed(); i2++) {
                    aoVarArr2[i2].mo17163a(zipCoordinator.observers[i2]);
                }
            }
        } catch (Throwable th) {
            C17797a.m17024b(th);
            EmptyDisposable.error(th, alVar);
        }
    }

    /* renamed from: io.reactivex.internal.operators.single.v$a */
    /* loaded from: classes.dex */
    final class C18469a implements AbstractC17774h<T, R> {
        C18469a() {
        }

        /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object[], java.lang.Object] */
        @Override // io.reactivex.p468c.AbstractC17774h
        public R apply(T t) throws Exception {
            return (R) C17871a.m16931a(C18468v.this.f58781b.apply(new Object[]{t}), "The zipper returned a null value");
        }
    }
}
