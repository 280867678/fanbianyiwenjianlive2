package com.google.android.exoplayer2.upstream;

import android.content.Context;
import com.google.android.exoplayer2.upstream.DataSource;

/* renamed from: com.google.android.exoplayer2.upstream.m */
/* loaded from: classes.dex */
public final class DefaultDataSourceFactory implements DataSource.AbstractC2486a {

    /* renamed from: a */
    private final Context f18256a;

    /* renamed from: b */
    private final TransferListener<? super DataSource> f18257b;

    /* renamed from: c */
    private final DataSource.AbstractC2486a f18258c;

    public DefaultDataSourceFactory(Context context, String str) {
        this(context, str, (TransferListener<? super DataSource>) null);
    }

    public DefaultDataSourceFactory(Context context, String str, TransferListener<? super DataSource> wVar) {
        this(context, wVar, new DefaultHttpDataSourceFactory(str, wVar));
    }

    public DefaultDataSourceFactory(Context context, TransferListener<? super DataSource> wVar, DataSource.AbstractC2486a aVar) {
        this.f18256a = context.getApplicationContext();
        this.f18257b = wVar;
        this.f18258c = aVar;
    }

    /* renamed from: b */
    public DefaultDataSource mo20430a() {
        return new DefaultDataSource(this.f18256a, this.f18257b, this.f18258c.mo20430a());
    }
}
