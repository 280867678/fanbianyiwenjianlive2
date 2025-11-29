package b.b.b;

import b.b.b.y.a;
import b.b.b.y.c;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* loaded from: classes.dex */
public final class h extends t<AtomicLongArray> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t f2419a;

    public h(t tVar) {
        this.f2419a = tVar;
    }

    @Override // b.b.b.t
    public AtomicLongArray a(a aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.y();
        while (aVar.H()) {
            arrayList.add(Long.valueOf(((Number) this.f2419a.a(aVar)).longValue()));
        }
        aVar.C();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    @Override // b.b.b.t
    public void b(c cVar, AtomicLongArray atomicLongArray) {
        AtomicLongArray atomicLongArray2 = atomicLongArray;
        cVar.z();
        int length = atomicLongArray2.length();
        for (int i = 0; i < length; i++) {
            this.f2419a.b(cVar, Long.valueOf(atomicLongArray2.get(i)));
        }
        cVar.C();
    }
}
