package androidx.lifecycle;

import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes.dex */
public abstract class Lifecycle {
    @NonNull

    /* renamed from: a */
    public AtomicReference<Object> f4608a = new AtomicReference<>();

    /* renamed from: androidx.lifecycle.Lifecycle$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C04541 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4609a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f4610b = new int[Event.values().length];

        static {
            try {
                f4610b[Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4610b[Event.ON_STOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4610b[Event.ON_START.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4610b[Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4610b[Event.ON_RESUME.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4610b[Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4610b[Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f4609a = new int[State.values().length];
            try {
                f4609a[State.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f4609a[State.STARTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f4609a[State.RESUMED.ordinal()] = 3;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f4609a[State.DESTROYED.ordinal()] = 4;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f4609a[State.INITIALIZED.ordinal()] = 5;
            } catch (NoSuchFieldError unused12) {
            }
        }
    }

    /* loaded from: classes.dex */
    public enum Event {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        @Nullable
        /* renamed from: a */
        public static Event m38250a(@NonNull State state) {
            int i = C04541.f4609a[state.ordinal()];
            if (i == 1) {
                return ON_DESTROY;
            }
            if (i == 2) {
                return ON_STOP;
            }
            if (i != 3) {
                return null;
            }
            return ON_PAUSE;
        }

        @Nullable
        /* renamed from: b */
        public static Event m38249b(@NonNull State state) {
            int i = C04541.f4609a[state.ordinal()];
            if (i == 1) {
                return ON_START;
            }
            if (i == 2) {
                return ON_RESUME;
            }
            if (i != 5) {
                return null;
            }
            return ON_CREATE;
        }

        @NonNull
        /* renamed from: c */
        public State m38248c() {
            switch (C04541.f4610b[ordinal()]) {
                case 1:
                case 2:
                    return State.CREATED;
                case 3:
                case 4:
                    return State.STARTED;
                case 5:
                    return State.RESUMED;
                case 6:
                    return State.DESTROYED;
                default:
                    throw new IllegalArgumentException(this + " has no target state");
            }
        }
    }

    /* loaded from: classes.dex */
    public enum State {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        /* renamed from: a */
        public boolean m38247a(@NonNull State state) {
            return compareTo(state) >= 0;
        }
    }

    @NonNull
    @MainThread
    /* renamed from: a */
    public abstract State mo38246a();

    @MainThread
    /* renamed from: a */
    public abstract void mo38242a(@NonNull LifecycleObserver lifecycleObserver);

    @MainThread
    /* renamed from: b */
    public abstract void mo38237b(@NonNull LifecycleObserver lifecycleObserver);
}
