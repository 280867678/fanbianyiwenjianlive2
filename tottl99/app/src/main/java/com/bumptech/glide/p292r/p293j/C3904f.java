package com.bumptech.glide.p292r.p293j;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: com.bumptech.glide.r.j.f */
/* loaded from: classes.dex */
public class C3904f {
    /* renamed from: a */
    public <Z> AbstractC3909j<ImageView, Z> mo13686a(ImageView imageView, Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new C3900b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C3902d(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
