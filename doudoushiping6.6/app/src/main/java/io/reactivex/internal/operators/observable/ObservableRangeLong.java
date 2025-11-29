package io.reactivex.internal.operators.observable;

import io.reactivex.AbstractC17742ag;
import io.reactivex.AbstractC18590z;
import io.reactivex.annotations.AbstractC17759f;
import io.reactivex.internal.observers.BasicIntQueueDisposable;

/* loaded from: classes3.dex */
public final class ObservableRangeLong extends AbstractC18590z<Long> {

    /* renamed from: a */
    private final long f57889a;

    /* renamed from: b */
    private final long f57890b;

    public ObservableRangeLong(long j, long j2) {
        this.f57889a = j;
        this.f57890b = j2;
    }

    @Override // io.reactivex.AbstractC18590z
    /* renamed from: a */
    protected void mo409a(AbstractC17742ag<? super Long> agVar) {
        long j = this.f57889a;
        RangeDisposable rangeDisposable = new RangeDisposable(agVar, j, j + this.f57890b);
        agVar.onSubscribe(rangeDisposable);
        rangeDisposable.run();
    }

    /* loaded from: classes.dex */
    static final class RangeDisposable extends BasicIntQueueDisposable<Long> {
        private static final long serialVersionUID = 396518478098735504L;
        final AbstractC17742ag<? super Long> actual;
        final long end;
        boolean fused;
        long index;

        RangeDisposable(AbstractC17742ag<? super Long> agVar, long j, long j2) {
            this.actual = agVar;
            this.index = j;
            this.end = j2;
        }

        void run() {
            if (!this.fused) {
                AbstractC17742ag<? super Long> agVar = this.actual;
                long j = this.end;
                for (long j2 = this.index; j2 != j && get() == 0; j2++) {
                    agVar.onNext(Long.valueOf(j2));
                }
                if (get() == 0) {
                    lazySet(1);
                    agVar.onComplete();
                }
            }
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        @AbstractC17759f
        public Long poll() throws Exception {
            long j = this.index;
            if (j != this.end) {
                this.index = 1 + j;
                return Long.valueOf(j);
            }
            lazySet(1);
            return null;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public boolean isEmpty() {
            return this.index == this.end;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17831o
        public void clear() {
            this.index = this.end;
            lazySet(1);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public void dispose() {
            set(1);
        }

        @Override // io.reactivex.disposables.AbstractC17789b
        public boolean isDisposed() {
            return get() != 0;
        }

        @Override // io.reactivex.internal.p472a.AbstractC17827k
        public int requestFusion(int i) {
            if ((i & 1) == 0) {
                return 0;
            }
            this.fused = true;
            return 1;
        }
    }
}
