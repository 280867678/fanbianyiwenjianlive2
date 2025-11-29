package com.bumptech.glide.load.p285q.p286d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.AbstractC3617l;
import com.bumptech.glide.load.C3615j;
import com.bumptech.glide.load.p279o.AbstractC3731v;
import com.bumptech.glide.load.p279o.p280a0.AbstractC3632e;
import com.bumptech.glide.load.p285q.p288f.C3896e;

/* renamed from: com.bumptech.glide.load.q.d.y */
/* loaded from: classes.dex */
public class C3886y implements AbstractC3617l<Uri, Bitmap> {

    /* renamed from: a */
    private final C3896e f14801a;

    /* renamed from: b */
    private final AbstractC3632e f14802b;

    public C3886y(C3896e c3896e, AbstractC3632e abstractC3632e) {
        this.f14801a = c3896e;
        this.f14802b = abstractC3632e;
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: c */
    public AbstractC3731v<Bitmap> mo14253b(Uri uri, int i, int i2, C3615j c3615j) {
        AbstractC3731v<Drawable> mo14253b = this.f14801a.mo14253b(uri, i, i2, c3615j);
        if (mo14253b == null) {
            return null;
        }
        return C3872o.m14371a(this.f14802b, mo14253b.get(), i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC3617l
    /* renamed from: d */
    public boolean mo14254a(Uri uri, C3615j c3615j) {
        return "android.resource".equals(uri.getScheme());
    }
}
