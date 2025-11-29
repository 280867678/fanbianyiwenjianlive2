package com.google.android.exoplayer2.util;

import android.media.session.PlaybackState;
import android.os.Bundle;
import androidx.annotation.RequiresApi;

@RequiresApi(22)
/* loaded from: classes3.dex */
public class o00O0O {
    public static Bundle OooO00o(Object obj) {
        return ((PlaybackState) obj).getExtras();
    }
}
