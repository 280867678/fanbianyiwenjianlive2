package retrofit2;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: retrofit2.k */
/* loaded from: classes.dex */
public final class C21774k {

    /* renamed from: a */
    private final Method f67463a;

    /* renamed from: b */
    private final List<?> f67464b;

    /* renamed from: a */
    public static C21774k m359a(Method method, List<?> list) {
        C21811u.m255a(method, "method == null");
        C21811u.m255a(list, "arguments == null");
        return new C21774k(method, new ArrayList(list));
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public C21774k(Method method, List<?> list) {
        this.f67463a = method;
        this.f67464b = Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    public Method m360a() {
        return this.f67463a;
    }

    /* renamed from: b */
    public List<?> m358b() {
        return this.f67464b;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f67463a.getDeclaringClass().getName(), this.f67463a.getName(), this.f67464b);
    }
}
