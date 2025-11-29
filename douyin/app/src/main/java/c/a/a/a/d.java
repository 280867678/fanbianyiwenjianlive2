package c.a.a.a;

import java.lang.reflect.Type;

/* loaded from: classes.dex */
public final class d implements i, j {
    @Override // c.a.a.a.j
    public final Object a(Object obj) {
        return ((Enum) obj).name();
    }

    @Override // c.a.a.a.i
    public final Object a(Object obj, Type type) {
        return Enum.valueOf((Class) type, obj.toString());
    }

    @Override // c.a.a.a.i, c.a.a.a.j
    public final boolean a(Class<?> cls) {
        return Enum.class.isAssignableFrom(cls);
    }
}
