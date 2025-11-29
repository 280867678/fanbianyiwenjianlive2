package com.slzhibo.library.p115ui.view.widget.danmu.master.flame.danmaku.danmaku.util;

/* renamed from: com.slzhibo.library.ui.view.widget.danmu.master.flame.danmaku.danmaku.util.SystemClock */
/* loaded from: classes11.dex */
public class SystemClock {
    public static final long uptimeMillis() {
        return android.os.SystemClock.elapsedRealtime();
    }

    public static final void sleep(long j) {
        android.os.SystemClock.sleep(j);
    }
}
