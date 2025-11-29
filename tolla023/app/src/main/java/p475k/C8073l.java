package p475k;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: k.l */
/* loaded from: classes2.dex */
public final class C8073l {

    /* renamed from: a */
    private final Method f31336a;

    /* renamed from: b */
    private final List<?> f31337b;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C8073l(Method method, List<?> list) {
        this.f31336a = method;
        this.f31337b = Collections.unmodifiableList(list);
    }

    /* renamed from: a */
    public Method m375a() {
        return this.f31336a;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f31336a.getDeclaringClass().getName(), this.f31336a.getName(), this.f31337b);
    }
}
