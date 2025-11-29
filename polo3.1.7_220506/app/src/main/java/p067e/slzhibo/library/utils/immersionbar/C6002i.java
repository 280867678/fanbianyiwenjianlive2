package p067e.slzhibo.library.utils.immersionbar;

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
/* renamed from: e.t.a.i.j0.i */
/* loaded from: classes2.dex */
public final class C6002i extends ContentObserver {

    /* renamed from: a */
    public ArrayList<AbstractC6009n> f20168a;

    /* renamed from: b */
    public Application f20169b;

    /* renamed from: c */
    public Boolean f20170c;

    /* compiled from: NavigationBarObserver.java */
    /* renamed from: e.t.a.i.j0.i$b */
    /* loaded from: classes2.dex */
    public static class C6004b {

        /* renamed from: a */
        public static final C6002i f20171a = new C6002i();
    }

    /* renamed from: a */
    public static C6002i m1432a() {
        return C6004b.f20171a;
    }

    public void addOnNavigationBarListener(AbstractC6009n nVar) {
        if (nVar != null) {
            if (this.f20168a == null) {
                this.f20168a = new ArrayList<>();
            }
            if (!this.f20168a.contains(nVar)) {
                this.f20168a.add(nVar);
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractC6009n> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f20169b) != null && application.getContentResolver() != null && (arrayList = this.f20168a) != null && !arrayList.isEmpty()) {
            if (C6006k.m1404k()) {
                i = Settings.Global.getInt(this.f20169b.getContentResolver(), "force_fsg_nav_bar", 0);
            } else if (!C6006k.m1410e()) {
                i = 0;
            } else if (C6006k.m1407h() || Build.VERSION.SDK_INT < 21) {
                i = Settings.System.getInt(this.f20169b.getContentResolver(), "navigationbar_is_min", 0);
            } else {
                i = Settings.Global.getInt(this.f20169b.getContentResolver(), "navigationbar_is_min", 0);
            }
            Iterator<AbstractC6009n> it = this.f20168a.iterator();
            while (it.hasNext()) {
                AbstractC6009n next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public void removeOnNavigationBarListener(AbstractC6009n nVar) {
        ArrayList<AbstractC6009n> arrayList;
        if (nVar != null && (arrayList = this.f20168a) != null) {
            arrayList.remove(nVar);
        }
    }

    public C6002i() {
        super(new Handler(Looper.getMainLooper()));
        this.f20170c = false;
    }

    /* renamed from: a */
    public void m1431a(Application application) {
        Application application2;
        this.f20169b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f20169b) != null && application2.getContentResolver() != null && !this.f20170c.booleanValue()) {
            Uri uri = null;
            if (C6006k.m1404k()) {
                uri = Settings.Global.getUriFor("force_fsg_nav_bar");
            } else if (C6006k.m1410e()) {
                if (C6006k.m1407h() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor("navigationbar_is_min");
                } else {
                    uri = Settings.Global.getUriFor("navigationbar_is_min");
                }
            }
            if (uri != null) {
                this.f20169b.getContentResolver().registerContentObserver(uri, true, this);
                this.f20170c = true;
            }
        }
    }
}
