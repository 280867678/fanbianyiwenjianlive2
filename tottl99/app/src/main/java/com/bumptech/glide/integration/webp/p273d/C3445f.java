package com.bumptech.glide.integration.webp.p273d;

import android.graphics.Bitmap;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3536b;
import java.io.InputStream;

/* renamed from: com.bumptech.glide.integration.webp.d.f */
/* loaded from: classes.dex */
public class C3445f implements AbstractC3526l<InputStream, Bitmap> {

    /* renamed from: a */
    private final C3450j f13912a;

    /* renamed from: b */
    private final AbstractC3536b f13913b;

    public C3445f(C3450j c3450j, AbstractC3536b abstractC3536b) {
        this.f13912a = c3450j;
        this.f13913b = abstractC3536b;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(InputStream inputStream, int i, int i2, C3524j c3524j) {
        return this.f13912a.mo12809d(inputStream, i, i2, c3524j);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(InputStream inputStream, C3524j c3524j) {
        return this.f13912a.mo12811l(inputStream, c3524j);
    }
}
