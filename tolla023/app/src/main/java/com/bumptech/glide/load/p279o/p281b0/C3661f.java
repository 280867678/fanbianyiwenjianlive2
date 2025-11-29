package com.bumptech.glide.load.p279o.p281b0;

import android.content.Context;
import com.bumptech.glide.load.p279o.p281b0.C3658d;
import java.io.File;

/* renamed from: com.bumptech.glide.load.o.b0.f */
/* loaded from: classes.dex */
public final class C3661f extends C3658d {

    /* renamed from: com.bumptech.glide.load.o.b0.f$a */
    /* loaded from: classes.dex */
    class C3662a implements C3658d.AbstractC3659a {

        /* renamed from: a */
        final /* synthetic */ Context f14338a;

        /* renamed from: b */
        final /* synthetic */ String f14339b;

        C3662a(Context context, String str) {
            this.f14338a = context;
            this.f14339b = str;
        }

        @Override // com.bumptech.glide.load.p279o.p281b0.C3658d.AbstractC3659a
        /* renamed from: a */
        public File mo14739a() {
            File cacheDir = this.f14338a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            return this.f14339b != null ? new File(cacheDir, this.f14339b) : cacheDir;
        }
    }

    public C3661f(Context context) {
        this(context, "image_manager_disk_cache", 262144000L);
    }

    public C3661f(Context context, String str, long j) {
        super(new C3662a(context, str), j);
    }
}
