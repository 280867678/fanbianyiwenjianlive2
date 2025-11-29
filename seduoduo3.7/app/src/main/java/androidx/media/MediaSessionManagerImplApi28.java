package androidx.media;

import android.media.session.MediaSessionManager;
import androidx.media.MediaSessionManagerImplBase;

/* loaded from: classes.dex */
public class MediaSessionManagerImplApi28 extends MediaSessionManagerImplApi21 {

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static final class RemoteUserInfoImplApi28 extends MediaSessionManagerImplBase.RemoteUserInfoImplBase {

        /* renamed from: d */
        public final MediaSessionManager.RemoteUserInfo f4864d;

        public RemoteUserInfoImplApi28(String str, int i, int i2) {
            super(str, i, i2);
            this.f4864d = new MediaSessionManager.RemoteUserInfo(str, i, i2);
        }

        public RemoteUserInfoImplApi28(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            super(remoteUserInfo.getPackageName(), remoteUserInfo.getPid(), remoteUserInfo.getUid());
            this.f4864d = remoteUserInfo;
        }
    }
}
