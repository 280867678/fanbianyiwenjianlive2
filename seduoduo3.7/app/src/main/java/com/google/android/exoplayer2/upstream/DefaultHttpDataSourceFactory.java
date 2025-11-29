package com.google.android.exoplayer2.upstream;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.upstream.HttpDataSource;

@Deprecated
/* loaded from: classes.dex */
public final class DefaultHttpDataSourceFactory extends HttpDataSource.BaseFactory {
    @Nullable

    /* renamed from: b */
    public final String f19198b;
    @Nullable

    /* renamed from: c */
    public final TransferListener f19199c;

    /* renamed from: d */
    public final int f19200d;

    /* renamed from: e */
    public final int f19201e;

    /* renamed from: f */
    public final boolean f19202f;

    public DefaultHttpDataSourceFactory() {
        this(null);
    }

    public DefaultHttpDataSourceFactory(@Nullable String str) {
        this(str, null);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.BaseFactory
    /* renamed from: a */
    public DefaultHttpDataSource mo25950a(HttpDataSource.RequestProperties requestProperties) {
        DefaultHttpDataSource defaultHttpDataSource = new DefaultHttpDataSource(this.f19198b, this.f19200d, this.f19201e, this.f19202f, requestProperties);
        TransferListener transferListener = this.f19199c;
        if (transferListener != null) {
            defaultHttpDataSource.mo25724a(transferListener);
        }
        return defaultHttpDataSource;
    }

    public DefaultHttpDataSourceFactory(@Nullable String str, @Nullable TransferListener transferListener) {
        this(str, transferListener, 8000, 8000, false);
    }

    public DefaultHttpDataSourceFactory(@Nullable String str, @Nullable TransferListener transferListener, int i, int i2, boolean z) {
        this.f19198b = str;
        this.f19199c = transferListener;
        this.f19200d = i;
        this.f19201e = i2;
        this.f19202f = z;
    }
}
