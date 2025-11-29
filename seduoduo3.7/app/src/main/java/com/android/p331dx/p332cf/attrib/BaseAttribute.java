package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.p332cf.iface.Attribute;

/* renamed from: com.android.dx.cf.attrib.BaseAttribute */
/* loaded from: classes.dex */
public abstract class BaseAttribute implements Attribute {

    /* renamed from: a */
    public final String f9291a;

    public BaseAttribute(String str) {
        if (str != null) {
            this.f9291a = str;
            return;
        }
        throw new NullPointerException("name == null");
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    public String getName() {
        return this.f9291a;
    }
}
