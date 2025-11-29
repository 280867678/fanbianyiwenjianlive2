package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.offline.DownloadManager;
import java.util.Comparator;

/* compiled from: lambda */
/* renamed from: com.google.android.exoplayer2.util.ok */
/* loaded from: classes6.dex */
public final /* synthetic */ class C1717ok implements Comparator {
    public static final /* synthetic */ C1717ok OooO0Oo = new C1717ok();

    private /* synthetic */ C1717ok() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return DownloadManager.InternalHandler.compareStartTimes((Download) obj, (Download) obj2);
    }
}
