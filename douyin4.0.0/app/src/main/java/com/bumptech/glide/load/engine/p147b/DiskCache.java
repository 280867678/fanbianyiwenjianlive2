package com.bumptech.glide.load.engine.p147b;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.AbstractC2119c;
import java.io.File;

/* renamed from: com.bumptech.glide.load.engine.b.a */
/* loaded from: classes.dex */
public interface DiskCache {

    /* compiled from: DiskCache.java */
    /* renamed from: com.bumptech.glide.load.engine.b.a$a */
    /* loaded from: classes.dex */
    public interface AbstractC2141a {

        /* renamed from: a */
        public static final int f13487a = 262144000;

        /* renamed from: b */
        public static final String f13488b = "image_manager_disk_cache";

        @Nullable
        /* renamed from: a */
        DiskCache mo28158a();
    }

    /* compiled from: DiskCache.java */
    /* renamed from: com.bumptech.glide.load.engine.b.a$b */
    /* loaded from: classes.dex */
    public interface AbstractC2142b {
        /* renamed from: a */
        boolean mo28075a(@NonNull File file);
    }

    @Nullable
    /* renamed from: a */
    File mo28156a(AbstractC2119c cVar);

    /* renamed from: a */
    void mo28157a();

    /* renamed from: a */
    void mo28155a(AbstractC2119c cVar, AbstractC2142b bVar);

    /* renamed from: b */
    void mo28152b(AbstractC2119c cVar);
}
