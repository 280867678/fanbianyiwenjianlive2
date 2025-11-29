package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.g;
import com.bumptech.glide.util.a;
import java.io.IOException;
import java.nio.ByteBuffer;

/* compiled from: ByteBufferBitmapDecoder.java */
/* loaded from: classes.dex */
public class j implements g<ByteBuffer, Bitmap> {

    /* renamed from: a  reason: collision with root package name */
    private final o f4110a;

    public j(o oVar) {
        this.f4110a = oVar;
    }

    public boolean a(@NonNull ByteBuffer byteBuffer, @NonNull f fVar) {
        return this.f4110a.a(byteBuffer);
    }

    public u<Bitmap> a(@NonNull ByteBuffer byteBuffer, int i, int i2, @NonNull f fVar) throws IOException {
        return this.f4110a.a(a.c(byteBuffer), i, i2, fVar);
    }
}
