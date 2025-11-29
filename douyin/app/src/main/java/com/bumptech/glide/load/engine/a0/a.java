package com.bumptech.glide.load.engine.a0;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.c;
import java.io.File;

/* compiled from: DiskCache.java */
/* loaded from: classes.dex */
public interface a {

    /* compiled from: DiskCache.java */
    /* renamed from: com.bumptech.glide.load.engine.a0.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface AbstractC0141a {

        /* renamed from: a  reason: collision with root package name */
        public static final int f3740a = 262144000;

        /* renamed from: b  reason: collision with root package name */
        public static final String f3741b = "image_manager_disk_cache";

        @Nullable
        a a();
    }

    /* compiled from: DiskCache.java */
    /* loaded from: classes.dex */
    public interface b {
        boolean a(@NonNull File file);
    }

    @Nullable
    File a(c cVar);

    void a(c cVar, b bVar);

    void b(c cVar);

    void clear();
}
