package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import androidx.annotation.RequiresApi;
import androidx.core.p029h.ObjectsCompat;
import androidx.media.MediaSessionManager;

@RequiresApi(28)
/* renamed from: androidx.media.k */
/* loaded from: classes.dex */
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {

    /* renamed from: a */
    MediaSessionManager f5908a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManagerImplApi28(Context context) {
        super(context);
        this.f5908a = (MediaSessionManager) context.getSystemService("media_session");
    }

    @Override // androidx.media.MediaSessionManagerImplApi21, androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.AbstractC0777a
    /* renamed from: a */
    public boolean mo33137a(MediaSessionManager.AbstractC0779c cVar) {
        if (cVar instanceof C0780a) {
            return this.f5908a.isTrustedForMediaControl(((C0780a) cVar).f5909a);
        }
        return false;
    }

    /* compiled from: MediaSessionManagerImplApi28.java */
    /* renamed from: androidx.media.k$a */
    /* loaded from: classes.dex */
    static final class C0780a implements MediaSessionManager.AbstractC0779c {

        /* renamed from: a */
        final MediaSessionManager.RemoteUserInfo f5909a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0780a(String str, int i, int i2) {
            this.f5909a = new MediaSessionManager.RemoteUserInfo(str, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0780a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f5909a = remoteUserInfo;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0779c
        /* renamed from: a */
        public String mo33134a() {
            return this.f5909a.getPackageName();
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0779c
        /* renamed from: b */
        public int mo33133b() {
            return this.f5909a.getPid();
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0779c
        /* renamed from: c */
        public int mo33132c() {
            return this.f5909a.getUid();
        }

        public int hashCode() {
            return ObjectsCompat.m35570a(this.f5909a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0780a)) {
                return false;
            }
            return this.f5909a.equals(((C0780a) obj).f5909a);
        }
    }
}
