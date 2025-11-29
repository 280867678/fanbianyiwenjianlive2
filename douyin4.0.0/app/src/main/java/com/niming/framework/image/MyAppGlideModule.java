package com.niming.framework.image;

import android.app.ActivityManager;
import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.p146a.LruArrayPool;
import com.bumptech.glide.load.engine.p146a.LruBitmapPool;
import com.bumptech.glide.load.engine.p147b.LruResourceCache;
import com.bumptech.glide.load.engine.p147b.MemorySizeCalculator;
import com.bumptech.glide.load.p144b.GlideUrl;
import com.bumptech.glide.p139b.AppGlideModule;
import com.bumptech.glide.request.RequestOptions;
import com.niming.framework.image.OkHttpUrlLoader;
import java.io.InputStream;

@GlideModule
/* loaded from: classes2.dex */
public final class MyAppGlideModule extends AppGlideModule {
    @Override // com.bumptech.glide.p139b.AppGlideModule
    /* renamed from: c */
    public boolean mo12036c() {
        return false;
    }

    @Override // com.bumptech.glide.p139b.AppGlideModule, com.bumptech.glide.p139b.AppliesOptions
    /* renamed from: a */
    public void mo12037a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        }
        MemorySizeCalculator a = new MemorySizeCalculator.C2153a(context).m28131a();
        int a2 = a.m28137a();
        int b = a.m28133b();
        int c = a.m28132c();
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            dVar.m28588a(new RequestOptions().mo11936a(memoryInfo.lowMemory ? DecodeFormat.PREFER_RGB_565 : DecodeFormat.PREFER_ARGB_8888));
        }
        dVar.m28596a(new LruResourceCache(a2 / 2));
        dVar.m28598a(new LruBitmapPool(b / 2));
        dVar.m28599a(new LruArrayPool(c / 2));
    }

    @Override // com.bumptech.glide.p139b.LibraryGlideModule, com.bumptech.glide.p139b.RegistersComponents
    /* renamed from: a */
    public void mo12038a(@NonNull Context context, @NonNull Glide cVar, @NonNull Registry registry) {
        registry.m28739c(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.C5155a(UnsafeOkHttpClient.m11765a()));
    }
}
