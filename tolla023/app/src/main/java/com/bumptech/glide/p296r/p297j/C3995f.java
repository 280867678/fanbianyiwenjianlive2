package com.bumptech.glide.p296r.p297j;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;

/* renamed from: com.bumptech.glide.r.j.f */
/* loaded from: classes.dex */
public class C3995f {
    /* renamed from: a */
    public <Z> AbstractC4000j<ImageView, Z> m13948a(ImageView imageView, Class<Z> cls) {
        if (Bitmap.class.equals(cls)) {
            return new C3991b(imageView);
        }
        if (Drawable.class.isAssignableFrom(cls)) {
            return new C3993d(imageView);
        }
        throw new IllegalArgumentException("Unhandled class: " + cls + ", try .as*(Class).transcode(ResourceTranscoder)");
    }
}
