package androidx.lifecycle;

/* loaded from: classes.dex */
public interface FullLifecycleObserver extends LifecycleObserver {
    /* renamed from: a */
    void m38255a(LifecycleOwner lifecycleOwner);

    /* renamed from: b */
    void m38254b(LifecycleOwner lifecycleOwner);

    /* renamed from: c */
    void m38253c(LifecycleOwner lifecycleOwner);

    /* renamed from: d */
    void m38252d(LifecycleOwner lifecycleOwner);

    void onDestroy(LifecycleOwner lifecycleOwner);

    void onResume(LifecycleOwner lifecycleOwner);
}
