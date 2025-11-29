package com.android.p331dx.p332cf.attrib;

import com.android.p331dx.p332cf.code.BootstrapMethodsList;

/* renamed from: com.android.dx.cf.attrib.AttBootstrapMethods */
/* loaded from: classes.dex */
public class AttBootstrapMethods extends BaseAttribute {

    /* renamed from: b */
    public final BootstrapMethodsList f9273b;

    /* renamed from: c */
    public final int f9274c;

    public AttBootstrapMethods(BootstrapMethodsList bootstrapMethodsList) {
        super("BootstrapMethods");
        this.f9273b = bootstrapMethodsList;
        int size = (bootstrapMethodsList.size() * 4) + 8;
        for (int i = 0; i < bootstrapMethodsList.size(); i++) {
            size += bootstrapMethodsList.get(i).m34993a().size() * 2;
        }
        this.f9274c = size;
    }

    @Override // com.android.p331dx.p332cf.iface.Attribute
    /* renamed from: a */
    public int mo34655a() {
        return this.f9274c;
    }

    /* renamed from: b */
    public BootstrapMethodsList m35042b() {
        return this.f9273b;
    }
}
