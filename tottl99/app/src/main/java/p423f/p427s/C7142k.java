package p423f.p427s;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import p423f.p437x.p439c.C7234l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.k */
/* loaded from: classes2.dex */
public class C7142k {
    /* renamed from: a */
    public static final <T> Object[] m30480a(T[] tArr, boolean z) {
        C7234l.m30617e(tArr, "$this$copyToArrayOfAny");
        if (!z || !C7234l.m30613a(tArr.getClass(), Object[].class)) {
            Object[] copyOf = Arrays.copyOf(tArr, tArr.length, Object[].class);
            C7234l.m30616d(copyOf, "java.util.Arrays.copyOf(… Array<Any?>::class.java)");
            return copyOf;
        }
        return tArr;
    }

    /* renamed from: b */
    public static <T> List<T> m30481b(T t) {
        List<T> singletonList = Collections.singletonList(t);
        C7234l.m30616d(singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
