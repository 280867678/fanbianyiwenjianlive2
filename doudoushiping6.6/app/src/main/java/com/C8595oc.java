package com;

import arm.fg;
import java.lang.reflect.Field;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۖۢۖۖۢۢۖۢۖۢۖۢۢۖۢۖۢۢۖۢۢۖۢۖۖۢۖۢۢۢ */
/* renamed from: com.oc */
/* loaded from: classes6.dex */
public final class C8595oc implements AbstractC2409ac {

    /* renamed from: a */
    public final C8087mD f27694a;

    /* renamed from: b */
    public final AbstractC4671fM f27695b;

    /* renamed from: c */
    public final C11498sY f27696c;

    /* renamed from: d */
    public final C7714jG f27697d;

    /* renamed from: e */
    public final AbstractC3959cZ f27698e = AbstractC3959cZ.f11637a;

    public C8595oc(C8087mD mDVar, AbstractC4671fM fMVar, C11498sY sYVar, C7714jG jGVar) {
        this.f27694a = mDVar;
        this.f27695b = fMVar;
        this.f27696c = sYVar;
        this.f27697d = jGVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x019e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0184 A[SYNTHETIC] */
    @Override // com.AbstractC2409ac
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public <T> arm.eh<T> mo31479a(arm.og r35, arm.gj<T> r36) {
        /*
            Method dump skipped, instructions count: 489
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.C8595oc.mo31479a(com.kZ, com.fl):com.aY");
    }

    /* renamed from: a */
    public boolean m42085a(Field field, boolean z) {
        boolean z2;
        C11498sY sYVar = this.f27696c;
        Class<?> type = field.getType();
        if (!(sYVar.m33429a(type) || sYVar.m33428a(type, z))) {
            if ((sYVar.f39338b & field.getModifiers()) != 0 || ((sYVar.f39337a != -1.0d && !sYVar.m33430a((AbstractC5174gE) field.getAnnotation(AbstractC5174gE.class), (AbstractC7603hn) field.getAnnotation(AbstractC7603hn.class))) || field.isSynthetic() || ((!sYVar.f39339c && sYVar.m33426c(field.getType())) || sYVar.m33427b(field.getType())))) {
                z2 = true;
                break;
            }
            List<fg> list = z ? sYVar.f39340d : sYVar.f39341e;
            if (!list.isEmpty()) {
                C5135fi fiVar = new C5135fi(field);
                Iterator<fg> it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((AbstractC4604ev) it2.next()).m55342a(fiVar)) {
                        z2 = true;
                        break;
                    }
                }
            }
            z2 = false;
            if (!z2) {
                return true;
            }
        }
        return false;
    }
}
