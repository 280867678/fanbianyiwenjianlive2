package com;

import arm.eh;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicLongArray;

/* compiled from: ۢۖۖۖۢۖۖۢۢۖۢۢۢۢۖۖۖۢۢۢۖۢۢۢۢۢۢۖۢۖ */
/* renamed from: com.ks */
/* loaded from: classes6.dex */
public class C8022ks extends eh<AtomicLongArray> {

    /* renamed from: a */
    public final /* synthetic */ AbstractC2405aY f26158a;

    public C8022ks(AbstractC2405aY aYVar) {
        this.f26158a = aYVar;
    }

    /* renamed from: a */
    public Object m43604a(C4682fX fXVar) {
        ArrayList arrayList = new ArrayList();
        fXVar.mo43595j();
        while (fXVar.mo43590q()) {
            arrayList.add(Long.valueOf(((Number) this.f26158a.m67779a(fXVar)).longValue()));
        }
        fXVar.mo43593n();
        int size = arrayList.size();
        AtomicLongArray atomicLongArray = new AtomicLongArray(size);
        for (int i = 0; i < size; i++) {
            atomicLongArray.set(i, ((Long) arrayList.get(i)).longValue());
        }
        return atomicLongArray;
    }

    /* renamed from: a */
    public void m43603a(C7606hq hqVar, Object obj) {
        AtomicLongArray atomicLongArray = (AtomicLongArray) obj;
        hqVar.mo43525k();
        int length = atomicLongArray.length();
        for (int i = 0; i < length; i++) {
            this.f26158a.m67778a(hqVar, Long.valueOf(atomicLongArray.get(i)));
        }
        hqVar.mo43523m();
    }
}
