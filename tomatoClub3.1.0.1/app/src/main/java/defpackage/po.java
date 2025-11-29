package defpackage;

/* renamed from: po  reason: default package */
/* loaded from: classes2.dex */
public final class po {
    public static String a(no noVar) {
        if (noVar == null) {
            return null;
        }
        try {
            return new String(noVar.a(), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }
}
