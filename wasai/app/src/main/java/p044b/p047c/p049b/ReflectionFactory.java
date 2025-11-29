package p044b.p047c.p049b;

/* renamed from: b.c.b.h */
/* loaded from: classes.dex */
public class ReflectionFactory {
    /* renamed from: a */
    public String m21615a(Lambda eVar) {
        String obj = eVar.getClass().getGenericInterfaces()[0].toString();
        return obj.startsWith("kotlin.jvm.functions.") ? obj.substring(21) : obj;
    }
}
