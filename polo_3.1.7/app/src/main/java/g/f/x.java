package g.f;

import g.i.b.d;
import java.util.Collections;
import java.util.Set;

/* compiled from: SetsJVM.kt */
/* loaded from: classes2.dex */
public class x {
    public static final <T> Set<T> a(T t) {
        Set<T> singleton = Collections.singleton(t);
        d.a((Object) singleton, "java.util.Collections.singleton(element)");
        return singleton;
    }
}
