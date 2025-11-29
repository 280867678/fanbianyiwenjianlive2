package retrofit2;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class Invocation {

    /* renamed from: a */
    public final Method f44471a;

    /* renamed from: b */
    public final List<?> f44472b;

    public Invocation(Method method, List<?> list) {
        this.f44471a = method;
        this.f44472b = Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    public Method m245a() {
        return this.f44471a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f44471a.getDeclaringClass().getName(), this.f44471a.getName(), this.f44472b);
    }
}
