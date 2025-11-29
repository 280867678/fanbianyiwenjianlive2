package com.bumptech.glide.load.engine.a0;

import android.content.Context;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.engine.a0.d;
import java.io.File;

/* compiled from: InternalCacheDiskCacheFactory.java */
/* loaded from: classes.dex */
public final class h extends d {

    /* compiled from: InternalCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f3761a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f3762b;

        a(Context context, String str) {
            this.f3761a = context;
            this.f3762b = str;
        }

        @Override // com.bumptech.glide.load.engine.a0.d.c
        public File a() {
            File cacheDir = this.f3761a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = this.f3762b;
            return str != null ? new File(cacheDir, str) : cacheDir;
        }
    }

    public h(Context context) {
        this(context, a.AbstractC0141a.f3741b, 262144000L);
    }

    public h(Context context, long j) {
        this(context, a.AbstractC0141a.f3741b, j);
    }

    public h(Context context, String str, long j) {
        super(new a(context, str), j);
    }
}
