package b.b.b.w;

import java.lang.reflect.Method;

/* loaded from: classes.dex */
public final class w extends y {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Method f2483a;

    public w(Method method) {
        this.f2483a = method;
    }

    @Override // b.b.b.w.y
    public <T> T a(Class<T> cls) {
        return (T) this.f2483a.invoke(null, cls, Object.class);
    }
}
