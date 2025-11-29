package d.b.a.q.p.a0;

import android.content.Context;
import d.b.a.q.p.a0.a;
import d.b.a.q.p.a0.d;
import java.io.File;

/* compiled from: ExternalCacheDiskCacheFactory.java */
@Deprecated
/* loaded from: classes.dex */
public final class f extends d {

    /* compiled from: ExternalCacheDiskCacheFactory.java */
    /* loaded from: classes.dex */
    class a implements d.c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f6512a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f6513b;

        a(Context context, String str) {
            this.f6512a = context;
            this.f6513b = str;
        }

        @Override // d.b.a.q.p.a0.d.c
        public File a() {
            File externalCacheDir = this.f6512a.getExternalCacheDir();
            if (externalCacheDir == null) {
                return null;
            }
            String str = this.f6513b;
            return str != null ? new File(externalCacheDir, str) : externalCacheDir;
        }
    }

    public f(Context context) {
        this(context, a.AbstractC0166a.DEFAULT_DISK_CACHE_DIR, a.AbstractC0166a.DEFAULT_DISK_CACHE_SIZE);
    }

    public f(Context context, int i2) {
        this(context, a.AbstractC0166a.DEFAULT_DISK_CACHE_DIR, i2);
    }

    public f(Context context, String str, int i2) {
        super(new a(context, str), i2);
    }
}
