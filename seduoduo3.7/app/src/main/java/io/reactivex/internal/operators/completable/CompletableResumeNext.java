package io.reactivex.internal.operators.completable;

import io.reactivex.Completable;
import io.reactivex.CompletableObserver;
import io.reactivex.CompletableSource;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes2.dex */
public final class CompletableResumeNext extends Completable {

    /* renamed from: a */
    public final CompletableSource f35808a;

    /* renamed from: b */
    public final Function<? super Throwable, ? extends CompletableSource> f35809b;

    /* loaded from: classes2.dex */
    static final class ResumeNextObserver extends AtomicReference<Disposable> implements CompletableObserver, Disposable {

        /* renamed from: a */
        public final CompletableObserver f35810a;

        /* renamed from: b */
        public final Function<? super Throwable, ? extends CompletableSource> f35811b;

        /* renamed from: c */
        public boolean f35812c;

        public ResumeNextObserver(CompletableObserver completableObserver, Function<? super Throwable, ? extends CompletableSource> function) {
            this.f35810a = completableObserver;
            this.f35811b = function;
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4508a(Disposable disposable) {
            DisposableHelper.m5616a((AtomicReference<Disposable>) this, disposable);
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: c */
        public void mo4503c() {
            this.f35810a.mo4503c();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return DisposableHelper.m5619a(get());
        }

        @Override // io.reactivex.CompletableObserver
        /* renamed from: a */
        public void mo4506a(Throwable th) {
            if (this.f35812c) {
                this.f35810a.mo4506a(th);
                return;
            }
            this.f35812c = true;
            try {
                CompletableSource apply = this.f35811b.apply(th);
                ObjectHelper.m5573a(apply, "The errorMapper returned a null CompletableSource");
                apply.mo5750a(this);
            } catch (Throwable th2) {
                Exceptions.m5628b(th2);
                this.f35810a.mo4506a(new CompositeException(th, th2));
            }
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            DisposableHelper.m5617a((AtomicReference<Disposable>) this);
        }
    }

    @Override // io.reactivex.Completable
    /* renamed from: b */
    public void mo4505b(CompletableObserver completableObserver) {
        ResumeNextObserver resumeNextObserver = new ResumeNextObserver(completableObserver, this.f35809b);
        completableObserver.mo4508a(resumeNextObserver);
        this.f35808a.mo5750a(resumeNextObserver);
    }
}
