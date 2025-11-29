package com.bumptech.glide.load.engine.cache;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bumptech.glide.load.Key;
import java.io.File;

/* loaded from: classes.dex */
public interface DiskCache {

    /* loaded from: classes.dex */
    public interface Factory {
        @Nullable
        DiskCache build();
    }

    /* loaded from: classes.dex */
    public interface Writer {
        /* renamed from: a */
        boolean mo32745a(@NonNull File file);
    }

    @Nullable
    /* renamed from: a */
    File mo32739a(Key key);

    /* renamed from: a */
    void mo32738a(Key key, Writer writer);
}
