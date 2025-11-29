package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.p029h.ObjectsCompat;
import androidx.media.MediaSessionManager;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: androidx.media.l */
/* loaded from: classes.dex */
public class MediaSessionManagerImplBase implements MediaSessionManager.AbstractC0777a {

    /* renamed from: a */
    private static final String f5910a = "MediaSessionManager";

    /* renamed from: d */
    private static final boolean f5911d = MediaSessionManager.f5902b;

    /* renamed from: e */
    private static final String f5912e = "android.permission.STATUS_BAR_SERVICE";

    /* renamed from: f */
    private static final String f5913f = "android.permission.MEDIA_CONTENT_CONTROL";

    /* renamed from: g */
    private static final String f5914g = "enabled_notification_listeners";

    /* renamed from: b */
    Context f5915b;

    /* renamed from: c */
    ContentResolver f5916c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public MediaSessionManagerImplBase(Context context) {
        this.f5915b = context;
        this.f5916c = this.f5915b.getContentResolver();
    }

    @Override // androidx.media.MediaSessionManager.AbstractC0777a
    /* renamed from: a */
    public Context mo33138a() {
        return this.f5915b;
    }

    @Override // androidx.media.MediaSessionManager.AbstractC0777a
    /* renamed from: a */
    public boolean mo33137a(@NonNull MediaSessionManager.AbstractC0779c cVar) {
        try {
            if (this.f5915b.getPackageManager().getApplicationInfo(cVar.mo33134a(), 0).uid == cVar.mo33132c()) {
                return m33136a(cVar, f5912e) || m33136a(cVar, f5913f) || cVar.mo33132c() == 1000 || m33135b(cVar);
            }
            if (f5911d) {
                Log.d(f5910a, "Package name " + cVar.mo33134a() + " doesn't match with the uid " + cVar.mo33132c());
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            if (f5911d) {
                Log.d(f5910a, "Package " + cVar.mo33134a() + " doesn't exist");
            }
            return false;
        }
    }

    /* renamed from: a */
    private boolean m33136a(MediaSessionManager.AbstractC0779c cVar, String str) {
        return cVar.mo33133b() < 0 ? this.f5915b.getPackageManager().checkPermission(str, cVar.mo33134a()) == 0 : this.f5915b.checkPermission(str, cVar.mo33133b(), cVar.mo33132c()) == 0;
    }

    /* renamed from: b */
    boolean m33135b(@NonNull MediaSessionManager.AbstractC0779c cVar) {
        String string = Settings.Secure.getString(this.f5916c, f5914g);
        if (string != null) {
            for (String str : string.split(":")) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(cVar.mo33134a())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* compiled from: MediaSessionManagerImplBase.java */
    /* renamed from: androidx.media.l$a */
    /* loaded from: classes.dex */
    static class C0781a implements MediaSessionManager.AbstractC0779c {

        /* renamed from: a */
        private String f5917a;

        /* renamed from: b */
        private int f5918b;

        /* renamed from: c */
        private int f5919c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public C0781a(String str, int i, int i2) {
            this.f5917a = str;
            this.f5918b = i;
            this.f5919c = i2;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0779c
        /* renamed from: a */
        public String mo33134a() {
            return this.f5917a;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0779c
        /* renamed from: b */
        public int mo33133b() {
            return this.f5918b;
        }

        @Override // androidx.media.MediaSessionManager.AbstractC0779c
        /* renamed from: c */
        public int mo33132c() {
            return this.f5919c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0781a)) {
                return false;
            }
            C0781a aVar = (C0781a) obj;
            return TextUtils.equals(this.f5917a, aVar.f5917a) && this.f5918b == aVar.f5918b && this.f5919c == aVar.f5919c;
        }

        public int hashCode() {
            return ObjectsCompat.m35570a(this.f5917a, Integer.valueOf(this.f5918b), Integer.valueOf(this.f5919c));
        }
    }
}
