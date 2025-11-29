package com.cxw.comment.glide;

import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.integration.okhttp3.OkHttpUrlLoader;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.module.AppGlideModule;
import com.google.android.exoplayer2.util.C1379f0;
import com.google.android.exoplayer2.util.C1911u;
import java.io.InputStream;
import java.nio.ByteBuffer;

@GlideModule
/* loaded from: classes3.dex */
public class HvGlideApp extends AppGlideModule {
    @Override // com.bumptech.glide.module.AppGlideModule
    public boolean isManifestParsingEnabled() {
        return false;
    }

    @Override // com.bumptech.glide.module.LibraryGlideModule, com.bumptech.glide.module.RegistersComponents
    public void registerComponents(@NonNull Context context, @NonNull Glide glide, @NonNull Registry registry) {
        registry.append(String.class, ByteBuffer.class, new C1911u.OooO00o());
        registry.replace(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.Factory(C1379f0.OooO0O0()));
    }
}
