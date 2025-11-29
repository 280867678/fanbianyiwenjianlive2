package com.niming.framework.image;

import android.app.ActivityManager;
import android.content.Context;
import androidx.annotation.NonNull;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.p139a.LruArrayPool;
import com.bumptech.glide.load.engine.p139a.LruBitmapPool;
import com.bumptech.glide.load.engine.p140b.LruResourceCache;
import com.bumptech.glide.load.engine.p140b.MemorySizeCalculator;
import com.bumptech.glide.load.p137b.GlideUrl;
import com.bumptech.glide.p132b.AppGlideModule;
import com.bumptech.glide.request.RequestOptions;
import com.niming.framework.image.OkHttpUrlLoader;
import java.io.InputStream;

@GlideModule
/* loaded from: classes2.dex */
public final class MyAppGlideModule extends AppGlideModule {
    @Override // com.bumptech.glide.p132b.AppGlideModule
    /* renamed from: c */
    public boolean mo9656c() {
        return false;
    }

    @Override // com.bumptech.glide.p132b.AppGlideModule, com.bumptech.glide.p132b.AppliesOptions
    /* renamed from: a */
    public void mo9657a(@NonNull Context context, @NonNull GlideBuilder dVar) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            activityManager.getMemoryInfo(new ActivityManager.MemoryInfo());
        }
        MemorySizeCalculator a = new MemorySizeCalculator.C1868a(context).m24998a();
        int a2 = a.m25004a();
        int b = a.m25000b();
        int c = a.m24999c();
        if (activityManager != null) {
            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
            activityManager.getMemoryInfo(memoryInfo);
            dVar.m25455a(new RequestOptions().mo9556a(memoryInfo.lowMemory ? DecodeFormat.PREFER_RGB_565 : DecodeFormat.PREFER_ARGB_8888));
        }
        dVar.m25463a(new LruResourceCache(a2 / 2));
        dVar.m25465a(new LruBitmapPool(b / 2));
        dVar.m25466a(new LruArrayPool(c / 2));
    }

    @Override // com.bumptech.glide.p132b.LibraryGlideModule, com.bumptech.glide.p132b.RegistersComponents
    /* renamed from: a */
    public void mo9658a(@NonNull Context context, @NonNull Glide cVar, @NonNull Registry registry) {
        registry.m25606c(GlideUrl.class, InputStream.class, new OkHttpUrlLoader.C4757a(UnsafeOkHttpClient.m9385a()));
    }
}
