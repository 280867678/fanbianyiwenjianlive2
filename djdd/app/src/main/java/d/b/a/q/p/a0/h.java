package d.b.a.q.p.a0;

import android.content.Context;
import d.b.a.q.p.a0.a;
import d.b.a.q.p.a0.d;
import java.io.File;

/* compiled from: InternalCacheDiskCacheFactory.java */
/* loaded from: classes.dex */
public final class h extends d {

    /* compiled from: InternalCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f6516a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6517b;

        a(Context context, String str) {
            this.f6516a = context;
            this.f6517b = str;
        }

        @Override // d.b.a.q.p.a0.d.c
        public File a() {
            File cacheDir = this.f6516a.getCacheDir();
            if (cacheDir == null) {
                return null;
            }
            String str = this.f6517b;
            return str != null ? new File(cacheDir, str) : cacheDir;
        }
    }

    public h(Context context) {
        this(context, a.AbstractC0166a.DEFAULT_DISK_CACHE_DIR, 262144000L);
    }

    public h(Context context, long j2) {
        this(context, a.AbstractC0166a.DEFAULT_DISK_CACHE_DIR, j2);
    }

    public h(Context context, String str, long j2) {
        super(new a(context, str), j2);
    }
}
