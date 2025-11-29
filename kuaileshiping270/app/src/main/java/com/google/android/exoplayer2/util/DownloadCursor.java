package com.google.android.exoplayer2.util;

/* renamed from: com.google.android.exoplayer2.util.pk */
/* loaded from: classes6.dex */
public final /* synthetic */ class DownloadCursor {
    public static boolean $default$isAfterLast(com.google.android.exoplayer2.offline.DownloadCursor _this) {
        return _this.getCount() == 0 || _this.getPosition() == _this.getCount();
    }

    public static boolean $default$isBeforeFirst(com.google.android.exoplayer2.offline.DownloadCursor _this) {
        return _this.getCount() == 0 || _this.getPosition() == -1;
    }

    public static boolean $default$isFirst(com.google.android.exoplayer2.offline.DownloadCursor _this) {
        return _this.getPosition() == 0 && _this.getCount() != 0;
    }
}
