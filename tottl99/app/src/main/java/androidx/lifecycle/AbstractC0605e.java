package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.lifecycle.e */
/* loaded from: classes.dex */
public abstract class AbstractC0605e {

    /* renamed from: a */
    AtomicReference<Object> f3325a = new AtomicReference<>();

    /* renamed from: androidx.lifecycle.e$a */
    /* loaded from: classes.dex */
    public enum EnumC0606a {
        ON_CREATE,
        ON_START,
        ON_RESUME,
        ON_PAUSE,
        ON_STOP,
        ON_DESTROY,
        ON_ANY
    }

    /* renamed from: androidx.lifecycle.e$b */
    /* loaded from: classes.dex */
    public enum EnumC0607b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public boolean isAtLeast(EnumC0607b enumC0607b) {
            return compareTo(enumC0607b) >= 0;
        }
    }

    /* renamed from: a */
    public abstract void mo3578a(AbstractC0609g abstractC0609g);

    /* renamed from: b */
    public abstract EnumC0607b mo3579b();

    /* renamed from: c */
    public abstract void mo3580c(AbstractC0609g abstractC0609g);
}
