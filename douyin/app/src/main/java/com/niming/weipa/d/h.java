package com.niming.weipa.d;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.w;
import okhttp3.d;
import okhttp3.e;

/* compiled from: OkHttpDataSourceFactory.java */
/* loaded from: classes2.dex */
public final class h extends HttpDataSource.b {
    @NonNull

    /* renamed from: b  reason: collision with root package name */
    private final e.a f8418b;
    @Nullable

    /* renamed from: c  reason: collision with root package name */
    private final String f8419c;
    @Nullable

    /* renamed from: d  reason: collision with root package name */
    private final w<? super com.google.android.exoplayer2.upstream.h> f8420d;
    @Nullable
    private final d e;

    public h(@NonNull e.a aVar, @Nullable String str, @Nullable w<? super com.google.android.exoplayer2.upstream.h> wVar) {
        this(aVar, str, wVar, null);
    }

    public h(@NonNull e.a aVar, @Nullable String str, @Nullable w<? super com.google.android.exoplayer2.upstream.h> wVar, @Nullable d dVar) {
        this.f8418b = aVar;
        this.f8419c = str;
        this.f8420d = wVar;
        this.e = dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.b
    public g a(HttpDataSource.d dVar) {
        return new g(this.f8418b, this.f8419c, null, this.f8420d, this.e, dVar);
    }
}
