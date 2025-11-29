package com.bumptech.glide.p237e;

import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.p245b.GlideException;
import com.bumptech.glide.p237e.p238a.Target;

/* renamed from: com.bumptech.glide.e.g */
/* loaded from: classes.dex */
public interface RequestListener<R> {
    boolean onLoadFailed(GlideException qVar, Object obj, Target<R> hVar, boolean z);

    boolean onResourceReady(R r, Object obj, Target<R> hVar, DataSource aVar, boolean z);
}
