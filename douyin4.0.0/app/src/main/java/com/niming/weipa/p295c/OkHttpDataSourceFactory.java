package com.niming.weipa.p295c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import okhttp3.AbstractC7499e;
import okhttp3.CacheControl;

/* renamed from: com.niming.weipa.c.h */
/* loaded from: classes2.dex */
public final class OkHttpDataSourceFactory extends HttpDataSource.AbstractC2833a {
    @NonNull

    /* renamed from: a */
    private final AbstractC7499e.AbstractC7500a f29259a;
    @Nullable

    /* renamed from: b */
    private final String f29260b;
    @Nullable

    /* renamed from: c */
    private final TransferListener<? super DataSource> f29261c;
    @Nullable

    /* renamed from: d */
    private final CacheControl f29262d;

    public OkHttpDataSourceFactory(@NonNull AbstractC7499e.AbstractC7500a aVar, @Nullable String str, @Nullable TransferListener<? super DataSource> wVar) {
        this(aVar, str, wVar, null);
    }

    public OkHttpDataSourceFactory(@NonNull AbstractC7499e.AbstractC7500a aVar, @Nullable String str, @Nullable TransferListener<? super DataSource> wVar, @Nullable CacheControl dVar) {
        this.f29259a = aVar;
        this.f29260b = str;
        this.f29261c = wVar;
        this.f29262d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public OkHttpDataSource mo11319b(HttpDataSource.C2835c cVar) {
        return new OkHttpDataSource(this.f29259a, this.f29260b, null, this.f29261c, this.f29262d, cVar);
    }
}
