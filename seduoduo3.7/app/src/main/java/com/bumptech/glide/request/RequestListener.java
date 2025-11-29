package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.target.Target;

/* loaded from: classes.dex */
public interface RequestListener<R> {
    /* renamed from: a */
    boolean mo32227a(@Nullable GlideException glideException, Object obj, Target<R> target, boolean z);

    /* renamed from: a */
    boolean mo32226a(R r, Object obj, Target<R> target, DataSource dataSource, boolean z);
}
