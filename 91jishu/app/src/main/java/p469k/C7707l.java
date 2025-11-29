package p469k;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: k.l */
/* loaded from: classes2.dex */
public final class C7707l {

    /* renamed from: a */
    private final Method f30464a;

    /* renamed from: b */
    private final List<?> f30465b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C7707l(Method method, List<?> list) {
        this.f30464a = method;
        this.f30465b = Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    public Method m343a() {
        return this.f30464a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f30464a.getDeclaringClass().getName(), this.f30464a.getName(), this.f30465b);
    }
}
