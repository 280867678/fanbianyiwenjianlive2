package p421f.p425s;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p421f.p435x.p437c.C7261l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.k */
/* loaded from: classes2.dex */
public class C7169k {
    /* renamed from: a */
    public static final <T> Object[] m1986a(T[] tArr, boolean z) {
        C7261l.m1863e(tArr, "$this$copyToArrayOfAny");
        if (!z || !C7261l.m1867a(tArr.getClass(), Object[].class)) {
            Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
            C7261l.m1864d(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
            return copyOf;
        }
        return tArr;
    }

    /* renamed from: b */
    public static <T> List<T> m1985b(T t) {
        List<T> singletonList = Collections.singletonList(t);
        C7261l.m1864d(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
