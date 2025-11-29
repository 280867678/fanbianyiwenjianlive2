package p044b.p045a;

import java.util.Iterator;
import p044b.p047c.p048a.Functions;
import p044b.p047c.p049b.Intrinsics;
import p044b.p047c.p049b.Ref;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: b.a.j */
/* loaded from: classes.dex */
public class MutableCollections extends Iterators {
    /* renamed from: a */
    public static final <T> boolean m21646a(Iterable<? extends T> iterable, Functions<? super T, Boolean> aVar) {
        Intrinsics.m21617b(iterable, "$receiver");
        Intrinsics.m21617b(aVar, "predicate");
        return m21645a(iterable, aVar, false);
    }

    /* renamed from: a */
    private static final <T> boolean m21645a(Iterable<? extends T> iterable, Functions<? super T, Boolean> aVar, boolean z) {
        Ref.C0810a aVar2 = new Ref.C0810a();
        aVar2.f4366a = false;
        Iterator<? extends T> it2 = iterable.iterator();
        while (it2.hasNext()) {
            if (aVar.mo6853a((Object) it2.next()).booleanValue() == z) {
                it2.remove();
                aVar2.f4366a = true;
            }
        }
        return aVar2.f4366a;
    }
}
