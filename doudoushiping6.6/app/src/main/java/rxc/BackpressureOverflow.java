package rxc;

import rxc.annotations.Beta;
import rxc.exceptions.MissingBackpressureException;
import rxc.internal.operators.CryptoBox;

@Beta
/* loaded from: classes6.dex */
public final class BackpressureOverflow {
    public static final Strategy ON_OVERFLOW_ERROR = Error.INSTANCE;
    public static final Strategy ON_OVERFLOW_DEFAULT = ON_OVERFLOW_ERROR;
    public static final Strategy ON_OVERFLOW_DROP_OLDEST = DropOldest.INSTANCE;
    public static final Strategy ON_OVERFLOW_DROP_LATEST = DropLatest.INSTANCE;

    /* loaded from: classes6.dex */
    public interface Strategy {
        boolean mayAttemptDrop() throws MissingBackpressureException;
    }

    /* loaded from: classes6.dex */
    class DropOldest implements Strategy {
        static final DropOldest INSTANCE = new DropOldest();

        @Override // rxc.BackpressureOverflow.Strategy
        public boolean mayAttemptDrop() {
            return true;
        }

        private DropOldest() {
        }
    }

    /* loaded from: classes6.dex */
    class DropLatest implements Strategy {
        static final DropLatest INSTANCE = new DropLatest();

        @Override // rxc.BackpressureOverflow.Strategy
        public boolean mayAttemptDrop() {
            return false;
        }

        private DropLatest() {
        }
    }

    /* loaded from: classes6.dex */
    class Error implements Strategy {
        static final Error INSTANCE = new Error();

        private Error() {
        }

        @Override // rxc.BackpressureOverflow.Strategy
        public boolean mayAttemptDrop() throws MissingBackpressureException {
            throw new MissingBackpressureException(CryptoBox.decrypt("A350F6B415214C64461A833F0EBC2AFBD23D76C1624F612B"));
        }
    }
}
