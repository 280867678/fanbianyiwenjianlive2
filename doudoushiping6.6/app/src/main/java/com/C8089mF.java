package com;

import arm.eh;
import java.util.ArrayList;

/* compiled from: ۖۢۢۖۢۖۢۖۢۢۢۢۖۖۖۢۖۖۖۖۖۢۖۖۖۖۖۢۢۢ */
/* renamed from: com.mF */
/* loaded from: classes6.dex */
public final class C8089mF extends eh<Object> {

    /* renamed from: b */
    public static final AbstractC2409ac f26302b = new C8088mE();

    /* renamed from: a */
    public final C8003kZ f26303a;

    public C8089mF(C8003kZ kZVar) {
        this.f26303a = kZVar;
    }

    /* renamed from: a */
    public Object m43468a(C4682fX fXVar) {
        int ordinal = fXVar.mo43601A().ordinal();
        if (ordinal == 0) {
            ArrayList arrayList = new ArrayList();
            fXVar.mo43595j();
            while (fXVar.mo43590q()) {
                arrayList.add(m43468a(fXVar));
            }
            fXVar.mo43593n();
            return arrayList;
        } else if (ordinal == 2) {
            C3963cd cdVar = new C3963cd();
            fXVar.mo43594k();
            while (fXVar.mo43590q()) {
                cdVar.put(fXVar.mo43584w(), m43468a(fXVar));
            }
            fXVar.mo43592o();
            return cdVar;
        } else if (ordinal == 5) {
            return fXVar.mo43582y();
        } else {
            if (ordinal == 6) {
                return Double.valueOf(fXVar.mo43587t());
            }
            if (ordinal == 7) {
                return Boolean.valueOf(fXVar.mo43588s());
            }
            if (ordinal == 8) {
                fXVar.mo43583x();
                return null;
            }
            throw new IllegalStateException();
        }
    }

    /* renamed from: a */
    public void m43467a(C7606hq hqVar, Object obj) {
        if (obj == null) {
            hqVar.mo43521o();
            return;
        }
        C8003kZ kZVar = this.f26303a;
        Class<?> cls = obj.getClass();
        if (kZVar != null) {
            AbstractC2405aY a = kZVar.m43625a(new C5138fl(cls));
            if (a instanceof C8089mF) {
                hqVar.mo43524l();
                hqVar.mo43522n();
                return;
            }
            a.m67778a(hqVar, obj);
            return;
        }
        throw null;
    }
}
