package kotlin.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.h;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: Collections.kt */
/* loaded from: classes2.dex */
public class k extends j {
    public static <T> List<T> a() {
        return EmptyList.INSTANCE;
    }

    public static <T> List<T> b(T... tArr) {
        h.b(tArr, "elements");
        return tArr.length == 0 ? new ArrayList() : new ArrayList(new b(tArr, true));
    }

    public static <T> ArrayList<T> a(T... tArr) {
        h.b(tArr, "elements");
        return tArr.length == 0 ? new ArrayList<>() : new ArrayList<>(new b(tArr, true));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> List<T> b(List<? extends T> list) {
        List<T> a;
        List<T> a2;
        h.b(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size == 0) {
            a = a();
            return a;
        } else if (size != 1) {
            return list;
        } else {
            a2 = j.a(list.get(0));
            return a2;
        }
    }

    public static gu a(Collection<?> collection) {
        h.b(collection, "$this$indices");
        return new gu(0, collection.size() - 1);
    }

    public static final <T> int a(List<? extends T> list) {
        h.b(list, "$this$lastIndex");
        return list.size() - 1;
    }

    public static void b() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
