package com;

import arm.eh;
import arm.og;
import java.lang.reflect.Array;
import java.util.ArrayList;

/* compiled from: ۢۢۢۖۖۢۢۖۖۢۖۖۖۖۖۖۢۢۖۢۢۖۢۖۖۖۢۢۖۢ */
/* renamed from: com.hp */
/* loaded from: classes6.dex */
public final class C7605hp<E> extends eh<Object> {

    /* renamed from: c */
    public static final AbstractC2409ac f25356c = new C7604ho();

    /* renamed from: a */
    public final Class<E> f25357a;

    /* renamed from: b */
    public final eh<E> f25358b;

    public C7605hp(og ogVar, eh<E> ehVar, Class<E> cls) {
        this.f25358b = new C11466rt(ogVar, ehVar, cls);
        this.f25357a = cls;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Object m44350a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        fXVar.mo43595j();
        while (fXVar.mo43590q()) {
            arrayList.add(this.f25358b.m67779a(fXVar));
        }
        fXVar.mo43593n();
        int size = arrayList.size();
        Object newInstance = Array.newInstance((Class<?>) this.f25357a, size);
        for (int i = 0; i < size; i++) {
            Array.set(newInstance, i, arrayList.get(i));
        }
        return newInstance;
    }

    /* renamed from: a */
    public void m44349a(C7606hq hqVar, Object obj) {
        if (obj == null) {
            hqVar.mo43521o();
            return;
        }
        hqVar.mo43525k();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.f25358b.m67778a(hqVar, Array.get(obj, i));
        }
        hqVar.mo43523m();
    }
}
