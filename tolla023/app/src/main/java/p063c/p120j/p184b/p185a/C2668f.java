package p063c.p120j.p184b.p185a;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.j.b.a.f */
/* loaded from: classes.dex */
public final class C2668f extends AbstractC2666d {
    /* renamed from: a */
    public static boolean m17403a(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: b */
    public static int m17402b(@NullableDecl Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
