package com.bumptech.glide.load.p252d.p255c;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceDecoder;
import com.bumptech.glide.load.p245b.Resource;

/* renamed from: com.bumptech.glide.load.d.c.f */
/* loaded from: classes.dex */
public class UnitDrawableDecoder implements ResourceDecoder<Drawable, Drawable> {
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public boolean mo10474a(Drawable drawable, Options jVar) {
        return true;
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Resource<Drawable> mo10475a(Drawable drawable, int i, int i2, Options jVar) {
        return NonOwnedDrawableResource.m10570a(drawable);
    }
}
