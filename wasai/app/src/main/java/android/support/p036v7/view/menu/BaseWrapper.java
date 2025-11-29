package android.support.p036v7.view.menu;

/* renamed from: android.support.v7.view.menu.d */
/* loaded from: classes.dex */
class BaseWrapper<T> {

    /* renamed from: b */
    final T f3175b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public BaseWrapper(T t) {
        if (t != null) {
            this.f3175b = t;
            return;
        }
        throw new IllegalArgumentException("Wrapped Object can not be null.");
    }
}
