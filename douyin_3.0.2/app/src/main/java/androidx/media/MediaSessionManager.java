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
    static final String f5901a = "MediaSessionManager";

    /* renamed from: b */
    static final boolean f5902b = Log.isLoggable(f5901a, 3);

    /* renamed from: d */
    private static final Object f5903d = new Object();

    /* renamed from: e */
    private static volatile MediaSessionManager f5904e;

    /* renamed from: c */
    AbstractC0777a f5905c;

    /* compiled from: MediaSessionManager.java */
    /* renamed from: androidx.media.i$a */
    /* loaded from: classes.dex */
    interface AbstractC0777a {
        /* renamed from: a */
        Context mo33138a();

        /* renamed from: a */
        boolean mo33137a(AbstractC0779c cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaSessionManager.java */
    /* renamed from: androidx.media.i$c */
    /* loaded from: classes.dex */
    public interface AbstractC0779c {
        /* renamed from: a */
        String mo33134a();

        /* renamed from: b */
        int mo33133b();

        /* renamed from: c */
        int mo33132c();
    }

    @NonNull
    /* renamed from: a */
    public static MediaSessionManager m33144a(@NonNull Context context) {
        MediaSessionManager iVar = f5904e;
        if (iVar == null) {
            synchronized (f5903d) {
                iVar = f5904e;
                if (iVar == null) {
                    f5904e = new MediaSessionManager(context.getApplicationContext());
                    iVar = f5904e;
                }
            }
        }
        return iVar;
    }

    private MediaSessionManager(Context context) {
        if (Build.VERSION.SDK_INT >= 28) {
            this.f5905c = new MediaSessionManagerImplApi28(context);
        } else if (Build.VERSION.SDK_INT >= 21) {
            this.f5905c = new MediaSessionManagerImplApi21(context);
        } else {
            this.f5905c = new MediaSessionManagerImplBase(context);
        }
    }

    /* renamed from: a */
    public boolean m33143a(@NonNull C0778b bVar) {
        if (bVar != null) {
            return this.f5905c.mo33137a(bVar.f5907b);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }

    /* renamed from: a */
    Context m33145a() {
        return this.f5905c.mo33138a();
    }

    /* compiled from: MediaSessionManager.java */
    /* renamed from: androidx.media.i$b */
    /* loaded from: classes.dex */
    public static final class C0778b {

        /* renamed from: a */
        public static final String f5906a = "android.media.session.MediaController";

        /* renamed from: b */
        AbstractC0779c f5907b;

        public C0778b(@NonNull String str, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f5907b = new MediaSessionManagerImplApi28.C0780a(str, i, i2);
            } else {
                this.f5907b = new MediaSessionManagerImplBase.C0781a(str, i, i2);
            }
        }

        @RequiresApi(28)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public C0778b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f5907b = new MediaSessionManagerImplApi28.C0780a(remoteUserInfo);
        }

        @NonNull
        /* renamed from: a */
        public String m33142a() {
            return this.f5907b.mo33134a();
        }

        /* renamed from: b */
        public int m33141b() {
            return this.f5907b.mo33133b();
        }

        /* renamed from: c */
        public int m33140c() {
            return this.f5907b.mo33132c();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0778b)) {
                return false;
            }
            return this.f5907b.equals(((C0778b) obj).f5907b);
        }

        public int hashCode() {
            return this.f5907b.hashCode();
        }
    }
}
