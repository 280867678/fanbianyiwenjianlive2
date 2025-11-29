package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.AttExceptions */
/* loaded from: classes.dex */
public final class AttExceptions extends BaseAttribute {

    /* renamed from: b */
    public final TypeList f9283b;

    public AttExceptions(TypeList typeList) {
        super("Exceptions");
        try {
            if (!typeList.mo33704h()) {
                this.f9283b = typeList;
                return;
            }
            throw new MutabilityException("exceptions.isMutable()");
        } catch (NullPointerException unused) {
            throw new NullPointerException("exceptions == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return (this.f9283b.size() * 2) + 8;
    }

    /* renamed from: b */
    public TypeList m35033b() {
        return this.f9283b;
    }
}
