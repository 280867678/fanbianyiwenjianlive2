package com.google.android.exoplayer2.offline;

import java.io.IOException;

/* compiled from: Downloader.java */
/* loaded from: classes.dex */
public interface d {
    float a();

    long b();

    void c() throws InterruptedException, IOException;

    void cancel();

    void remove() throws InterruptedException;
}
