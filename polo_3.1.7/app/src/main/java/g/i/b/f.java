package g.i.b;

import kotlin.jvm.internal.Lambda;

/* compiled from: ReflectionFactory.java */
/* loaded from: classes2.dex */
public class f {
    public String a(Lambda lambda) {
        return a((c) lambda);
    }

    public String a(c cVar) {
        String obj = cVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
