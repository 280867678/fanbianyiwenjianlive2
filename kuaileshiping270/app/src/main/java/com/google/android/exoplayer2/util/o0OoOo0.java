package com.google.android.exoplayer2.util;

import android.media.session.PlaybackState;
import android.os.Bundle;
import androidx.annotation.RequiresApi;
import java.util.List;

@RequiresApi(21)
/* loaded from: classes3.dex */
public class o0OoOo0 {

    /* loaded from: classes3.dex */
    public static final class OooO00o {
        public static String OooO00o(Object obj) {
            return ((PlaybackState.CustomAction) obj).getAction();
        }

        public static Bundle OooO0O0(Object obj) {
            return ((PlaybackState.CustomAction) obj).getExtras();
        }

        public static int OooO0OO(Object obj) {
            return ((PlaybackState.CustomAction) obj).getIcon();
        }

        public static CharSequence OooO0Oo(Object obj) {
            return ((PlaybackState.CustomAction) obj).getName();
        }
    }

    public static int OooO(Object obj) {
        return ((PlaybackState) obj).getState();
    }

    public static long OooO00o(Object obj) {
        return ((PlaybackState) obj).getActions();
    }

    public static long OooO0O0(Object obj) {
        return ((PlaybackState) obj).getActiveQueueItemId();
    }

    public static long OooO0OO(Object obj) {
        return ((PlaybackState) obj).getBufferedPosition();
    }

    public static List<Object> OooO0Oo(Object obj) {
        return ((PlaybackState) obj).getCustomActions();
    }

    public static long OooO0o(Object obj) {
        return ((PlaybackState) obj).getLastPositionUpdateTime();
    }

    public static CharSequence OooO0o0(Object obj) {
        return ((PlaybackState) obj).getErrorMessage();
    }

    public static float OooO0oO(Object obj) {
        return ((PlaybackState) obj).getPlaybackSpeed();
    }

    public static long OooO0oo(Object obj) {
        return ((PlaybackState) obj).getPosition();
    }
}
