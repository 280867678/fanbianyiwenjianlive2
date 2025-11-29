package tencent.p617t4;

import android.os.SystemClock;

/* renamed from: tencent.t4.d */
/* loaded from: classes.dex */
public class UptimeClock implements Clock {
    @Override // tencent.p617t4.Clock
    /* renamed from: a */
    public long mo3412a() {
        return SystemClock.elapsedRealtime();
    }
}
