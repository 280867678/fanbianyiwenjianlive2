package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import java.io.IOException;

/* loaded from: classes.dex */
public interface Downloader {

    /* loaded from: classes.dex */
    public interface ProgressListener {
        /* renamed from: a */
        void mo28330a(long j, long j2, float f);
    }

    /* renamed from: a */
    void mo28324a(@Nullable ProgressListener progressListener) throws IOException, InterruptedException;

    void cancel();

    void remove();
}
