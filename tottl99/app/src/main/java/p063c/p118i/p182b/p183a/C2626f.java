package p063c.p118i.p182b.p183a;

import java.util.Arrays;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

/* renamed from: c.i.b.a.f */
/* loaded from: classes.dex */
public final class C2626f extends AbstractC2624d {
    /* renamed from: a */
    public static boolean m13052a(@NullableDecl Object obj, @NullableDecl Object obj2) {
        return obj == obj2 || (obj != null && obj.equals(obj2));
    }

    /* renamed from: b */
    public static int m13053b(@NullableDecl Object... objArr) {
        return Arrays.hashCode(objArr);
    }
}
