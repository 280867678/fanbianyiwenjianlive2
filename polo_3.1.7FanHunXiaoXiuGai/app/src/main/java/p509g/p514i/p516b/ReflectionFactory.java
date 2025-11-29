package p509g.p514i.p516b;

import kotlin.jvm.internal.Lambda;

/* renamed from: g.i.b.f */
/* loaded from: classes2.dex */
public class ReflectionFactory {
    /* renamed from: a */
    public String m370a(Lambda lambda) {
        return m371a((FunctionBase) lambda);
    }

    /* renamed from: a */
    public String m371a(FunctionBase cVar) {
        String obj = cVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
