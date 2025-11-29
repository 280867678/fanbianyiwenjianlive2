package p509g.p510f;

import java.util.Collections;
import java.util.Set;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.f.x */
/* loaded from: classes2.dex */
public class SetsJVM {
    /* renamed from: a */
    public static final <T> Set<T> m396a(T t) {
        Set<T> singleton = Collections.singleton(t);
        Intrinsics.m377a((Object) singleton, "java.util.Collections.singleton(element)");
        return singleton;
    }
}
