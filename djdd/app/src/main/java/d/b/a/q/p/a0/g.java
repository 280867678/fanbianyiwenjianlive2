package d.b.a.q.p.a0;

import a.b.a.h0;
import android.content.Context;
import d.b.a.q.p.a0.a;
import d.b.a.q.p.a0.d;
import java.io.File;

/* compiled from: ExternalPreferredCacheDiskCacheFactory.java */
/* loaded from: classes.dex */
public final class g extends d {

    /* compiled from: ExternalPreferredCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f6514a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6515b;

        a(Context context, String str) {
            this.f6514a = context;
            this.f6515b = str;
        }

        @h0
        private File b() {
            File cacheDir = this.f6514a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = this.f6515b;
            return str != null ? new File(cacheDir, str) : cacheDir;
        }

        @Override // d.b.a.q.p.a0.d.c
        public File a() {
            File externalCacheDir;
            File b2 = b();
            if ((b2 != null && b2.exists()) || (externalCacheDir = this.f6514a.getExternalCacheDir()) == null || !externalCacheDir.canWrite()) {
                return b2;
            }
            String str = this.f6515b;
            return str != null ? new File(externalCacheDir, str) : externalCacheDir;
        }
    }

    public g(Context context) {
        this(context, a.AbstractC0166a.DEFAULT_DISK_CACHE_DIR, 262144000L);
    }

    public g(Context context, long j2) {
        this(context, a.AbstractC0166a.DEFAULT_DISK_CACHE_DIR, j2);
    }

    public g(Context context, String str, long j2) {
        super(new a(context, str), j2);
    }
}
