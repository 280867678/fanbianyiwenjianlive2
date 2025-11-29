package io.reactivex.internal.operators.flowable;

import io.reactivex.AbstractC18536j;
import io.reactivex.AbstractC18541o;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.functions.C17871a;
import io.reactivex.internal.p472a.AbstractC17817a;
import io.reactivex.internal.subscribers.AbstractC18506a;
import io.reactivex.internal.subscribers.AbstractC18507b;
import io.reactivex.p468c.AbstractC17774h;
import org.p551b.AbstractC20360c;

/* renamed from: io.reactivex.internal.operators.flowable.aq */
/* loaded from: classes3.dex */
public final class C18011aq<T, U> extends AbstractC17985a<T, U> {

    /* renamed from: c */
    final AbstractC17774h<? super T, ? extends U> f57135c;

    public C18011aq(AbstractC18536j<T> jVar, AbstractC17774h<? super T, ? extends U> hVar) {
        super(jVar);
        this.f57135c = hVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.reactivex.AbstractC18536j
    /* renamed from: d */
    public void mo15812d(AbstractC20360c<? super U> cVar) {
        if (cVar instanceof AbstractC17817a) {
            this.f57088b.m16385a((AbstractC18541o) new C18012a((AbstractC17817a) cVar, this.f57135c));
        } else {
            this.f57088b.m16385a((AbstractC18541o) new C18013b(cVar, this.f57135c));
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.aq$b */
    /* loaded from: classes.dex */
    static final class C18013b<T, U> extends AbstractC18507b<T, U> {

        /* renamed from: d */
        final AbstractC17774h<? super T, ? extends U> f57137d;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C18013b(AbstractC20360c<? super U> cVar, AbstractC17774h<? super T, ? extends U> hVar) {
            super(cVar);
            this.f57137d = hVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58918m) {
                if (this.f58919n != 0) {
                    this.f58915j.onNext(null);
                    return;
                }
                try {
                    this.f58915j.onNext(C17871a.m16931a(this.f57137d.apply(t), "The mapper function returned a null value."));
                } catch (Throwable th) {
                    m16596a(th);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16597a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public U poll() throws Exception {
            T poll = this.f58917l.poll();
            if (poll != null) {
                return (U) C17871a.m16931a(this.f57137d.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }
    }

    /* renamed from: io.reactivex.internal.operators.flowable.aq$a */
    /* loaded from: classes.dex */
    static final class C18012a<T, U> extends AbstractC18506a<T, U> {

        /* renamed from: d */
        final AbstractC17774h<? super T, ? extends U> f57136d;

        C18012a(AbstractC17817a<? super U> aVar, AbstractC17774h<? super T, ? extends U> hVar) {
            super(aVar);
            this.f57136d = hVar;
        }

        @Override // org.p551b.AbstractC20360c
        public void onNext(T t) {
            if (!this.f58913m) {
                if (this.f58914n != 0) {
                    this.f58910j.onNext(null);
                    return;
                }
                try {
                    this.f58910j.onNext(C17871a.m16931a(this.f57136d.apply(t), "The mapper function returned a null value."));
                } catch (Throwable th) {
                    m16600a(th);
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17817a
        public boolean tryOnNext(T t) {
            if (this.f58913m) {
                return false;
            }
            try {
                return this.f58910j.tryOnNext(C17871a.m16931a(this.f57136d.apply(t), "The mapper function returned a null value."));
            } catch (Throwable th) {
                m16600a(th);
                return true;
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            return m16601a(i);
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public U poll() throws Exception {
            T poll = this.f58912l.poll();
            if (poll != null) {
                return (U) C17871a.m16931a(this.f57136d.apply(poll), "The mapper function returned a null value.");
            }
            return null;
        }
    }
}
