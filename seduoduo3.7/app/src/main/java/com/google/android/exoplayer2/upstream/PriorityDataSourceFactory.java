package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.util.PriorityTaskManager;

/* loaded from: classes.dex */
public final class PriorityDataSourceFactory implements DataSource.Factory {

    /* renamed from: a */
    public final DataSource.Factory f19257a;

    /* renamed from: b */
    public final PriorityTaskManager f19258b;

    /* renamed from: c */
    public final int f19259c;

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public PriorityDataSource createDataSource() {
        return new PriorityDataSource(this.f19257a.createDataSource(), this.f19258b, this.f19259c);
    }
}
