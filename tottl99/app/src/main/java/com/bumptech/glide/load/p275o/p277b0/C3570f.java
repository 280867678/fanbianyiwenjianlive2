package com.bumptech.glide.load.p275o.p277b0;

import android.content.Context;
import com.bumptech.glide.load.p275o.p277b0.C3567d;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.b0.f */
/* loaded from: classes.dex */
public final class C3570f extends C3567d {

    /* renamed from: com.bumptech.glide.load.o.b0.f$a */
    /* loaded from: classes.dex */
    class C3571a implements C3567d.AbstractC3568a {

        /* renamed from: a */
        final /* synthetic */ Context f14159a;

        /* renamed from: b */
        final /* synthetic */ String f14160b;

        C3571a(Context context, String str) {
            this.f14159a = context;
            this.f14160b = str;
        }

        @Override // com.bumptech.glide.load.p275o.p277b0.C3567d.AbstractC3568a
        /* renamed from: a */
        public File mo13085a() {
            File cacheDir = this.f14159a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f14160b != null ? new File(cacheDir, this.f14160b) : cacheDir;
        }
    }

    public C3570f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C3570f(Context context, String str, long j) {
        super(new C3571a(context, str), j);
    }
}
