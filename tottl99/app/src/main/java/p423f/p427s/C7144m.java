package p423f.p427s;

import java.util.Collection;
import p423f.p437x.p439c.C7234l;

/* renamed from: f.s.m */
/* loaded from: classes2.dex */
public class C7144m extends C7143l {
    /* renamed from: p */
    public static <T> int m30495p(Iterable<? extends T> iterable, int i) {
        C7234l.m30617e(iterable, "$this$collectionSizeOrDefault");
        return iterable instanceof Collection ? ((Collection) iterable).size() : i;
    }
}
