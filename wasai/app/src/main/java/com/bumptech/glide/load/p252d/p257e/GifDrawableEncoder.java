package com.bumptech.glide.load.p252d.p257e;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import com.bumptech.glide.load.Options;
import com.bumptech.glide.load.ResourceEncoder;
import com.bumptech.glide.load.p245b.Resource;
import com.bumptech.glide.p241g.ByteBufferUtil;
import java.io.File;
import java.io.IOException;

/* renamed from: com.bumptech.glide.load.d.e.d */
/* loaded from: classes.dex */
public class GifDrawableEncoder implements ResourceEncoder<GifDrawable> {
    @Override // com.bumptech.glide.load.ResourceEncoder
    /* renamed from: a */
    public EncodeStrategy mo10473a(Options jVar) {
        return EncodeStrategy.SOURCE;
    }

    /* renamed from: a */
    public boolean mo10531a(Resource<GifDrawable> vVar, File file, Options jVar) {
        try {
            ByteBufferUtil.m11258a(vVar.mo10575d().m10543c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
