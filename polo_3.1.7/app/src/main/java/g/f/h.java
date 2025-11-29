package g.f;

import g.i.b.d;
import java.util.Collections;
import java.util.List;

/* compiled from: CollectionsJVM.kt */
/* loaded from: classes2.dex */
public class h {
    public static final <T> List<T> a(T t) {
        List<T> singletonList = Collections.singletonList(t);
        d.a((Object) singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
