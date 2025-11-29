package p044b.p045a;

import java.util.Collection;
import p044b.p047c.p049b.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.h */
/* loaded from: classes.dex */
public class Iterables extends Collections {
    /* renamed from: a */
    public static final <T> int m21647a(Iterable<? extends T> iterable, int i) {
        Intrinsics.m21617b(iterable, "$receiver");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
