package g.f;

import g.i.b.d;
import java.util.Collection;

/* compiled from: Iterables.kt */
/* loaded from: classes2.dex */
public class j extends i {
    public static final <T> int a(Iterable<? extends T> iterable, int i2) {
        d.b(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i2;
    }
}
