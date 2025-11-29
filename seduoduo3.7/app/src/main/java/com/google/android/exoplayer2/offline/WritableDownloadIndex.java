package com.google.android.exoplayer2.offline;

import androidx.annotation.WorkerThread;
import java.io.IOException;

@WorkerThread
/* loaded from: classes.dex */
public interface WritableDownloadIndex extends DownloadIndex {
    /* renamed from: a */
    void mo28312a() throws IOException;

    /* renamed from: a */
    void mo28311a(int i) throws IOException;

    /* renamed from: a */
    void mo28310a(Download download) throws IOException;

    /* renamed from: a */
    void mo28309a(String str) throws IOException;

    /* renamed from: a */
    void mo28308a(String str, int i) throws IOException;

    /* renamed from: b */
    void mo28307b() throws IOException;
}
