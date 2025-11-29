package p067e.p248k.p249a;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: e.k.a.j */
/* loaded from: classes.dex */
public final class NavigationBarObserver extends ContentObserver {

    /* renamed from: a */
    public ArrayList<OnNavigationBarListener> f17131a;

    /* renamed from: b */
    public Application f17132b;

    /* renamed from: c */
    public Boolean f17133c;

    /* compiled from: NavigationBarObserver.java */
    /* renamed from: e.k.a.j$b */
    /* loaded from: classes.dex */
    public static class C4703b {

        /* renamed from: a */
        public static final NavigationBarObserver f17134a = new NavigationBarObserver();
    }

    /* renamed from: a */
    public static NavigationBarObserver m5035a() {
        return C4703b.f17134a;
    }

    public void addOnNavigationBarListener(OnNavigationBarListener oVar) {
        if (oVar != null) {
            if (this.f17131a == null) {
                this.f17131a = new ArrayList<>();
            }
            if (!this.f17131a.contains(oVar)) {
                this.f17131a.add(oVar);
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<OnNavigationBarListener> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f17132b) != null && application.getContentResolver() != null && (arrayList = this.f17131a) != null && !arrayList.isEmpty()) {
            if (OSUtils.m5010k()) {
                i = Settings.Global.getInt(this.f17132b.getContentResolver(), "force_fsg_nav_bar", 0);
            } else if (!OSUtils.m5016e()) {
                i = 0;
            } else if (OSUtils.m5013h() || Build.VERSION.SDK_INT < 21) {
                i = Settings.System.getInt(this.f17132b.getContentResolver(), "navigationbar_is_min", 0);
            } else {
                i = Settings.Global.getInt(this.f17132b.getContentResolver(), "navigationbar_is_min", 0);
            }
            Iterator<OnNavigationBarListener> it = this.f17131a.iterator();
            while (it.hasNext()) {
                OnNavigationBarListener next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public void removeOnNavigationBarListener(OnNavigationBarListener oVar) {
        ArrayList<OnNavigationBarListener> arrayList;
        if (oVar != null && (arrayList = this.f17131a) != null) {
            arrayList.remove(oVar);
        }
    }

    public NavigationBarObserver() {
        super(new Handler(Looper.getMainLooper()));
        this.f17133c = false;
    }

    /* renamed from: a */
    public void m5034a(Application application) {
        Application application2;
        this.f17132b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f17132b) != null && application2.getContentResolver() != null && !this.f17133c.booleanValue()) {
            Uri uri = null;
            if (OSUtils.m5010k()) {
                uri = Settings.Global.getUriFor("force_fsg_nav_bar");
            } else if (OSUtils.m5016e()) {
                if (OSUtils.m5013h() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor("navigationbar_is_min");
                } else {
                    uri = Settings.Global.getUriFor("navigationbar_is_min");
                }
            }
            if (uri != null) {
                this.f17132b.getContentResolver().registerContentObserver(uri, true, this);
                this.f17133c = true;
            }
        }
    }
}
