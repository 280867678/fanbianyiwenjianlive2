package com.bumptech.glide.load.p279o;

import com.bumptech.glide.load.AbstractC3571d;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.p281b0.AbstractC3651a;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.e */
/* loaded from: classes.dex */
class C3685e<DataType> implements AbstractC3651a.AbstractC3653b {

    /* renamed from: a */
    private final AbstractC3571d<DataType> f14390a;

    /* renamed from: b */
    private final DataType f14391b;

    /* renamed from: c */
    private final C3615j f14392c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3685e(AbstractC3571d<DataType> abstractC3571d, DataType datatype, C3615j c3615j) {
        this.f14390a = abstractC3571d;
        this.f14391b = datatype;
        this.f14392c = c3615j;
    }

    @Override // com.bumptech.glide.load.p279o.p281b0.AbstractC3651a.AbstractC3653b
    /* renamed from: a */
    public boolean mo14703a(File file) {
        return this.f14390a.mo14284a(this.f14391b, file, this.f14392c);
    }
}
