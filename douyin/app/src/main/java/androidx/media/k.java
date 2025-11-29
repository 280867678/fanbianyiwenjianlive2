package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import androidx.annotation.RequiresApi;
import androidx.core.i.e;
import androidx.media.i;

/* compiled from: MediaSessionManagerImplApi28.java */
@RequiresApi(28)
/* loaded from: classes.dex */
class k extends j {
    MediaSessionManager h;

    /* JADX INFO: Access modifiers changed from: package-private */
    public k(Context context) {
        super(context);
        this.h = (MediaSessionManager) context.getSystemService("media_session");
    }

    @Override // androidx.media.j, androidx.media.l, androidx.media.i.a
    public boolean a(i.c cVar) {
        if (cVar instanceof a) {
            return this.h.isTrustedForMediaControl(((a) cVar).f1500a);
        }
        return false;
    }

    /* compiled from: MediaSessionManagerImplApi28.java */
    /* loaded from: classes.dex */
    static final class a implements i.c {

        /* renamed from: a  reason: collision with root package name */
        final MediaSessionManager.RemoteUserInfo f1500a;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, int i, int i2) {
            this.f1500a = new MediaSessionManager.RemoteUserInfo(str, i, i2);
        }

        @Override // androidx.media.i.c
        public int a() {
            return this.f1500a.getUid();
        }

        @Override // androidx.media.i.c
        public int b() {
            return this.f1500a.getPid();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            return this.f1500a.equals(((a) obj).f1500a);
        }

        @Override // androidx.media.i.c
        public String getPackageName() {
            return this.f1500a.getPackageName();
        }

        public int hashCode() {
            return e.a(this.f1500a);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f1500a = remoteUserInfo;
        }
    }
}
