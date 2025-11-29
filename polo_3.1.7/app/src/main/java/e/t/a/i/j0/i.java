package e.t.a.i.j0;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: NavigationBarObserver.java */
/* loaded from: classes2.dex */
public final class i extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<n> f13931a;

    /* renamed from: b  reason: collision with root package name */
    public Application f13932b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f13933c;

    /* compiled from: NavigationBarObserver.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final i f13934a = new i();
    }

    public static i a() {
        return b.f13934a;
    }

    public void addOnNavigationBarListener(n nVar) {
        if (nVar != null) {
            if (this.f13931a == null) {
                this.f13931a = new ArrayList<>();
            }
            if (!this.f13931a.contains(nVar)) {
                this.f13931a.add(nVar);
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<n> arrayList;
        int i2;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f13932b) != null && application.getContentResolver() != null && (arrayList = this.f13931a) != null && !arrayList.isEmpty()) {
            if (k.k()) {
                i2 = Settings.Global.getInt(this.f13932b.getContentResolver(), "force_fsg_nav_bar", 0);
            } else if (!k.e()) {
                i2 = 0;
            } else if (k.h() || Build.VERSION.SDK_INT < 21) {
                i2 = Settings.System.getInt(this.f13932b.getContentResolver(), "navigationbar_is_min", 0);
            } else {
                i2 = Settings.Global.getInt(this.f13932b.getContentResolver(), "navigationbar_is_min", 0);
            }
            Iterator<n> it = this.f13931a.iterator();
            while (it.hasNext()) {
                n next = it.next();
                boolean z2 = true;
                if (i2 == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public void removeOnNavigationBarListener(n nVar) {
        ArrayList<n> arrayList;
        if (nVar != null && (arrayList = this.f13931a) != null) {
            arrayList.remove(nVar);
        }
    }

    public i() {
        super(new Handler(Looper.getMainLooper()));
        this.f13933c = false;
    }

    public void a(Application application) {
        Application application2;
        this.f13932b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f13932b) != null && application2.getContentResolver() != null && !this.f13933c.booleanValue()) {
            Uri uri = null;
            if (k.k()) {
                uri = Settings.Global.getUriFor("force_fsg_nav_bar");
            } else if (k.e()) {
                if (k.h() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor("navigationbar_is_min");
                } else {
                    uri = Settings.Global.getUriFor("navigationbar_is_min");
                }
            }
            if (uri != null) {
                this.f13932b.getContentResolver().registerContentObserver(uri, true, this);
                this.f13933c = true;
            }
        }
    }
}
