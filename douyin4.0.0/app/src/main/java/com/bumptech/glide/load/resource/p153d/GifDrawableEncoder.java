package com.bumptech.glide.load.resource.p153d;

import android.util.Log;
import androidx.annotation.NonNull;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.ByteBufferUtil;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.resource.d.d */
/* loaded from: classes.dex */
public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {

    /* renamed from: a */
    private static final String f14028a = "GifEncoder";

    @Override // com.bumptech.glide.load.ResourceEncoder
    @NonNull
    /* renamed from: a */
    public EncodeStrategy mo27704a(@NonNull Options fVar) {
        return EncodeStrategy.SOURCE;
    }

    /* renamed from: a */
    public boolean mo27703a(@NonNull Resource<GifDrawable> uVar, @NonNull File file, @NonNull Options fVar) {
        try {
            ByteBufferUtil.m27383a(uVar.mo27750d().m27718e(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(f14028a, 5)) {
                Log.w(f14028a, "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
