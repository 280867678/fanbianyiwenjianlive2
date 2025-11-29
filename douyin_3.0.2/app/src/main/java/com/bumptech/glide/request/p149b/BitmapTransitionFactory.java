package com.bumptech.glide.request.p149b;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.annotation.NonNull;

/* renamed from: com.bumptech.glide.request.b.b */
/* loaded from: classes.dex */
public class BitmapTransitionFactory extends BitmapContainerTransitionFactory<Bitmap> {
    /* JADX INFO: Access modifiers changed from: protected */
    @NonNull
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public Bitmap mo24344a(@NonNull Bitmap bitmap) {
        return bitmap;
    }

    public BitmapTransitionFactory(@NonNull TransitionFactory<Drawable> gVar) {
        super(gVar);
    }
}
