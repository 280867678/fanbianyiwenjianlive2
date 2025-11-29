package p063c.p118i.p182b.p183a;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.a.f */
/* loaded from: classes.dex */
public final class C2644f extends AbstractC2642d {
    /* renamed from: a */
    public static boolean m16396a(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: b */
    public static int m16395b(@NullableDecl Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
