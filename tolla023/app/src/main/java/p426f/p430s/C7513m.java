package p426f.p430s;

import java.util.Collection;
import p426f.p440x.p442c.C7603l;

/* renamed from: f.s.m */
/* loaded from: classes2.dex */
public class C7513m extends C7512l {
    /* renamed from: q */
    public static <T> int m2090q(Iterable<? extends T> iterable, int i) {
        C7603l.m1980e(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
