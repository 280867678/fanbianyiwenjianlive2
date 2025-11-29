package io.reactivex.internal.subscribers;

import com.google.android.exoplayer2.C6011c;
import io.reactivex.AbstractC18541o;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.C18521b;
import java.util.concurrent.atomic.AtomicLong;
import org.p551b.AbstractC20360c;
import org.p551b.AbstractC20361d;

/* loaded from: classes.dex */
public abstract class SinglePostCompleteSubscriber<T, R> extends AtomicLong implements AbstractC18541o<T>, AbstractC20361d {
    static final long COMPLETE_MASK = Long.MIN_VALUE;
    static final long REQUEST_MASK = Long.MAX_VALUE;
    private static final long serialVersionUID = 7917814472626990048L;
    protected final AbstractC20360c<? super R> actual;
    protected long produced;

    /* renamed from: s */
    protected AbstractC20361d f58908s;
    protected R value;

    protected void onDrop(R r) {
    }

    public SinglePostCompleteSubscriber(AbstractC20360c<? super R> cVar) {
        this.actual = cVar;
    }

    @Override // io.reactivex.AbstractC18541o, org.p551b.AbstractC20360c
    public void onSubscribe(AbstractC20361d dVar) {
        if (SubscriptionHelper.validate(this.f58908s, dVar)) {
            this.f58908s = dVar;
            this.actual.onSubscribe(this);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final void complete(R r) {
        long j = this.produced;
        if (j != 0) {
            C18521b.m16574c(this, j);
        }
        while (true) {
            long j2 = get();
            if ((j2 & Long.MIN_VALUE) != 0) {
                onDrop(r);
                return;
            } else if ((j2 & Long.MAX_VALUE) != 0) {
                lazySet(C6011c.f17743b);
                this.actual.onNext(r);
                this.actual.onComplete();
                return;
            } else {
                this.value = r;
                if (!compareAndSet(0L, Long.MIN_VALUE)) {
                    this.value = null;
                } else {
                    return;
                }
            }
        }
    }

    @Override // org.p551b.AbstractC20361d
    public final void request(long j) {
        long j2;
        if (SubscriptionHelper.validate(j)) {
            do {
                j2 = get();
                if ((j2 & Long.MIN_VALUE) != 0) {
                    if (compareAndSet(Long.MIN_VALUE, C6011c.f17743b)) {
                        this.actual.onNext((R) this.value);
                        this.actual.onComplete();
                        return;
                    }
                    return;
                }
            } while (!compareAndSet(j2, C18521b.m16578a(j2, j)));
            this.f58908s.request(j);
        }
    }

    public void cancel() {
        this.f58908s.cancel();
    }
}
