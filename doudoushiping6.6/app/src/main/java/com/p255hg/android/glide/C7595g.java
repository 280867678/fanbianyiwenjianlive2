package com.p255hg.android.glide;

import android.content.Context;
import android.os.Looper;
import android.support.annotation.AbstractC0208af;
import com.bumptech.glide.Glide;
import com.bumptech.glide.disklrucache.DiskLruCache;
import com.bumptech.glide.load.engine.cache.SafeKeyGenerator;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.signature.EmptySignature;
import java.io.File;

/* renamed from: com.hg.android.glide.g */
/* loaded from: classes4.dex */
public class C7595g {

    /* renamed from: a */
    public static final int f25353a = 0;

    /* renamed from: a */
    public static File m44361a(String str) {
        try {
            DiskLruCache.Value value = DiskLruCache.open(new File(m44365a()), 1, 1, 262144000L).get(new SafeKeyGenerator().getSafeKey(new C7590b(new GlideUrl(str), EmptySignature.obtain())));
            if (value != null) {
                return value.getFile(0);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /* renamed from: a */
    public static String m44365a() {
        return MyGlideModule.m44536a();
    }

    /* renamed from: a */
    public static void m44364a(@AbstractC0208af final Context context) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                new Thread(new Runnable() { // from class: com.hg.android.glide.g.1
                    @Override // java.lang.Runnable
                    public void run() {
                        Glide.get(context).clearDiskCache();
                    }
                }).start();
            } else {
                Glide.get(context).clearDiskCache();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: b */
    public static void m44359b(@AbstractC0208af Context context) {
        try {
            if (Looper.myLooper() == Looper.getMainLooper()) {
                Glide.get(context).clearMemory();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /* renamed from: c */
    public static void m44358c(@AbstractC0208af Context context) {
        m44364a(context);
        m44359b(context);
    }

    /* renamed from: b */
    public static long m44360b() {
        try {
            return m44362a(new File(m44365a()));
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* renamed from: a */
    private static long m44362a(File file) {
        long j = 0;
        if (file == null || !file.exists()) {
            return 0L;
        }
        if (!file.isDirectory()) {
            return 0 + file.length();
        }
        File[] listFiles = file.listFiles();
        if (listFiles == null || listFiles.length <= 0) {
            return 0L;
        }
        for (File file2 : listFiles) {
            j = m44362a(file2);
        }
        return j;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void m44363a(@android.support.annotation.AbstractC0209ag android.widget.ImageView r4, @android.support.annotation.AbstractC0209ag java.lang.Object r5, @android.support.annotation.AbstractC0209ag com.bumptech.glide.request.RequestOptions r6, boolean r7) {
        /*
            if (r4 != 0) goto L3
            return
        L3:
            r0 = 0
            r1 = 0
            r2 = 1
            if (r7 == 0) goto L39
            java.lang.String r7 = java.lang.String.valueOf(r5)
            java.util.Locale r3 = java.util.Locale.ENGLISH
            java.lang.String r7 = r7.toLowerCase(r3)
            java.lang.String r3 = ".gif"
            boolean r3 = r7.endsWith(r3)
            if (r3 == 0) goto L28
            com.bumptech.glide.RequestManager r7 = com.bumptech.glide.Glide.with(r4)
            com.bumptech.glide.RequestBuilder r7 = r7.asGif()
            com.bumptech.glide.RequestBuilder r0 = r7.load(r5)
        L26:
            r7 = 1
            goto L3a
        L28:
            java.lang.String r3 = ".webp"
            boolean r7 = r7.endsWith(r3)
            if (r7 == 0) goto L39
            com.bumptech.glide.RequestManager r7 = com.bumptech.glide.Glide.with(r4)
            com.bumptech.glide.RequestBuilder r0 = r7.load(r5)
            goto L26
        L39:
            r7 = 0
        L3a:
            if (r7 != 0) goto L68
            com.bumptech.glide.RequestManager r7 = com.bumptech.glide.Glide.with(r4)
            com.bumptech.glide.RequestBuilder r7 = r7.asBitmap()
            com.bumptech.glide.RequestBuilder r5 = r7.load(r5)
            com.bumptech.glide.load.engine.DiskCacheStrategy r7 = com.bumptech.glide.load.engine.DiskCacheStrategy.ALL
            com.bumptech.glide.request.BaseRequestOptions r5 = r5.diskCacheStrategy(r7)
            com.bumptech.glide.RequestBuilder r5 = (com.bumptech.glide.RequestBuilder) r5
            com.bumptech.glide.request.BaseRequestOptions r5 = r5.skipMemoryCache(r1)
            com.bumptech.glide.RequestBuilder r5 = (com.bumptech.glide.RequestBuilder) r5
            int r7 = r4.getMeasuredWidth()
            int r0 = r4.getMeasuredHeight()
            int r7 = java.lang.Math.max(r7, r0)
            if (r7 <= 0) goto L76
            r5.submit(r7, r7)
            goto L76
        L68:
            com.bumptech.glide.load.engine.DiskCacheStrategy r5 = com.bumptech.glide.load.engine.DiskCacheStrategy.DATA
            com.bumptech.glide.request.BaseRequestOptions r5 = r0.diskCacheStrategy(r5)
            com.bumptech.glide.RequestBuilder r5 = (com.bumptech.glide.RequestBuilder) r5
            com.bumptech.glide.request.BaseRequestOptions r5 = r5.skipMemoryCache(r2)
            com.bumptech.glide.RequestBuilder r5 = (com.bumptech.glide.RequestBuilder) r5
        L76:
            if (r6 == 0) goto L7c
            com.bumptech.glide.RequestBuilder r5 = r5.apply(r6)
        L7c:
            r5.into(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p255hg.android.glide.C7595g.m44363a(android.widget.ImageView, java.lang.Object, com.bumptech.glide.request.RequestOptions, boolean):void");
    }
}
