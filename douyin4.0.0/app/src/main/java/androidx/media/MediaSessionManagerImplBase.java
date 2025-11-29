package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p032h.ObjectsCompat;
import androidx.media.MediaSessionManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.media.l */
/* loaded from: classes.dex */
public class MediaSessionManagerImplBase implements MediaSessionManager.AbstractC0903a {

    /* renamed from: a */
    private static final String f7353a = "MediaSessionManager";

    /* renamed from: d */
    private static final boolean f7354d = MediaSessionManager.f7345b;

    /* renamed from: e */
    private static final String f7355e = "android.permission.STATUS_BAR_SERVICE";

    /* renamed from: f */
    private static final String f7356f = "android.permission.MEDIA_CONTENT_CONTROL";

    /* renamed from: g */
    private static final String f7357g = "enabled_notification_listeners";

    /* renamed from: b */
    Context f7358b;

    /* renamed from: c */
    ContentResolver f7359c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManagerImplBase(Context context) {
        this.f7358b = context;
        this.f7359c = this.f7358b.getContentResolver();
    }

    @Override // androidx.media.MediaSessionManager.AbstractC0903a
    /* renamed from: a */
    public Context mo36836a() {
        return this.f7358b;
    }

    @Override // androidx.media.MediaSessionManager.AbstractC0903a
    /* renamed from: a */
    public boolean mo36835a(@NonNull MediaSessionManager.AbstractC0905c cVar) {
        try {
            if (this.f7358b.getPackageManager().getApplicationInfo(cVar.mo36832a(), 0).uid == cVar.mo36830c()) {
                return m36834a(cVar, f7355e) || m36834a(cVar, f7356f) || cVar.mo36830c() == 1000 || m36833b(cVar);
            }
            if (f7354d) {
                Log.d(f7353a, "Package name " + cVar.mo36832a() + " doesn't match with the uid " + cVar.mo36830c());
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            if (f7354d) {
                Log.d(f7353a, "Package " + cVar.mo36832a() + " doesn't exist");
            }
            return false;
        }
    }

    /* renamed from: a */
    private boolean m36834a(MediaSessionManager.AbstractC0905c cVar, String str) {
        return cVar.mo36831b() < 0 ? this.f7358b.getPackageManager().checkPermission(str, cVar.mo36832a()) == 0 : this.f7358b.checkPermission(str, cVar.mo36831b(), cVar.mo36830c()) == 0;
    }

    /* renamed from: b */
    boolean m36833b(@NonNull MediaSessionManager.AbstractC0905c cVar) {
        String string = Settings.Secure.getString(this.f7359c, f7357g);
        if (string != null) {
            for (String str : string.split(":")) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(cVar.mo36832a())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: MediaSessionManagerImplBase.java */
    /* renamed from: androidx.media.l$a */
    /* loaded from: classes.dex */
    static class C0907a implements MediaSessionManager.AbstractC0905c {

        /* renamed from: a */
        private String f7360a;

        /* renamed from: b */
        private int f7361b;

        /* renamed from: c */
        private int f7362c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0907a(String str, int i, int i2) {
            this.f7360a = str;
            this.f7361b = i;
            this.f7362c = i2;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0905c
        /* renamed from: a */
        public String mo36832a() {
            return this.f7360a;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0905c
        /* renamed from: b */
        public int mo36831b() {
            return this.f7361b;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0905c
        /* renamed from: c */
        public int mo36830c() {
            return this.f7362c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0907a)) {
                return false;
            }
            C0907a aVar = (C0907a) obj;
            return TextUtils.equals(this.f7360a, aVar.f7360a) && this.f7361b == aVar.f7361b && this.f7362c == aVar.f7362c;
        }

        public int hashCode() {
            return ObjectsCompat.m39345a(this.f7360a, Integer.valueOf(this.f7361b), Integer.valueOf(this.f7362c));
        }
    }
}
