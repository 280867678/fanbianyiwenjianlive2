package b.b.b.w;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class u extends y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Method f2479a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Object f2480b;

    public u(Method method, Object obj) {
        this.f2479a = method;
        this.f2480b = obj;
    }

    @Override // b.b.b.w.y
    public <T> T a(Class<T> cls) {
        return (T) this.f2479a.invoke(this.f2480b, cls);
    }
}
