package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.util.MutabilityException;

/* renamed from: com.android.dx.cf.attrib.AttInnerClasses */
/* loaded from: classes.dex */
public final class AttInnerClasses extends BaseAttribute {

    /* renamed from: b */
    public final InnerClassList f9284b;

    public AttInnerClasses(InnerClassList innerClassList) {
        super("InnerClasses");
        try {
            if (!innerClassList.m33275h()) {
                this.f9284b = innerClassList;
                return;
            }
            throw new MutabilityException("innerClasses.isMutable()");
        } catch (NullPointerException unused) {
            throw new NullPointerException("innerClasses == null");
        }
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return (this.f9284b.size() * 8) + 8;
    }

    /* renamed from: b */
    public InnerClassList m35032b() {
        return this.f9284b;
    }
}
