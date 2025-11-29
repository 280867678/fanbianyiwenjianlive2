package e.x.a.b;

/* loaded from: classes2.dex */
public final class d {
    public static String a(b bVar) {
        if (bVar == null) {
            return null;
        }
        try {
            return new String(bVar.a(), "UTF-8");
        } catch (Exception unused) {
            return null;
        }
    }
}
