package p044b.p045a;

import java.util.List;
import p044b.p047c.p049b.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.d */
/* loaded from: classes.dex */
public class _Arrays extends Arrays {
    /* renamed from: a */
    public static final <T> List<T> m21654a(T[] tArr) {
        Intrinsics.m21617b(tArr, "$receiver");
        List<T> a = ArraysUtilJVM.m21653a(tArr);
        Intrinsics.m21621a((Object) a, "ArraysUtilJVM.asList(this)");
        return a;
    }
}
