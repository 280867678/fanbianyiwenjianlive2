package b.b.b.w;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class v extends y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Method f2481a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ int f2482b;

    public v(Method method, int i) {
        this.f2481a = method;
        this.f2482b = i;
    }

    @Override // b.b.b.w.y
    public <T> T a(Class<T> cls) {
        return (T) this.f2481a.invoke(null, cls, Integer.valueOf(this.f2482b));
    }
}
