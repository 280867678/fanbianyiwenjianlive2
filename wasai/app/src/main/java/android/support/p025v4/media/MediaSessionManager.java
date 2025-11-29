package android.support.p025v4.media;

import android.os.Build;
import android.support.p025v4.media.MediaSessionManagerImplApi28;
import android.support.p025v4.media.MediaSessionManagerImplBase;
import android.util.Log;

/* renamed from: android.support.v4.media.j */
/* loaded from: classes.dex */
public final class MediaSessionManager {

    /* renamed from: a */
    static final boolean f2326a = Log.isLoggable("MediaSessionManager", 3);

    /* renamed from: b */
    private static final Object f2327b = new Object();

    /* compiled from: MediaSessionManager.java */
    /* renamed from: android.support.v4.media.j$b */
    /* loaded from: classes.dex */
    interface AbstractC0429b {
    }

    /* compiled from: MediaSessionManager.java */
    /* renamed from: android.support.v4.media.j$a */
    /* loaded from: classes.dex */
    public static final class C0428a {

        /* renamed from: a */
        AbstractC0429b f2328a;

        public C0428a(String str, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f2328a = new MediaSessionManagerImplApi28.C0430a(str, i, i2);
            } else {
                this.f2328a = new MediaSessionManagerImplBase.C0431a(str, i, i2);
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0428a)) {
                return false;
            }
            return this.f2328a.equals(((C0428a) obj).f2328a);
        }

        public int hashCode() {
            return this.f2328a.hashCode();
        }
    }
}
