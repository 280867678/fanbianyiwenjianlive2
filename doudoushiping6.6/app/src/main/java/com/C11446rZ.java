package com;

import arm.eh;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerArray;

/* compiled from: ۢۖۢۖۢۢۢۢۖۢۢۢۖۖۢۖۢۢۢۖۖۖۖۢۖۖۖۖۖۖ */
/* renamed from: com.rZ */
/* loaded from: classes6.dex */
public class C11446rZ extends eh<AtomicIntegerArray> {
    /* renamed from: a */
    public Object m33538a(C4682fX fXVar) {
        ArrayList arrayList = new ArrayList();
        fXVar.mo43595j();
        while (fXVar.mo43590q()) {
            try {
                arrayList.add(Integer.valueOf(fXVar.mo43586u()));
            } catch (NumberFormatException e) {
                throw new C2403aW(e);
            }
        }
        fXVar.mo43593n();
        int size = arrayList.size();
        AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
        for (int i = 0; i < size; i++) {
            atomicIntegerArray.set(i, ((Integer) arrayList.get(i)).intValue());
        }
        return atomicIntegerArray;
    }

    /* renamed from: a */
    public void m33537a(C7606hq hqVar, Object obj) {
        AtomicIntegerArray atomicIntegerArray = (AtomicIntegerArray) obj;
        hqVar.mo43525k();
        int length = atomicIntegerArray.length();
        for (int i = 0; i < length; i++) {
            hqVar.mo43526e(atomicIntegerArray.get(i));
        }
        hqVar.mo43523m();
    }
}
