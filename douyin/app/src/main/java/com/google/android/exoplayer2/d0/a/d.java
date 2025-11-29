package com.google.android.exoplayer2.d0.a;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.h;
import com.google.android.exoplayer2.upstream.w;

/* compiled from: RtmpDataSourceFactory.java */
/* loaded from: classes.dex */
public final class d implements h.a {
    @Nullable

    /* renamed from: a  reason: collision with root package name */
    private final w<? super c> f4554a;

    public d() {
        this(null);
    }

    @Override // com.google.android.exoplayer2.upstream.h.a
    public h b() {
        return new c(this.f4554a);
    }

    public d(@Nullable w<? super c> wVar) {
        this.f4554a = wVar;
    }
}
