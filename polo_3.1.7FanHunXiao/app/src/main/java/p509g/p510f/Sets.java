package p509g.p510f;

import java.util.Set;
import kotlin.collections.EmptySet;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.f.y */
/* loaded from: classes2.dex */
public class Sets extends SetsJVM {
    /* renamed from: a */
    public static final <T> Set<T> m395a() {
        return EmptySet.INSTANCE;
    }

    /* renamed from: a */
    public static final <T> Set<T> m394a(T... tArr) {
        Intrinsics.m373b(tArr, "elements");
        return tArr.length > 0 ? _Arrays.m416c(tArr) : m395a();
    }
}
