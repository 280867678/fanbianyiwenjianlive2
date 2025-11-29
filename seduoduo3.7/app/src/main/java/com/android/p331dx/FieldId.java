package com.android.p331dx;

import com.android.p331dx.rop.cst.CstFieldRef;
import com.android.p331dx.rop.cst.CstNat;
import com.android.p331dx.rop.cst.CstString;

/* renamed from: com.android.dx.FieldId */
/* loaded from: classes.dex */
public final class FieldId<D, V> {

    /* renamed from: a */
    public final TypeId<D> f9229a;

    /* renamed from: b */
    public final TypeId<V> f9230b;

    /* renamed from: c */
    public final String f9231c;

    /* renamed from: d */
    public final CstNat f9232d;

    /* renamed from: e */
    public final CstFieldRef f9233e;

    public FieldId(TypeId<D> typeId, TypeId<V> typeId2, String str) {
        if (typeId == null || typeId2 == null || str == null) {
            throw new NullPointerException();
        }
        this.f9229a = typeId;
        this.f9230b = typeId2;
        this.f9231c = str;
        this.f9232d = new CstNat(new CstString(str), new CstString(typeId2.f9263m));
        this.f9233e = new CstFieldRef(typeId.f9265o, this.f9232d);
    }

    public boolean equals(Object obj) {
        if (obj instanceof FieldId) {
            FieldId fieldId = (FieldId) obj;
            if (fieldId.f9229a.equals(this.f9229a) && fieldId.f9231c.equals(this.f9231c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return this.f9229a.hashCode() + (this.f9231c.hashCode() * 37);
    }

    public String toString() {
        return this.f9229a + "." + this.f9231c;
    }
}
