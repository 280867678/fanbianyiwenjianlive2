package com.bumptech.glide.load.p281q.p282d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.AbstractC3526l;
import com.bumptech.glide.load.C3524j;
import com.bumptech.glide.load.p275o.AbstractC3640v;
import com.bumptech.glide.load.p275o.p276a0.AbstractC3541e;
import com.bumptech.glide.load.p281q.p284f.C3805e;

/* renamed from: com.bumptech.glide.load.q.d.y */
/* loaded from: classes.dex */
public class C3795y implements AbstractC3526l<Uri, Bitmap> {

    /* renamed from: a */
    private final C3805e f14622a;

    /* renamed from: b */
    private final AbstractC3541e f14623b;

    public C3795y(C3805e c3805e, AbstractC3541e abstractC3541e) {
        this.f14622a = c3805e;
        this.f14623b = abstractC3541e;
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: c */
    public AbstractC3640v<Bitmap> mo6925b(Uri uri, int i, int i2, C3524j c3524j) {
        AbstractC3640v<Drawable> mo6925b = this.f14622a.mo6925b(uri, i, i2, c3524j);
        if (mo6925b == null) {
            return null;
        }
        return C3781o.m16776a(this.f14623b, mo6925b.get(), i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC3526l
    /* renamed from: d */
    public boolean mo6924a(Uri uri, C3524j c3524j) {
        return "android.resource".equals(uri.getScheme());
    }
}
