package p509g.p510f;

import java.util.Collection;
import p509g.p514i.p516b.Intrinsics;

/* renamed from: g.f.j */
/* loaded from: classes2.dex */
public class Iterables extends Collections {
    /* renamed from: a */
    public static final <T> int m409a(Iterable<? extends T> iterable, int i) {
        Intrinsics.m373b(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
