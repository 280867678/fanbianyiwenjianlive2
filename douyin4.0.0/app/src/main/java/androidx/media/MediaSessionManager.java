package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media.MediaSessionManagerImplApi28;
import androidx.media.MediaSessionManagerImplBase;

/* renamed from: androidx.media.i */
/* loaded from: classes.dex */
public final class MediaSessionManager {

    /* renamed from: a */
    static final String f7344a = "MediaSessionManager";

    /* renamed from: b */
    static final boolean f7345b = Log.isLoggable(f7344a, 3);

    /* renamed from: d */
    private static final Object f7346d = new Object();

    /* renamed from: e */
    private static volatile MediaSessionManager f7347e;

    /* renamed from: c */
    AbstractC0903a f7348c;

    /* compiled from: MediaSessionManager.java */
    /* renamed from: androidx.media.i$a */
    /* loaded from: classes.dex */
    interface AbstractC0903a {
        /* renamed from: a */
        Context mo36836a();

        /* renamed from: a */
        boolean mo36835a(AbstractC0905c cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaSessionManager.java */
    /* renamed from: androidx.media.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC0905c {
        /* renamed from: a */
        String mo36832a();

        /* renamed from: b */
        int mo36831b();

        /* renamed from: c */
        int mo36830c();
    }

    @NonNull
    /* renamed from: a */
    public static MediaSessionManager m36842a(@NonNull Context context) {
        MediaSessionManager iVar = f7347e;
        if (iVar == null) {
            synchronized (f7346d) {
                iVar = f7347e;
                if (iVar == null) {
                    f7347e = new MediaSessionManager(context.getApplicationContext());
                    iVar = f7347e;
                }
            }
        }
        return iVar;
    }

    private MediaSessionManager(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f7348c = new MediaSessionManagerImplApi28(context);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f7348c = new MediaSessionManagerImplApi21(context);
        } else {
            this.f7348c = new MediaSessionManagerImplBase(context);
        }
    }

    /* renamed from: a */
    public boolean m36841a(@NonNull C0904b bVar) {
        if (bVar != null) {
            return this.f7348c.mo36835a(bVar.f7350b);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }

    /* renamed from: a */
    Context m36843a() {
        return this.f7348c.mo36836a();
    }

    /* compiled from: MediaSessionManager.java */
    /* renamed from: androidx.media.i$b */
    /* loaded from: classes.dex */
    public static final class C0904b {

        /* renamed from: a */
        public static final String f7349a = "android.media.session.MediaController";

        /* renamed from: b */
        AbstractC0905c f7350b;

        public C0904b(@NonNull String str, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f7350b = new MediaSessionManagerImplApi28.C0906a(str, i, i2);
            } else {
                this.f7350b = new MediaSessionManagerImplBase.C0907a(str, i, i2);
            }
        }

        @RequiresApi(28)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public C0904b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f7350b = new MediaSessionManagerImplApi28.C0906a(remoteUserInfo);
        }

        @NonNull
        /* renamed from: a */
        public String m36840a() {
            return this.f7350b.mo36832a();
        }

        /* renamed from: b */
        public int m36839b() {
            return this.f7350b.mo36831b();
        }

        /* renamed from: c */
        public int m36838c() {
            return this.f7350b.mo36830c();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0904b)) {
                return false;
            }
            return this.f7350b.equals(((C0904b) obj).f7350b);
        }

        public int hashCode() {
            return this.f7350b.hashCode();
        }
    }
}
