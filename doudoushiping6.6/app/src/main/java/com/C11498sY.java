package com;

import arm.eh;
import arm.fg;
import arm.gj;
import arm.og;
import com.tencent.tinker.android.p396dx.instruction.Opcodes;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* compiled from: ۖۖۢۖۢۖۢۖۢۖۖۢۢۢۢۢۢۢۖۖۢۖۖۖۖۖۢۢۖۖ */
/* renamed from: com.sY */
/* loaded from: classes6.dex */
public final class C11498sY implements AbstractC2409ac, Cloneable {

    /* renamed from: f */
    public static final C11498sY f39336f = new C11498sY();

    /* renamed from: a */
    public double f39337a = -1.0d;

    /* renamed from: b */
    public int f39338b = Opcodes.FLOAT_TO_LONG;

    /* renamed from: c */
    public boolean f39339c = true;

    /* renamed from: d */
    public List<fg> f39340d = Collections.emptyList();

    /* renamed from: e */
    public List<fg> f39341e = Collections.emptyList();

    @Override // com.AbstractC2409ac
    /* renamed from: a */
    public <T> eh<T> mo31479a(og ogVar, gj<T> gjVar) {
        Class<? super T> cls = gjVar.f15153a;
        boolean a = m33429a(cls);
        boolean z = a || m33428a((Class<?>) cls, true);
        boolean z2 = a || m33428a((Class<?>) cls, false);
        if (z || z2) {
            return new C11497sX(this, z2, z, ogVar, gjVar);
        }
        return null;
    }

    /* renamed from: a */
    public final boolean m33429a(Class<?> cls) {
        if (this.f39337a == -1.0d || m33430a((AbstractC5174gE) cls.getAnnotation(AbstractC5174gE.class), (AbstractC7603hn) cls.getAnnotation(AbstractC7603hn.class))) {
            return (!this.f39339c && m33426c(cls)) || m33427b(cls);
        }
        return true;
    }

    /* renamed from: a */
    public final boolean m33428a(Class<?> cls, boolean z) {
        Iterator<fg> it2 = (z ? this.f39340d : this.f39341e).iterator();
        while (it2.hasNext()) {
            if (((AbstractC4604ev) it2.next()).m55341a(cls)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: b */
    public final boolean m33427b(Class<?> cls) {
        return !Enum.class.isAssignableFrom(cls) && (cls.isAnonymousClass() || cls.isLocalClass());
    }

    /* renamed from: c */
    public final boolean m33426c(Class<?> cls) {
        if (cls.isMemberClass()) {
            if (!((cls.getModifiers() & 8) != 0)) {
                return true;
            }
        }
        return false;
    }

    public Object clone() {
        try {
            return (C11498sY) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    /* renamed from: a */
    public final boolean m33430a(AbstractC5174gE gEVar, AbstractC7603hn hnVar) {
        if (!(gEVar == null || gEVar.value() <= this.f39337a)) {
            return false;
        }
        return hnVar == null || (hnVar.value() > this.f39337a ? 1 : (hnVar.value() == this.f39337a ? 0 : -1)) > 0;
    }
}
