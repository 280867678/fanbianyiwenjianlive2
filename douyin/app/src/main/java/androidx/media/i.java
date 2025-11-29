package androidx.media;

import android.content.Context;
import android.media.session.MediaSessionManager;
import android.os.Build;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.annotation.RestrictTo;
import androidx.media.k;
import androidx.media.l;

/* compiled from: MediaSessionManager.java */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: b  reason: collision with root package name */
    static final String f1494b = "MediaSessionManager";

    /* renamed from: c  reason: collision with root package name */
    static final boolean f1495c = Log.isLoggable(f1494b, 3);

    /* renamed from: d  reason: collision with root package name */
    private static final Object f1496d = new Object();
    private static volatile i e;

    /* renamed from: a  reason: collision with root package name */
    a f1497a;

    /* compiled from: MediaSessionManager.java */
    /* loaded from: classes.dex */
    interface a {
        boolean a(c cVar);

        Context getContext();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: MediaSessionManager.java */
    /* loaded from: classes.dex */
    public interface c {
        int a();

        int b();

        String getPackageName();
    }

    private i(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 28) {
            this.f1497a = new k(context);
        } else if (i >= 21) {
            this.f1497a = new j(context);
        } else {
            this.f1497a = new l(context);
        }
    }

    @NonNull
    public static i a(@NonNull Context context) {
        i iVar = e;
        if (iVar == null) {
            synchronized (f1496d) {
                iVar = e;
                if (iVar == null) {
                    e = new i(context.getApplicationContext());
                    iVar = e;
                }
            }
        }
        return iVar;
    }

    /* compiled from: MediaSessionManager.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: b  reason: collision with root package name */
        public static final String f1498b = "android.media.session.MediaController";

        /* renamed from: a  reason: collision with root package name */
        c f1499a;

        public b(@NonNull String str, int i, int i2) {
            if (Build.VERSION.SDK_INT >= 28) {
                this.f1499a = new k.a(str, i, i2);
            } else {
                this.f1499a = new l.a(str, i, i2);
            }
        }

        @NonNull
        public String a() {
            return this.f1499a.getPackageName();
        }

        public int b() {
            return this.f1499a.b();
        }

        public int c() {
            return this.f1499a.a();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            return this.f1499a.equals(((b) obj).f1499a);
        }

        public int hashCode() {
            return this.f1499a.hashCode();
        }

        @RequiresApi(28)
        @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
        public b(MediaSessionManager.RemoteUserInfo remoteUserInfo) {
            this.f1499a = new k.a(remoteUserInfo);
        }
    }

    public boolean a(@NonNull b bVar) {
        if (bVar != null) {
            return this.f1497a.a(bVar.f1499a);
        }
        throw new IllegalArgumentException("userInfo should not be null");
    }

    Context a() {
        return this.f1497a.getContext();
    }
}
