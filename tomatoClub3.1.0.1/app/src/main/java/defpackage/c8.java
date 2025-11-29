package defpackage;

/* renamed from: c8  reason: default package */
/* loaded from: classes.dex */
public class c8 {
    private c8(String str) {
    }

    public static c8 a(Class cls) {
        String simpleName = cls.getSimpleName();
        if (simpleName.length() > 23) {
            simpleName = simpleName.substring(0, 23);
        }
        return new c8(simpleName);
    }
}
