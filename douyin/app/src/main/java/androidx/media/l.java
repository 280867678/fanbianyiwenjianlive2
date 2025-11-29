package androidx.media;

import android.content.ComponentName;
import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.PackageManager;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.i.e;
import androidx.media.i;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MediaSessionManagerImplBase.java */
/* loaded from: classes.dex */
public class l implements i.a {

    /* renamed from: c  reason: collision with root package name */
    private static final String f1501c = "MediaSessionManager";

    /* renamed from: d  reason: collision with root package name */
    private static final boolean f1502d = i.f1495c;
    private static final String e = "android.permission.STATUS_BAR_SERVICE";
    private static final String f = "android.permission.MEDIA_CONTENT_CONTROL";
    private static final String g = "enabled_notification_listeners";

    /* renamed from: a  reason: collision with root package name */
    Context f1503a;

    /* renamed from: b  reason: collision with root package name */
    ContentResolver f1504b;

    /* compiled from: MediaSessionManagerImplBase.java */
    /* loaded from: classes.dex */
    static class a implements i.c {

        /* renamed from: a  reason: collision with root package name */
        private String f1505a;

        /* renamed from: b  reason: collision with root package name */
        private int f1506b;

        /* renamed from: c  reason: collision with root package name */
        private int f1507c;

        /* JADX INFO: Access modifiers changed from: package-private */
        public a(String str, int i, int i2) {
            this.f1505a = str;
            this.f1506b = i;
            this.f1507c = i2;
        }

        @Override // androidx.media.i.c
        public int a() {
            return this.f1507c;
        }

        @Override // androidx.media.i.c
        public int b() {
            return this.f1506b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return TextUtils.equals(this.f1505a, aVar.f1505a) && this.f1506b == aVar.f1506b && this.f1507c == aVar.f1507c;
        }

        @Override // androidx.media.i.c
        public String getPackageName() {
            return this.f1505a;
        }

        public int hashCode() {
            return e.a(this.f1505a, Integer.valueOf(this.f1506b), Integer.valueOf(this.f1507c));
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public l(Context context) {
        this.f1503a = context;
        this.f1504b = this.f1503a.getContentResolver();
    }

    @Override // androidx.media.i.a
    public boolean a(@NonNull i.c cVar) {
        try {
            if (this.f1503a.getPackageManager().getApplicationInfo(cVar.getPackageName(), 0).uid == cVar.a()) {
                return a(cVar, e) || a(cVar, f) || cVar.a() == 1000 || b(cVar);
            }
            if (f1502d) {
                Log.d(f1501c, "Package name " + cVar.getPackageName() + " doesn't match with the uid " + cVar.a());
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            if (f1502d) {
                Log.d(f1501c, "Package " + cVar.getPackageName() + " doesn't exist");
            }
            return false;
        }
    }

    boolean b(@NonNull i.c cVar) {
        String string = Settings.Secure.getString(this.f1504b, g);
        if (string != null) {
            for (String str : string.split(":")) {
                ComponentName unflattenFromString = ComponentName.unflattenFromString(str);
                if (unflattenFromString != null && unflattenFromString.getPackageName().equals(cVar.getPackageName())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // androidx.media.i.a
    public Context getContext() {
        return this.f1503a;
    }

    private boolean a(i.c cVar, String str) {
        return cVar.b() < 0 ? this.f1503a.getPackageManager().checkPermission(str, cVar.getPackageName()) == 0 : this.f1503a.checkPermission(str, cVar.b(), cVar.a()) == 0;
    }
}
