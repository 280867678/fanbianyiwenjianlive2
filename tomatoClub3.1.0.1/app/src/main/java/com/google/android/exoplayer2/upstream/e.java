package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import android.support.annotation.Nullable;
import java.io.IOException;

/* compiled from: DataSource.java */
/* loaded from: classes.dex */
public interface e {

    /* compiled from: DataSource.java */
    /* loaded from: classes.dex */
    public interface a {
        e a();
    }

    long a(g gVar) throws IOException;

    @Nullable
    Uri a();

    void close() throws IOException;

    int read(byte[] bArr, int i, int i2) throws IOException;
}
