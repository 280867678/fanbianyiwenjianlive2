package p426f.p430s;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import p426f.p440x.p442c.C7603l;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: f.s.p */
/* loaded from: classes2.dex */
public class C7516p extends C7515o {
    /* renamed from: r */
    public static <T extends Comparable<? super T>> void m2089r(List<T> list) {
        C7603l.m1980e(list, "$this$sort");
        if (list.size() > 1) {
            Collections.sort(list);
        }
    }

    /* renamed from: s */
    public static <T> void m2088s(List<T> list, Comparator<? super T> comparator) {
        C7603l.m1980e(list, "$this$sortWith");
        C7603l.m1980e(comparator, "comparator");
        if (list.size() > 1) {
            Collections.sort(list, comparator);
        }
    }
}
