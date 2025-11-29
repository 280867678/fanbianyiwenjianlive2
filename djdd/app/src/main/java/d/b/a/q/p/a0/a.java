package d.b.a.q.p.a0;

import a.b.a.g0;
import a.b.a.h0;
import d.b.a.q.h;
import java.io.File;

/* compiled from: DiskCache.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: DiskCache.java */
    /* renamed from: d.b.a.q.p.a0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0166a {
        public static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
        public static final int DEFAULT_DISK_CACHE_SIZE = 262144000;

        @h0
        a a();
    }

    /* compiled from: DiskCache.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(@g0 File file);
    }

    @h0
    File a(h hVar);

    void a(h hVar, b bVar);

    void b(h hVar);

    void clear();
}
