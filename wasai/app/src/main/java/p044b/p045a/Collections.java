package p044b.p045a;

import java.util.List;
import p044b.p047c.p049b.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.g */
/* loaded from: classes.dex */
public class Collections {
    /* renamed from: a */
    public static final <T> List<T> m21652a() {
        return C0807n.f4362a;
    }

    /* renamed from: a */
    public static final <T> List<T> m21649a(T... tArr) {
        Intrinsics.m21617b(tArr, "elements");
        return tArr.length > 0 ? C0804a.m21654a(tArr) : C0805f.m21652a();
    }

    /* renamed from: a */
    public static final <T> List<T> m21651a(T t) {
        List<T> singletonList = java.util.Collections.singletonList(t);
        Intrinsics.m21621a((Object) singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }

    /* renamed from: a */
    public static final <T> int m21650a(List<? extends T> list) {
        Intrinsics.m21617b(list, "$receiver");
        return list.size() - 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static final <T> List<T> m21648b(List<? extends T> list) {
        Intrinsics.m21617b(list, "$receiver");
        switch (list.size()) {
            case 0:
                return C0805f.m21652a();
            case 1:
                return C0805f.m21651a(list.get(0));
            default:
                return list;
        }
    }
}
