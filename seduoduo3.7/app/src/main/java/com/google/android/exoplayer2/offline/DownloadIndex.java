package com.google.android.exoplayer2.offline;

import androidx.annotation.Nullable;
import androidx.annotation.WorkerThread;
import java.io.IOException;

@WorkerThread
/* loaded from: classes.dex */
public interface DownloadIndex {
    /* renamed from: a */
    DownloadCursor mo28418a(int... iArr) throws IOException;

    @Nullable
    /* renamed from: b */
    Download mo28417b(String str) throws IOException;
}
