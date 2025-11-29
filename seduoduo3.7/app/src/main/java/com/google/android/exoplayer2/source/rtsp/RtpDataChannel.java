package com.google.android.exoplayer2.source.rtsp;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.source.rtsp.RtspMessageChannel;
import com.google.android.exoplayer2.upstream.DataSource;
import java.io.IOException;

/* loaded from: classes.dex */
public interface RtpDataChannel extends DataSource {

    /* loaded from: classes.dex */
    public interface Factory {
        @Nullable
        /* renamed from: a */
        Factory mo27070a();

        /* renamed from: a */
        RtpDataChannel mo27069a(int i) throws IOException;
    }

    /* renamed from: b */
    String mo27073b();

    /* renamed from: c */
    int mo27072c();

    @Nullable
    /* renamed from: d */
    RtspMessageChannel.InterleavedBinaryDataListener mo27071d();
}
