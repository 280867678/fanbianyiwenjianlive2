package e.k.a;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: EMUI3NavigationBarObserver.java */
/* loaded from: classes.dex */
public final class e extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<h> f11406a;

    /* renamed from: b  reason: collision with root package name */
    public Application f11407b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f11408c;

    /* compiled from: EMUI3NavigationBarObserver.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final e f11409a = new e();
    }

    public static e a() {
        return b.f11409a;
    }

    public void b(h hVar) {
        ArrayList<h> arrayList;
        if (hVar != null && (arrayList = this.f11406a) != null) {
            arrayList.remove(hVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<h> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f11407b) != null && application.getContentResolver() != null && (arrayList = this.f11406a) != null && !arrayList.isEmpty()) {
            int i2 = Settings.System.getInt(this.f11407b.getContentResolver(), "navigationbar_is_min", 0);
            Iterator<h> it = this.f11406a.iterator();
            while (it.hasNext()) {
                h next = it.next();
                boolean z2 = true;
                if (i2 == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public e() {
        super(new Handler(Looper.getMainLooper()));
        this.f11408c = false;
    }

    public void a(Application application) {
        Application application2;
        Uri uriFor;
        this.f11407b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f11407b) != null && application2.getContentResolver() != null && !this.f11408c.booleanValue() && (uriFor = Settings.System.getUriFor("navigationbar_is_min")) != null) {
            this.f11407b.getContentResolver().registerContentObserver(uriFor, true, this);
            this.f11408c = true;
        }
    }

    public void a(h hVar) {
        if (hVar != null) {
            if (this.f11406a == null) {
                this.f11406a = new ArrayList<>();
            }
            if (!this.f11406a.contains(hVar)) {
                this.f11406a.add(hVar);
            }
        }
    }
}
