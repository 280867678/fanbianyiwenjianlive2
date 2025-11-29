package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import androidx.annotation.RequiresApi;
import androidx.core.p032h.ObjectsCompat;
import androidx.media.MediaSessionManager;

@RequiresApi(28)
/* renamed from: androidx.media.k */
/* loaded from: classes.dex */
class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {

    /* renamed from: a */
    MediaSessionManager f7351a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManagerImplApi28(Context context) {
        super(context);
        this.f7351a = (MediaSessionManager) context.getSystemService("media_session");
    }

    @Override // androidx.media.MediaSessionManagerImplApi21, androidx.media.MediaSessionManagerImplBase, androidx.media.MediaSessionManager.AbstractC0903a
    /* renamed from: a */
    public boolean mo36835a(MediaSessionManager.AbstractC0905c cVar) {
        if (cVar instanceof C0906a) {
            return this.f7351a.isTrustedForMediaControl(((C0906a) cVar).f7352a);
        }
        return false;
    }

    /* compiled from: MediaSessionManagerImplApi28.java */
    /* renamed from: androidx.media.k$a */
    /* loaded from: classes.dex */
    static final class C0906a implements MediaSessionManager.AbstractC0905c {

        /* renamed from: a */
        final MediaSessionManager.RemoteUserInfo f7352a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0906a(String str, int i, int i2) {
            this.f7352a = new MediaSessionManager.RemoteUserInfo(str, i, i2);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0906a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f7352a = remoteUserInfo;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0905c
        /* renamed from: a */
        public String mo36832a() {
            return this.f7352a.getPackageName();
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0905c
        /* renamed from: b */
        public int mo36831b() {
            return this.f7352a.getPid();
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0905c
        /* renamed from: c */
        public int mo36830c() {
            return this.f7352a.getUid();
        }

        public int hashCode() {
            return ObjectsCompat.m39345a(this.f7352a);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0906a)) {
                return false;
            }
            return this.f7352a.equals(((C0906a) obj).f7352a);
        }
    }
}
