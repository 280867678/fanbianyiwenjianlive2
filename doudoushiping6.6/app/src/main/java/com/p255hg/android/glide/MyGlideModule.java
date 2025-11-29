package com.p255hg.android.glide;

import android.content.Context;
import android.os.Environment;
import android.support.annotation.AbstractC0208af;
import android.util.Log;
import com.bumptech.glide.Glide;
import com.bumptech.glide.GlideBuilder;
import com.bumptech.glide.Registry;
import com.bumptech.glide.annotation.GlideModule;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.bumptech.glide.load.engine.bitmap_recycle.LruBitmapPool;
import com.bumptech.glide.load.engine.cache.DiskLruCacheFactory;
import com.bumptech.glide.load.engine.cache.LruResourceCache;
import com.bumptech.glide.load.engine.cache.MemorySizeCalculator;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.module.AppGlideModule;
import com.bumptech.glide.request.RequestOptions;
import com.danikula.videocache.p150c.p151a.C4415h;
import com.p255hg.android.glide.p256a.C7588b;
import java.io.File;
import java.io.InputStream;

@GlideModule
/* renamed from: com.hg.android.glide.MyGlideModule */
/* loaded from: classes3.dex */
public class MyGlideModule extends AppGlideModule {

    /* renamed from: a */
    private static String f25329a = "";

    /* JADX INFO: Access modifiers changed from: package-private */
    @AbstractC0208af
    /* renamed from: a */
    public static String m44536a() {
        return f25329a;
    }

    @Override // com.bumptech.glide.module.AppGlideModule, com.bumptech.glide.module.AppliesOptions
    public void applyOptions(@AbstractC0208af Context context, @AbstractC0208af GlideBuilder glideBuilder) {
        super.applyOptions(context, glideBuilder);
        MemorySizeCalculator build = new MemorySizeCalculator.Builder(context).build();
        double memoryCacheSize = build.getMemoryCacheSize();
        Double.isNaN(memoryCacheSize);
        long j = (long) (memoryCacheSize * 1.2d);
        double bitmapPoolSize = build.getBitmapPoolSize();
        Double.isNaN(bitmapPoolSize);
        long j2 = (long) (bitmapPoolSize * 1.2d);
        String absolutePath = new File(m44535a(context), "glide").getAbsolutePath();
        f25329a = absolutePath;
        Log.d("MyGlideModule", "memoryCacheSize: " + j + "\nbitmapPoolSize: " + j2 + "\ncacheDirPath: " + f25329a);
        glideBuilder.setMemoryCache(new LruResourceCache(j)).setBitmapPool(new LruBitmapPool(j2)).setDiskCache(new DiskLruCacheFactory(absolutePath, (long) C4415h.f12896c));
        glideBuilder.setDefaultRequestOptions(new RequestOptions().skipMemoryCache(false).diskCacheStrategy(DiskCacheStrategy.DATA));
    }

    @Override // com.bumptech.glide.module.LibraryGlideModule, com.bumptech.glide.module.RegistersComponents
    public void registerComponents(@AbstractC0208af Context context, @AbstractC0208af Glide glide, @AbstractC0208af Registry registry) {
        super.registerComponents(context, glide, registry);
        registry.replace(GlideUrl.class, InputStream.class, new C7588b.C7589a());
    }

    /* renamed from: a */
    private File m44535a(Context context) {
        File file = null;
        if ("mounted".equals(Environment.getExternalStorageState()) && (file = context.getExternalFilesDir(null)) == null) {
            file = context.getExternalCacheDir();
        }
        return file == null ? context.getCacheDir() : file;
    }
}
