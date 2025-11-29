package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DummyDataSource;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.mm */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1645mm implements DataSource.Factory {
    public static final /* synthetic */ C1645mm OooO00o = new C1645mm();

    private /* synthetic */ C1645mm() {
    }

    @Override // com.google.android.exoplayer2.upstream.DataSource.Factory
    public final DataSource createDataSource() {
        return new DummyDataSource();
    }
}
