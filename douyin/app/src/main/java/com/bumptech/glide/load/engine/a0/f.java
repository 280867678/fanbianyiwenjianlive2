package com.bumptech.glide.load.engine.a0;

import android.content.Context;
import com.bumptech.glide.load.engine.a0.a;
import com.bumptech.glide.load.engine.a0.d;
import java.io.File;

/* compiled from: ExternalCacheDiskCacheFactory.java */
@Deprecated
/* loaded from: classes.dex */
public final class f extends d {

    /* compiled from: ExternalCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f3757a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f3758b;

        a(Context context, String str) {
            this.f3757a = context;
            this.f3758b = str;
        }

        @Override // com.bumptech.glide.load.engine.a0.d.c
        public File a() {
            File externalCacheDir = this.f3757a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            String str = this.f3758b;
            return str != null ? new File(externalCacheDir, str) : externalCacheDir;
        }
    }

    public f(Context context) {
        this(context, a.AbstractC0141a.f3741b, a.AbstractC0141a.f3740a);
    }

    public f(Context context, int i) {
        this(context, a.AbstractC0141a.f3741b, i);
    }

    public f(Context context, String str, int i) {
        super(new a(context, str), i);
    }
}
