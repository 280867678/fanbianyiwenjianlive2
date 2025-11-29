package p471rx;

import p471rx.exceptions.MissingBackpressureException;

/* renamed from: rx.BackpressureOverflow */
/* loaded from: classes2.dex */
public final class BackpressureOverflow {
    public static final Strategy ON_OVERFLOW_ERROR = Error.INSTANCE;
    public static final Strategy ON_OVERFLOW_DEFAULT = ON_OVERFLOW_ERROR;
    public static final Strategy ON_OVERFLOW_DROP_OLDEST = DropOldest.INSTANCE;
    public static final Strategy ON_OVERFLOW_DROP_LATEST = DropLatest.INSTANCE;

    /* renamed from: rx.BackpressureOverflow$Strategy */
    /* loaded from: classes2.dex */
    public interface Strategy {
        boolean mayAttemptDrop() throws MissingBackpressureException;
    }

    private BackpressureOverflow() {
        throw new IllegalStateException("No instances!");
    }

    /* renamed from: rx.BackpressureOverflow$DropOldest */
    /* loaded from: classes2.dex */
    static final class DropOldest implements Strategy {
        static final DropOldest INSTANCE = new DropOldest();

        @Override // p471rx.BackpressureOverflow.Strategy
        public boolean mayAttemptDrop() {
            return true;
        }

        private DropOldest() {
        }
    }

    /* renamed from: rx.BackpressureOverflow$DropLatest */
    /* loaded from: classes2.dex */
    static final class DropLatest implements Strategy {
        static final DropLatest INSTANCE = new DropLatest();

        @Override // p471rx.BackpressureOverflow.Strategy
        public boolean mayAttemptDrop() {
            return false;
        }

        private DropLatest() {
        }
    }

    /* renamed from: rx.BackpressureOverflow$Error */
    /* loaded from: classes2.dex */
    static final class Error implements Strategy {
        static final Error INSTANCE = new Error();

        private Error() {
        }

        @Override // p471rx.BackpressureOverflow.Strategy
        public boolean mayAttemptDrop() throws MissingBackpressureException {
            throw new MissingBackpressureException("Overflowed buffer");
        }
    }
}
