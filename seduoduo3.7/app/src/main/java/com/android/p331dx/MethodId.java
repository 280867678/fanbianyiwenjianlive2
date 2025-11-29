package com.android.p331dx;

import com.android.p331dx.rop.cst.CstMethodRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;
import com.android.p331dx.rop.type.Prototype;

/* renamed from: com.android.dx.MethodId */
/* loaded from: classes.dex */
public final class MethodId<D, R> {

    /* renamed from: a */
    public final TypeId<D> f9245a;

    /* renamed from: b */
    public final TypeId<R> f9246b;

    /* renamed from: c */
    public final String f9247c;

    /* renamed from: d */
    public final TypeList f9248d;

    /* renamed from: e */
    public final CstNat f9249e;

    /* renamed from: f */
    public final CstMethodRef f9250f;

    public MethodId(TypeId<D> typeId, TypeId<R> typeId2, String str, TypeList typeList) {
        if (typeId == null || typeId2 == null || str == null || typeList == null) {
            throw new NullPointerException();
        }
        this.f9245a = typeId;
        this.f9246b = typeId2;
        this.f9247c = str;
        this.f9248d = typeList;
        this.f9249e = new CstNat(new CstString(str), new CstString(m35051a(false)));
        this.f9250f = new CstMethodRef(typeId.f9265o, this.f9249e);
    }

    /* renamed from: a */
    public boolean m35052a() {
        return this.f9247c.equals("<init>");
    }

    /* renamed from: b */
    public boolean m35050b() {
        return this.f9247c.equals("<clinit>");
    }

    public boolean equals(Object obj) {
        if (obj instanceof MethodId) {
            MethodId methodId = (MethodId) obj;
            if (methodId.f9245a.equals(this.f9245a) && methodId.f9247c.equals(this.f9247c) && methodId.f9248d.equals(this.f9248d) && methodId.f9246b.equals(this.f9246b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((((527 + this.f9245a.hashCode()) * 31) + this.f9247c.hashCode()) * 31) + this.f9248d.hashCode()) * 31) + this.f9246b.hashCode();
    }

    public String toString() {
        return this.f9245a + "." + this.f9247c + "(" + this.f9248d + ")";
    }

    /* renamed from: a */
    public String m35051a(boolean z) {
        StringBuilder sb = new StringBuilder();
        sb.append("(");
        if (z) {
            sb.append(this.f9245a.f9263m);
        }
        for (TypeId<?> typeId : this.f9248d.f9266a) {
            sb.append(typeId.f9263m);
        }
        sb.append(")");
        sb.append(this.f9246b.f9263m);
        return sb.toString();
    }

    /* renamed from: b */
    public Prototype m35049b(boolean z) {
        return Prototype.m33746b(m35051a(z));
    }
}
