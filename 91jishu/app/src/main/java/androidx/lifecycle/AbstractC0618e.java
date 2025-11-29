package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;

/* renamed from: androidx.lifecycle.e */
/* loaded from: classes.dex */
public abstract class AbstractC0618e {

    /* renamed from: a */
    AtomicReference<Object> f3326a = new AtomicReference<>();

    /* renamed from: androidx.lifecycle.e$a */
    /* loaded from: classes.dex */
    public enum EnumC0619a {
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
    public enum EnumC0620b {
        DESTROYED,
        INITIALIZED,
        CREATED,
        STARTED,
        RESUMED;

        public boolean isAtLeast(EnumC0620b enumC0620b) {
            return compareTo(enumC0620b) >= 0;
        }
    }

    /* renamed from: a */
    public abstract void mo23962a(AbstractC0622g abstractC0622g);

    /* renamed from: b */
    public abstract EnumC0620b mo23961b();

    /* renamed from: c */
    public abstract void mo23960c(AbstractC0622g abstractC0622g);
}
