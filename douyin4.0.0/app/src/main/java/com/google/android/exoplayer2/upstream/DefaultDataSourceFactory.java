package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.DataSource;

/* renamed from: com.google.android.exoplayer2.upstream.m */
/* loaded from: classes.dex */
public final class DefaultDataSourceFactory implements DataSource.AbstractC2848a {

    /* renamed from: a */
    private final Context f20282a;

    /* renamed from: b */
    private final TransferListener<? super DataSource> f20283b;

    /* renamed from: c */
    private final DataSource.AbstractC2848a f20284c;

    public DefaultDataSourceFactory(Context context, String str) {
        this(context, str, (TransferListener<? super DataSource>) null);
    }

    public DefaultDataSourceFactory(Context context, String str, TransferListener<? super DataSource> wVar) {
        this(context, wVar, new DefaultHttpDataSourceFactory(str, wVar));
    }

    public DefaultDataSourceFactory(Context context, TransferListener<? super DataSource> wVar, DataSource.AbstractC2848a aVar) {
        this.f20282a = context.getApplicationContext();
        this.f20283b = wVar;
        this.f20284c = aVar;
    }

    /* renamed from: b */
    public DefaultDataSource mo23015a() {
        return new DefaultDataSource(this.f20282a, this.f20283b, this.f20284c.mo23015a());
    }
}
