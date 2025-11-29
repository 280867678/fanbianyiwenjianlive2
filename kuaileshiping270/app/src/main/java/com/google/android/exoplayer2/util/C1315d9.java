package com.google.android.exoplayer2.util;

import android.os.Bundle;

/* renamed from: com.google.android.exoplayer2.util.d9 */
/* loaded from: classes6.dex */
public final class C1315d9 {
    public final OooO00o OooO00o;
    public final Bundle OooO0O0;

    /* renamed from: com.google.android.exoplayer2.util.d9$OooO00o */
    /* loaded from: classes6.dex */
    public enum OooO00o {
        CREATED,
        STARTED,
        RESUMED,
        PAUSED,
        STOPPED,
        DESTROYED,
        SAVE_STATE,
        APP_ORIENTATION_CHANGE,
        APP_BACKGROUND,
        TRIM_MEMORY
    }

    public C1315d9(OooO00o oooO00o, Bundle bundle) {
        this.OooO00o = oooO00o;
        this.OooO0O0 = bundle;
    }
}
