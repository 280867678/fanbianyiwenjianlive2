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
    public interface AbstractC2848a {
        /* renamed from: a */
        DataSource mo23015a();
    }

    /* renamed from: a */
    int mo11331a(byte[] bArr, int i, int i2) throws IOException;

    /* renamed from: a */
    long mo11334a(DataSpec dataSpec) throws IOException;

    /* renamed from: a */
    void mo11335a() throws IOException;

    @Nullable
    /* renamed from: b */
    Uri mo11330b();
}
