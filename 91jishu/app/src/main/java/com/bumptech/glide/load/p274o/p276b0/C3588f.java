package com.bumptech.glide.load.p274o.p276b0;

import android.content.Context;
import com.bumptech.glide.load.p274o.p276b0.C3585d;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.b0.f */
/* loaded from: classes.dex */
public final class C3588f extends C3585d {

    /* renamed from: com.bumptech.glide.load.o.b0.f$a */
    /* loaded from: classes.dex */
    class C3589a implements C3585d.AbstractC3586a {

        /* renamed from: a */
        final /* synthetic */ Context f14165a;

        /* renamed from: b */
        final /* synthetic */ String f14166b;

        C3589a(Context context, String str) {
            this.f14165a = context;
            this.f14166b = str;
        }

        @Override // com.bumptech.glide.load.p274o.p276b0.C3585d.AbstractC3586a
        /* renamed from: a */
        public File mo13828a() {
            File cacheDir = this.f14165a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f14166b != null ? new File(cacheDir, this.f14166b) : cacheDir;
        }
    }

    public C3588f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C3588f(Context context, String str, long j) {
        super(new C3589a(context, str), j);
    }
}
