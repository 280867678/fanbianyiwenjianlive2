package io.reactivex.internal.operators.maybe;

import io.reactivex.MaybeObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Action;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public final class MaybeDoFinally<T> extends AbstractMaybeWithUpstream<T, T> {

    /* renamed from: b */
    public final Action f37460b;

    @Override // io.reactivex.Maybe
    /* renamed from: b */
    public void mo4499b(MaybeObserver<? super T> maybeObserver) {
        this.f37375a.mo5723a(new DoFinallyObserver(maybeObserver, this.f37460b));
    }

    /* loaded from: classes2.dex */
    static final class DoFinallyObserver<T> extends AtomicInteger implements MaybeObserver<T>, Disposable {

        /* renamed from: a */
        public final MaybeObserver<? super T> f37461a;

        /* renamed from: b */
        public final Action f37462b;

        /* renamed from: c */
        public Disposable f37463c;

        public DoFinallyObserver(MaybeObserver<? super T> maybeObserver, Action action) {
            this.f37461a = maybeObserver;
            this.f37462b = action;
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4502a(Disposable disposable) {
            if (DisposableHelper.m5618a(this.f37463c, disposable)) {
                this.f37463c = disposable;
                this.f37461a.mo4502a(this);
            }
        }

        /* renamed from: b */
        public void m5227b() {
            if (compareAndSet(0, 1)) {
                try {
                    this.f37462b.run();
                } catch (Throwable th) {
                    Exceptions.m5628b(th);
                    RxJavaPlugins.m4582b(th);
                }
            }
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4496c(T t) {
            this.f37461a.mo4496c(t);
            m5227b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: d */
        public boolean mo123d() {
            return this.f37463c.mo123d();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: c */
        public void mo4497c() {
            this.f37461a.mo4497c();
            m5227b();
        }

        @Override // io.reactivex.MaybeObserver
        /* renamed from: a */
        public void mo4500a(Throwable th) {
            this.f37461a.mo4500a(th);
            m5227b();
        }

        @Override // io.reactivex.disposables.Disposable
        /* renamed from: a */
        public void mo124a() {
            this.f37463c.mo124a();
            m5227b();
        }
    }
}
