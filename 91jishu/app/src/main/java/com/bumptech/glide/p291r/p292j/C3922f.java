package com.bumptech.glide.p291r.p292j;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: com.bumptech.glide.r.j.f */
/* loaded from: classes.dex */
public class C3922f {
    /* renamed from: a */
    public <Z> AbstractC3927j<ImageView, Z> m13037a(ImageView imageView, Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new C3918b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C3920d(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
