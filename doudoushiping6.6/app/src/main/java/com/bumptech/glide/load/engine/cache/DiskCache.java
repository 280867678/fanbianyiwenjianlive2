package com.bumptech.glide.load.engine.cache;

import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import com.bumptech.glide.load.Key;
import java.io.File;

/* loaded from: classes3.dex */
public interface DiskCache {

    /* loaded from: classes2.dex */
    public interface Factory {
        public static final String DEFAULT_DISK_CACHE_DIR = "image_manager_disk_cache";
        public static final int DEFAULT_DISK_CACHE_SIZE = 262144000;

        @AbstractC0209ag
        DiskCache build();
    }

    /* loaded from: classes2.dex */
    public interface Writer {
        boolean write(@AbstractC0208af File file);
    }

    void clear();

    void delete(Key key);

    @AbstractC0209ag
    File get(Key key);

    void put(Key key, Writer writer);
}
