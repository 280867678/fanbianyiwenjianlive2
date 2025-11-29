package androidx.media;

import android.text.TextUtils;
import androidx.core.util.ObjectsCompat;
import androidx.media.MediaSessionManager;

/* loaded from: classes.dex */
public class MediaSessionManagerImplBase implements MediaSessionManager.MediaSessionManagerImpl {

    /* renamed from: a */
    public static final boolean f4865a = MediaSessionManager.f4861a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes.dex */
    public static class RemoteUserInfoImplBase implements MediaSessionManager.RemoteUserInfoImpl {

        /* renamed from: a */
        public String f4866a;

        /* renamed from: b */
        public int f4867b;

        /* renamed from: c */
        public int f4868c;

        public RemoteUserInfoImplBase(String str, int i, int i2) {
            this.f4866a = str;
            this.f4867b = i;
            this.f4868c = i2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteUserInfoImplBase)) {
                return false;
            }
            RemoteUserInfoImplBase remoteUserInfoImplBase = (RemoteUserInfoImplBase) obj;
            return (this.f4867b < 0 || remoteUserInfoImplBase.f4867b < 0) ? TextUtils.equals(this.f4866a, remoteUserInfoImplBase.f4866a) && this.f4868c == remoteUserInfoImplBase.f4868c : TextUtils.equals(this.f4866a, remoteUserInfoImplBase.f4866a) && this.f4867b == remoteUserInfoImplBase.f4867b && this.f4868c == remoteUserInfoImplBase.f4868c;
        }

        public int hashCode() {
            return ObjectsCompat.m39790a(this.f4866a, Integer.valueOf(this.f4868c));
        }
    }
}
