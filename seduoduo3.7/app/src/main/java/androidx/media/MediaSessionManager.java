package androidx.media;

import android.media.session.MediaSessionManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.media.MediaSessionManagerImplApi28;
import androidx.media.MediaSessionManagerImplBase;

/* loaded from: classes.dex */
public final class MediaSessionManager {

    /* renamed from: a */
    public static final boolean f4861a = Log.isLoggable("MediaSessionManager", 3);

    /* renamed from: b */
    public static final Object f4862b = new Object();

    /* loaded from: classes.dex */
    interface MediaSessionManagerImpl {
    }

    /* loaded from: classes.dex */
    interface RemoteUserInfoImpl {
    }

    /* loaded from: classes.dex */
    public static final class RemoteUserInfo {

        /* renamed from: a */
        public RemoteUserInfoImpl f4863a;

        public RemoteUserInfo(@NonNull String str, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f4863a = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(str, i, i2);
            } else {
                this.f4863a = new MediaSessionManagerImplBase.RemoteUserInfoImplBase(str, i, i2);
            }
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof RemoteUserInfo)) {
                return false;
            }
            return this.f4863a.equals(((RemoteUserInfo) obj).f4863a);
        }

        public int hashCode() {
            return this.f4863a.hashCode();
        }

        public RemoteUserInfo(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f4863a = new MediaSessionManagerImplApi28.RemoteUserInfoImplApi28(remoteUserInfo);
        }
    }
}
