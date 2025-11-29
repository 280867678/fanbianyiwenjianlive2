package android.support.p025v4.media.session;

import android.media.session.MediaSession;

/* renamed from: android.support.v4.media.session.d */
/* loaded from: classes.dex */
class MediaSessionCompatApi21 {
    /* renamed from: a */
    public static Object m23849a(Object obj) {
        if (obj instanceof MediaSession.Token) {
            return obj;
        }
        throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
    }

    /* compiled from: MediaSessionCompatApi21.java */
    /* renamed from: android.support.v4.media.session.d$a */
    /* loaded from: classes.dex */
    static class C0456a {
        /* renamed from: a */
        public static Object m23848a(Object obj) {
            return ((MediaSession.QueueItem) obj).getDescription();
        }

        /* renamed from: b */
        public static long m23847b(Object obj) {
            return ((MediaSession.QueueItem) obj).getQueueId();
        }
    }
}
