package p509g.p510f;

import java.util.Collections;
import java.util.List;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.f.h */
/* loaded from: classes2.dex */
public class CollectionsJVM {
    /* renamed from: a */
    public static final <T> List<T> m414a(T t) {
        List<T> singletonList = Collections.singletonList(t);
        Intrinsics.m377a((Object) singletonList, "java.util.Collections.singletonList(element)");
        return singletonList;
    }
}
