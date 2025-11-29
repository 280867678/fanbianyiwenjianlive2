package g.f;

import g.i.b.d;
import java.util.List;
import kotlin.collections.EmptyList;

/* compiled from: Collections.kt */
/* loaded from: classes2.dex */
public class i extends h {
    public static final <T> List<T> a() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> b(List<? extends T> list) {
        d.b(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : h.a(list.get(0));
        }
        return a();
    }

    public static final <T> int a(List<? extends T> list) {
        d.b(list, "$this$lastIndex");
        return list.size() - 1;
    }

    public static final void b() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
