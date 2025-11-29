package com.bumptech.glide.load.engine.a0;

import android.content.Context;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.engine.a0.d;
import java.io.File;

/* compiled from: ExternalPreferredCacheDiskCacheFactory.java */
/* loaded from: classes.dex */
public final class g extends d {

    /* compiled from: ExternalPreferredCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f3759a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f3760b;

        a(Context context, String str) {
            this.f3759a = context;
            this.f3760b = str;
        }

        @Nullable
        private File b() {
            File cacheDir = this.f3759a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = this.f3760b;
            return str != null ? new File(cacheDir, str) : cacheDir;
        }

        @Override // com.bumptech.glide.load.engine.a0.d.c
        public File a() {
            File externalCacheDir;
            File b2 = b();
            if ((b2 != null && b2.exists()) || (externalCacheDir = this.f3759a.getExternalCacheDir()) == null || !externalCacheDir.canWrite()) {
                return b2;
            }
            String str = this.f3760b;
            return str != null ? new File(externalCacheDir, str) : externalCacheDir;
        }
    }

    public g(Context context) {
        this(context, a.AbstractC0141a.f3741b, 262144000L);
    }

    public g(Context context, long j) {
        this(context, a.AbstractC0141a.f3741b, j);
    }

    public g(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
