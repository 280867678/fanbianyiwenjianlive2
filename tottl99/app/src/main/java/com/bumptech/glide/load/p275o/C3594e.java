package com.bumptech.glide.load.p275o;

import com.bumptech.glide.load.AbstractC3480d;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.p277b0.AbstractC3560a;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.e */
/* loaded from: classes.dex */
class C3594e<DataType> implements AbstractC3560a.AbstractC3562b {

    /* renamed from: a */
    private final AbstractC3480d<DataType> f14211a;

    /* renamed from: b */
    private final DataType f14212b;

    /* renamed from: c */
    private final C3524j f14213c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3594e(AbstractC3480d<DataType> abstractC3480d, DataType datatype, C3524j c3524j) {
        this.f14211a = abstractC3480d;
        this.f14212b = datatype;
        this.f14213c = c3524j;
    }

    @Override // com.bumptech.glide.load.p275o.p277b0.AbstractC3560a.AbstractC3562b
    /* renamed from: a */
    public boolean mo13080a(File file) {
        return this.f14211a.mo12838a(this.f14212b, file, this.f14213c);
    }
}
