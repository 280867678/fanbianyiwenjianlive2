package android.support.p025v4.media;

import android.media.session.MediaSessionManager;
import android.support.p025v4.media.MediaSessionManager;
import android.support.p025v4.p033f.ObjectsCompat;

/* renamed from: android.support.v4.media.l */
/* loaded from: classes.dex */
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaSessionManagerImplApi28.java */
    /* renamed from: android.support.v4.media.l$a */
    /* loaded from: classes.dex */
    public static final class C0430a implements MediaSessionManager.AbstractC0429b {

        /* renamed from: a */
        final MediaSessionManager.RemoteUserInfo f2329a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0430a(String str, int i, int i2) {
            this.f2329a = new MediaSessionManager.RemoteUserInfo(str, i, i2);
        }

        public int hashCode() {
            return ObjectsCompat.m24268a(this.f2329a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0430a)) {
                return false;
            }
            return this.f2329a.equals(((C0430a) obj).f2329a);
        }
    }
}
