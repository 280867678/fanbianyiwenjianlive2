package com.bumptech.glide.load.engine.p140b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.a */
/* loaded from: classes.dex */
public interface DiskCache {

    /* compiled from: DiskCache.java */
    /* renamed from: com.bumptech.glide.load.engine.b.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC1856a {

        /* renamed from: a */
        public static final int f11743a = 262144000;

        /* renamed from: b */
        public static final String f11744b = "image_manager_disk_cache";

        @Nullable
        /* renamed from: a */
        DiskCache mo25025a();
    }

    /* compiled from: DiskCache.java */
    /* renamed from: com.bumptech.glide.load.engine.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC1857b {
        /* renamed from: a */
        boolean mo24942a(@NonNull File file);
    }

    @Nullable
    /* renamed from: a */
    File mo25023a(Key cVar);

    /* renamed from: a */
    void mo25024a();

    /* renamed from: a */
    void mo25022a(Key cVar, AbstractC1857b bVar);

    /* renamed from: b */
    void mo25019b(Key cVar);
}
