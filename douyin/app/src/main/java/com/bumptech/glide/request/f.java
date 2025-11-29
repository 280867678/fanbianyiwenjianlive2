package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.k.p;

/* compiled from: RequestListener.java */
/* loaded from: classes.dex */
public interface f<R> {
    boolean a(@Nullable GlideException glideException, Object obj, p<R> pVar, boolean z);

    boolean a(R r, Object obj, p<R> pVar, DataSource dataSource, boolean z);
}
