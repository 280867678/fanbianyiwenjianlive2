package com.bumptech.glide.load.p274o;

import com.bumptech.glide.load.AbstractC3498d;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.p276b0.AbstractC3578a;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.e */
/* loaded from: classes.dex */
class C3612e<DataType> implements AbstractC3578a.AbstractC3580b {

    /* renamed from: a */
    private final AbstractC3498d<DataType> f14217a;

    /* renamed from: b */
    private final DataType f14218b;

    /* renamed from: c */
    private final C3542j f14219c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C3612e(AbstractC3498d<DataType> abstractC3498d, DataType datatype, C3542j c3542j) {
        this.f14217a = abstractC3498d;
        this.f14218b = datatype;
        this.f14219c = c3542j;
    }

    @Override // com.bumptech.glide.load.p274o.p276b0.AbstractC3578a.AbstractC3580b
    /* renamed from: a */
    public boolean mo13792a(File file) {
        return this.f14217a.mo13373a(this.f14218b, file, this.f14219c);
    }
}
