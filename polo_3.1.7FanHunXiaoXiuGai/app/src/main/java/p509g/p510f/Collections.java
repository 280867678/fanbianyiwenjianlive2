package p509g.p510f;

import java.util.List;
import kotlin.collections.EmptyList;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.f.i */
/* loaded from: classes2.dex */
public class Collections extends CollectionsJVM {
    /* renamed from: a */
    public static final <T> List<T> m413a() {
        return EmptyList.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final <T> List<T> m410b(List<? extends T> list) {
        Intrinsics.m373b(list, "$this$optimizeReadOnlyList");
        int size = list.size();
        if (size != 0) {
            return size != 1 ? list : CollectionsJVM.m414a(list.get(0));
        }
        return m413a();
    }

    /* renamed from: a */
    public static final <T> int m412a(List<? extends T> list) {
        Intrinsics.m373b(list, "$this$lastIndex");
        return list.size() - 1;
    }

    /* renamed from: b */
    public static final void m411b() {
        throw new ArithmeticException("Index overflow has happened.");
    }
}
