package com.google.android.exoplayer2.util;

import android.media.session.MediaSession;
import androidx.annotation.RequiresApi;

@RequiresApi(21)
/* loaded from: classes3.dex */
public class o000oOoO {

    /* loaded from: classes3.dex */
    public static class OooO00o {
        public static Object OooO00o(Object obj) {
            return ((MediaSession.QueueItem) obj).getDescription();
        }

        public static long OooO0O0(Object obj) {
            return ((MediaSession.QueueItem) obj).getQueueId();
        }
    }

    public static Object OooO00o(Object obj) {
        if (obj instanceof MediaSession.Token) {
            return obj;
        }
        throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
    }
}
