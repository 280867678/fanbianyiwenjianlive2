package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* compiled from: DataSource.java */
/* loaded from: classes.dex */
public interface h {

    /* compiled from: DataSource.java */
    /* loaded from: classes.dex */
    public interface a {
        h b();
    }

    long a(DataSpec dataSpec) throws IOException;

    @Nullable
    Uri c();

    void close() throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;
}
