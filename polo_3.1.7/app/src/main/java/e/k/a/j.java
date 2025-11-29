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

/* compiled from: NavigationBarObserver.java */
/* loaded from: classes.dex */
public final class j extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<o> f11435a;

    /* renamed from: b  reason: collision with root package name */
    public Application f11436b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f11437c;

    /* compiled from: NavigationBarObserver.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final j f11438a = new j();
    }

    public static j a() {
        return b.f11438a;
    }

    public void addOnNavigationBarListener(o oVar) {
        if (oVar != null) {
            if (this.f11435a == null) {
                this.f11435a = new ArrayList<>();
            }
            if (!this.f11435a.contains(oVar)) {
                this.f11435a.add(oVar);
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<o> arrayList;
        int i2;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f11436b) != null && application.getContentResolver() != null && (arrayList = this.f11435a) != null && !arrayList.isEmpty()) {
            if (l.k()) {
                i2 = Settings.Global.getInt(this.f11436b.getContentResolver(), "force_fsg_nav_bar", 0);
            } else if (!l.e()) {
                i2 = 0;
            } else if (l.h() || Build.VERSION.SDK_INT < 21) {
                i2 = Settings.System.getInt(this.f11436b.getContentResolver(), "navigationbar_is_min", 0);
            } else {
                i2 = Settings.Global.getInt(this.f11436b.getContentResolver(), "navigationbar_is_min", 0);
            }
            Iterator<o> it = this.f11435a.iterator();
            while (it.hasNext()) {
                o next = it.next();
                boolean z2 = true;
                if (i2 == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public void removeOnNavigationBarListener(o oVar) {
        ArrayList<o> arrayList;
        if (oVar != null && (arrayList = this.f11435a) != null) {
            arrayList.remove(oVar);
        }
    }

    public j() {
        super(new Handler(Looper.getMainLooper()));
        this.f11437c = false;
    }

    public void a(Application application) {
        Application application2;
        this.f11436b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f11436b) != null && application2.getContentResolver() != null && !this.f11437c.booleanValue()) {
            Uri uri = null;
            if (l.k()) {
                uri = Settings.Global.getUriFor("force_fsg_nav_bar");
            } else if (l.e()) {
                if (l.h() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor("navigationbar_is_min");
                } else {
                    uri = Settings.Global.getUriFor("navigationbar_is_min");
                }
            }
            if (uri != null) {
                this.f11436b.getContentResolver().registerContentObserver(uri, true, this);
                this.f11437c = true;
            }
        }
    }
}
