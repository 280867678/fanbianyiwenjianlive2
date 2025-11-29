package com.bumptech.glide.request;

import androidx.annotation.Nullable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.p155a.Target;

/* renamed from: com.bumptech.glide.request.f */
/* loaded from: classes.dex */
public interface RequestListener<R> {
    /* renamed from: a */
    boolean mo6382a(@Nullable GlideException glideException, Object obj, Target<R> pVar, boolean z);

    /* renamed from: a */
    boolean mo6381a(R r, Object obj, Target<R> pVar, DataSource dataSource, boolean z);
}
