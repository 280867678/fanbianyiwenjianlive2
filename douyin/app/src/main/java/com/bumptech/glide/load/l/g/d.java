package com.bumptech.glide.load.l.g;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.engine.u;
import com.bumptech.glide.load.f;
import com.bumptech.glide.load.h;
import com.bumptech.glide.util.a;
import java.io.File;
import java.io.IOException;

/* compiled from: GifDrawableEncoder.java */
/* loaded from: classes.dex */
public class d implements h<c> {

    /* renamed from: a  reason: collision with root package name */
    private static final String f4040a = "GifEncoder";

    @Override // com.bumptech.glide.load.h
    @NonNull
    public EncodeStrategy a(@NonNull f fVar) {
        return EncodeStrategy.SOURCE;
    }

    public boolean a(@NonNull u<c> uVar, @NonNull File file, @NonNull f fVar) {
        try {
            a.a(uVar.get().c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(f4040a, 5)) {
                Log.w(f4040a, "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
