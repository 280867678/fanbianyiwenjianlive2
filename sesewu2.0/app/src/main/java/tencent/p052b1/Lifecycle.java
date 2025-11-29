package tencent.p052b1;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: tencent.b1.d */
/* loaded from: classes.dex */
public abstract class Lifecycle {

    /* compiled from: Lifecycle.java */
    /* renamed from: tencent.b1.d$a */
    /* loaded from: classes.dex */
    public enum EnumC0983a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY;

        /* renamed from: b */
        public static EnumC0983a m9813b(EnumC0984b bVar) {
            int ordinal = bVar.ordinal();
            if (ordinal == 1) {
                return ON_CREATE;
            }
            if (ordinal == 2) {
                return ON_START;
            }
            if (ordinal != 3) {
                return null;
            }
            return ON_RESUME;
        }

        /* renamed from: a */
        public EnumC0984b m9814a() {
            int ordinal = ordinal();
            if (ordinal != 0) {
                if (ordinal != 1) {
                    if (ordinal == 2) {
                        return EnumC0984b.RESUMED;
                    }
                    if (ordinal != 3) {
                        if (ordinal != 4) {
                            if (ordinal == 5) {
                                return EnumC0984b.DESTROYED;
                            }
                            throw new IllegalArgumentException(this + " has no target state");
                        }
                    }
                }
                return EnumC0984b.STARTED;
            }
            return EnumC0984b.CREATED;
        }
    }

    /* compiled from: Lifecycle.java */
    /* renamed from: tencent.b1.d$b */
    /* loaded from: classes.dex */
    public enum EnumC0984b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED
    }

    public Lifecycle() {
        new AtomicReference();
    }

    /* renamed from: a */
    public abstract void mo9812a(LifecycleObserver fVar);

    /* renamed from: b */
    public abstract void mo9811b(LifecycleObserver fVar);
}
