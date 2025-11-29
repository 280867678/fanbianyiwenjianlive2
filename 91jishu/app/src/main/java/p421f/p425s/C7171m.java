package p421f.p425s;

import java.util.Collection;
import p421f.p435x.p437c.C7261l;

/* renamed from: f.s.m */
/* loaded from: classes2.dex */
public class C7171m extends C7170l {
    /* renamed from: p */
    public static <T> int m1971p(Iterable<? extends T> iterable, int i) {
        C7261l.m1863e(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
