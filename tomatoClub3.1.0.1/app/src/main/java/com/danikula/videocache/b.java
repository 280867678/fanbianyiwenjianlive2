package com.danikula.videocache;

import java.io.File;

/* compiled from: CacheListener.java */
/* loaded from: classes.dex */
public interface b {
    void onCacheAvailable(File file, String str, int i);

    void onFileLoadIsWrong();
}
