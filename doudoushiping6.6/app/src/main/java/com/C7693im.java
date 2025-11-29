package com;

import arm.di;
import arm.eh;
import arm.og;
import java.lang.reflect.Type;
import java.util.Collection;

/* compiled from: ۢۢۖۖۢۖۢۢۢۖۢۖۖۖۖۖۖۖۢۢۢۖۢۖۖۖۢۖۢۖ */
/* renamed from: com.im */
/* loaded from: classes6.dex */
public final class C7693im<E> extends eh<Collection<E>> {

    /* renamed from: a */
    public final eh<E> f25618a;

    /* renamed from: b */
    public final di<? extends Collection<E>> f25619b;

    public C7693im(og ogVar, Type type, eh<E> ehVar, di<? extends Collection<E>> diVar) {
        this.f25618a = new C11466rt(ogVar, ehVar, type);
        this.f25619b = diVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public Object m44068a(C4682fX fXVar) {
        if (fXVar.mo43601A() == EnumC5175gF.NULL) {
            fXVar.mo43583x();
            return null;
        }
        Collection collection = (Collection) this.f25619b.m57201a();
        fXVar.mo43595j();
        while (fXVar.mo43590q()) {
            collection.add(this.f25618a.m67779a(fXVar));
        }
        fXVar.mo43593n();
        return collection;
    }

    /* renamed from: a */
    public void m44067a(C7606hq hqVar, Object obj) {
        Collection<E> collection = (Collection) obj;
        if (collection == null) {
            hqVar.mo43521o();
            return;
        }
        hqVar.mo43525k();
        for (E e : collection) {
            this.f25618a.m67778a(hqVar, e);
        }
        hqVar.mo43523m();
    }
}
