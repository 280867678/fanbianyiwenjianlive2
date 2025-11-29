package androidx.lifecycle;

import androidx.annotation.NonNull;
import androidx.lifecycle.Lifecycle;

/* loaded from: classes.dex */
public class FullLifecycleObserverAdapter implements LifecycleEventObserver {

    /* renamed from: a */
    public final FullLifecycleObserver f4605a;

    /* renamed from: b */
    public final LifecycleEventObserver f4606b;

    /* renamed from: androidx.lifecycle.FullLifecycleObserverAdapter$1 */
    /* loaded from: classes.dex */
    static /* synthetic */ class C04531 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f4607a = new int[Lifecycle.Event.values().length];

        static {
            try {
                f4607a[Lifecycle.Event.ON_CREATE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f4607a[Lifecycle.Event.ON_START.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f4607a[Lifecycle.Event.ON_RESUME.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f4607a[Lifecycle.Event.ON_PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f4607a[Lifecycle.Event.ON_STOP.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f4607a[Lifecycle.Event.ON_DESTROY.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f4607a[Lifecycle.Event.ON_ANY.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    public FullLifecycleObserverAdapter(FullLifecycleObserver fullLifecycleObserver, LifecycleEventObserver lifecycleEventObserver) {
        this.f4605a = fullLifecycleObserver;
        this.f4606b = lifecycleEventObserver;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    /* renamed from: a */
    public void mo36196a(@NonNull LifecycleOwner lifecycleOwner, @NonNull Lifecycle.Event event) {
        switch (C04531.f4607a[event.ordinal()]) {
            case 1:
                this.f4605a.m38255a(lifecycleOwner);
                break;
            case 2:
                this.f4605a.m38252d(lifecycleOwner);
                break;
            case 3:
                this.f4605a.onResume(lifecycleOwner);
                break;
            case 4:
                this.f4605a.m38254b(lifecycleOwner);
                break;
            case 5:
                this.f4605a.m38253c(lifecycleOwner);
                break;
            case 6:
                this.f4605a.onDestroy(lifecycleOwner);
                break;
            case 7:
                throw new IllegalArgumentException("ON_ANY must not been send by anybody");
        }
        LifecycleEventObserver lifecycleEventObserver = this.f4606b;
        if (lifecycleEventObserver != null) {
            lifecycleEventObserver.mo36196a(lifecycleOwner, event);
        }
    }
}
