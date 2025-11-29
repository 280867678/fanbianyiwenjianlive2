package tencent.p052b1;

/* renamed from: tencent.b1.b */
/* loaded from: classes.dex */
public interface FullLifecycleObserver extends LifecycleObserver {
    /* renamed from: a */
    void m9817a(LifecycleOwner gVar);

    /* renamed from: b */
    void m9816b(LifecycleOwner gVar);

    void onDestroy(LifecycleOwner gVar);

    void onResume(LifecycleOwner gVar);

    void onStart(LifecycleOwner gVar);

    void onStop(LifecycleOwner gVar);
}
