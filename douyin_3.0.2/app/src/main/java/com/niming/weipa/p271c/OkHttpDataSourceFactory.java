package com.niming.weipa.p271c;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.TransferListener;
import okhttp3.AbstractC6431e;
import okhttp3.CacheControl;

/* renamed from: com.niming.weipa.c.h */
/* loaded from: classes2.dex */
public final class OkHttpDataSourceFactory extends HttpDataSource.AbstractC2471a {
    @NonNull

    /* renamed from: a */
    private final AbstractC6431e.AbstractC6432a f27003a;
    @Nullable

    /* renamed from: b */
    private final String f27004b;
    @Nullable

    /* renamed from: c */
    private final TransferListener<? super DataSource> f27005c;
    @Nullable

    /* renamed from: d */
    private final CacheControl f27006d;

    public OkHttpDataSourceFactory(@NonNull AbstractC6431e.AbstractC6432a aVar, @Nullable String str, @Nullable TransferListener<? super DataSource> wVar) {
        this(aVar, str, wVar, null);
    }

    public OkHttpDataSourceFactory(@NonNull AbstractC6431e.AbstractC6432a aVar, @Nullable String str, @Nullable TransferListener<? super DataSource> wVar, @Nullable CacheControl dVar) {
        this.f27003a = aVar;
        this.f27004b = str;
        this.f27005c = wVar;
        this.f27006d = dVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public OkHttpDataSource mo9022b(HttpDataSource.C2473c cVar) {
        return new OkHttpDataSource(this.f27003a, this.f27004b, null, this.f27005c, this.f27006d, cVar);
    }
}
