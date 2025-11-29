package p472k;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: k.l */
/* loaded from: classes2.dex */
public final class C7680l {

    /* renamed from: a */
    private final Method f27615a;

    /* renamed from: b */
    private final List<?> f27616b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7680l(Method method, List<?> list) {
        this.f27615a = method;
        this.f27616b = Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    public Method mo26305a() {
        return this.f27615a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f27615a.getDeclaringClass().getName(), this.f27615a.getName(), this.f27616b);
    }
}
