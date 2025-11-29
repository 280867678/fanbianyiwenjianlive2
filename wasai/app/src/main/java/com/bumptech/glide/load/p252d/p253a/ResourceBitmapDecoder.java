package com.bumptech.glide.load.p252d.p253a;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.load.p245b.p246a.BitmapPool;
import com.bumptech.glide.load.p252d.p255c.ResourceDrawableDecoder;

/* renamed from: com.bumptech.glide.load.d.a.t */
/* loaded from: classes.dex */
public class ResourceBitmapDecoder implements ResourceDecoder<Uri, Bitmap> {

    /* renamed from: a */
    private final ResourceDrawableDecoder f14251a;

    /* renamed from: b */
    private final BitmapPool f14252b;

    public ResourceBitmapDecoder(ResourceDrawableDecoder eVar, BitmapPool eVar2) {
        this.f14251a = eVar;
        this.f14252b = eVar2;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(Uri uri, Options jVar) {
        return "android.resource".equals(uri.getScheme());
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Bitmap> mo10475a(Uri uri, int i, int i2, Options jVar) {
        Resource<Drawable> a = this.f14251a.mo10475a(uri, i, i2, jVar);
        if (a == null) {
            return null;
        }
        return DrawableToBitmapConverter.m10642a(this.f14252b, a.mo10575d(), i, i2);
    }
}
