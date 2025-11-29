package p426f.p430s;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.k */
/* loaded from: classes2.dex */
public class C7511k {
    /* renamed from: a */
    public static final <T> Object[] m2106a(T[] tArr, boolean z) {
        C7603l.m1980e(tArr, "$this$copyToArrayOfAny");
        if (!z || !C7603l.m1984a(tArr.getClass(), Object[].class)) {
            Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
            C7603l.m1981d(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
            return copyOf;
        }
        return tArr;
    }

    /* renamed from: b */
    public static <T> List<T> m2105b(T t) {
        List<T> singletonList = Collections.singletonList(t);
        C7603l.m1981d(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
