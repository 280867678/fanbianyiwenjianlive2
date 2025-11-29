package com.bumptech.glide.load.p280q.p281d;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.AbstractC3544l;
import com.bumptech.glide.load.C3542j;
import com.bumptech.glide.load.p274o.AbstractC3658v;
import com.bumptech.glide.load.p274o.p275a0.AbstractC3559e;
import com.bumptech.glide.load.p280q.p283f.C3823e;

/* renamed from: com.bumptech.glide.load.q.d.y */
/* loaded from: classes.dex */
public class C3813y implements AbstractC3544l<Uri, Bitmap> {

    /* renamed from: a */
    private final C3823e f14628a;

    /* renamed from: b */
    private final AbstractC3559e f14629b;

    public C3813y(C3823e c3823e, AbstractC3559e abstractC3559e) {
        this.f14628a = c3823e;
        this.f14629b = abstractC3559e;
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: c */
    public AbstractC3658v<Bitmap> mo13342b(Uri uri, int i, int i2, C3542j c3542j) {
        AbstractC3658v<Drawable> mo13342b = this.f14628a.mo13342b(uri, i, i2, c3542j);
        if (mo13342b == null) {
            return null;
        }
        return C3799o.m13460a(this.f14629b, mo13342b.get(), i, i2);
    }

    @Override // com.bumptech.glide.load.AbstractC3544l
    /* renamed from: d */
    public boolean mo13343a(Uri uri, C3542j c3542j) {
        return "android.resource".equals(uri.getScheme());
    }
}
