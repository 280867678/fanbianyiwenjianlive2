package com.bumptech.glide.load.resource.p146d;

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
    private static final String f12284a = "GifEncoder";

    @Override // com.bumptech.glide.load.ResourceEncoder
    @NonNull
    /* renamed from: a */
    public EncodeStrategy mo24571a(@NonNull Options fVar) {
        return EncodeStrategy.SOURCE;
    }

    /* renamed from: a */
    public boolean mo24570a(@NonNull Resource<GifDrawable> uVar, @NonNull File file, @NonNull Options fVar) {
        try {
            ByteBufferUtil.m24250a(uVar.mo24617d().m24585e(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable(f12284a, 5)) {
                Log.w(f12284a, "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
