package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import androidx.annotation.Nullable;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.h */
/* loaded from: classes.dex */
public interface DataSource {

    /* compiled from: DataSource.java */
    /* renamed from: com.google.android.exoplayer2.upstream.h$a */
    /* loaded from: classes.dex */
    public interface AbstractC2486a {
        /* renamed from: a */
        DataSource mo20430a();
    }

    /* renamed from: a */
    int mo9034a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    long mo9037a(DataSpec dataSpec) throws IOException;

    /* renamed from: a */
    void mo9038a() throws IOException;

    @Nullable
    /* renamed from: b */
    Uri mo9033b();
}
