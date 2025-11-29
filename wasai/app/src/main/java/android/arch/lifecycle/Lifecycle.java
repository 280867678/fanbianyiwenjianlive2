package android.arch.lifecycle;

/* renamed from: android.arch.lifecycle.c */
/* loaded from: classes.dex */
public abstract class Lifecycle {

    /* compiled from: Lifecycle.java */
    /* renamed from: android.arch.lifecycle.c$a */
    /* loaded from: classes.dex */
    public enum EnumC0015a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY
    }

    /* renamed from: a */
    public abstract EnumC0016b mo26219a();

    /* renamed from: a */
    public abstract void mo26215a(LifecycleObserver dVar);

    /* renamed from: b */
    public abstract void mo26210b(LifecycleObserver dVar);

    /* compiled from: Lifecycle.java */
    /* renamed from: android.arch.lifecycle.c$b */
    /* loaded from: classes.dex */
    public enum EnumC0016b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        /* renamed from: a */
        public boolean m26220a(EnumC0016b bVar) {
            return compareTo(bVar) >= 0;
        }
    }
}
