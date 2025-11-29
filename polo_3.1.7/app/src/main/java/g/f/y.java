package g.f;

import g.i.b.d;
import java.util.Set;
import kotlin.collections.EmptySet;

/* compiled from: Sets.kt */
/* loaded from: classes2.dex */
public class y extends x {
    public static final <T> Set<T> a() {
        return EmptySet.INSTANCE;
    }

    public static final <T> Set<T> a(T... tArr) {
        d.b(tArr, "elements");
        return tArr.length > 0 ? e.c(tArr) : a();
    }
}
