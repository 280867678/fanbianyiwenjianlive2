package p477jc.glide.load.engine.cache;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import java.io.File;
import p477jc.glide.load.Key;

/* renamed from: jc.glide.load.engine.cache.DiskCache */
/* loaded from: classes.dex */
public interface DiskCache {

    /* renamed from: jc.glide.load.engine.cache.DiskCache$Factory */
    /* loaded from: classes.dex */
    public interface Factory {
        public static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
        public static final int DEFAULT_DISK_CACHE_SIZE = 262144000;

        @AbstractC0209ag
        DiskCache build();
    }

    /* renamed from: jc.glide.load.engine.cache.DiskCache$Writer */
    /* loaded from: classes.dex */
    public interface Writer {
        boolean write(@AbstractC0208af File file);
    }

    void clear();

    void delete(Key key);

    @AbstractC0209ag
    File get(Key key);

    void put(Key key, Writer writer);
}
