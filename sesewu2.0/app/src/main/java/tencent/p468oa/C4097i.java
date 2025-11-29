package tencent.p468oa;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;
import tencent.p685va.JsonReader;
import tencent.p685va.JsonWriter;

/* compiled from: Gson.java */
/* renamed from: tencent.oa.i */
/* loaded from: classes.dex */
public class C4097i extends AbstractC4102z<AtomicLongArray> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC4102z f16345a;

    public C4097i(AbstractC4102z zVar) {
        this.f16345a = zVar;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: a */
    public AtomicLongArray mo3803a(JsonReader aVar) {
        ArrayList arrayList = new ArrayList();
        aVar.mo2273b();
        while (aVar.mo2272d0()) {
            arrayList.add(Long.valueOf(((Number) this.f16345a.mo3803a(aVar)).longValue()));
        }
        aVar.mo2277S();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    @Override // tencent.p468oa.AbstractC4102z
    /* renamed from: b */
    public void mo3802b(JsonWriter cVar, AtomicLongArray atomicLongArray) {
        AtomicLongArray atomicLongArray2 = atomicLongArray;
        cVar.mo2240q();
        int length = atomicLongArray2.length();
        for (int i = 0; i < length; i++) {
            this.f16345a.mo3802b(cVar, Long.valueOf(atomicLongArray2.get(i)));
        }
        cVar.mo2252S();
    }
}
