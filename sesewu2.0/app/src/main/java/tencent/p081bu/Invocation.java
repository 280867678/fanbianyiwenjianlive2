package tencent.p081bu;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* renamed from: tencent.bu.l */
/* loaded from: classes.dex */
public final class Invocation {

    /* renamed from: a */
    public final Method f6290a;

    /* renamed from: b */
    public final List<?> f6291b;

    public Invocation(Method method, List<?> list) {
        this.f6290a = method;
        this.f6291b = Collections.unmodifiableList(list);
    }

    public String toString() {
        return String.format("%s.%s() %s", this.f6290a.getDeclaringClass().getName(), this.f6290a.getName(), this.f6291b);
    }
}
