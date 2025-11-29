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

/* compiled from: EMUI3NavigationBarObserver.java */
/* loaded from: classes2.dex */
public final class e extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    public ArrayList<g> f13915a;

    /* renamed from: b  reason: collision with root package name */
    public Application f13916b;

    /* renamed from: c  reason: collision with root package name */
    public Boolean f13917c;

    /* compiled from: EMUI3NavigationBarObserver.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        public static final e f13918a = new e();
    }

    public static e a() {
        return b.f13918a;
    }

    public void b(g gVar) {
        ArrayList<g> arrayList;
        if (gVar != null && (arrayList = this.f13915a) != null) {
            arrayList.remove(gVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<g> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f13916b) != null && application.getContentResolver() != null && (arrayList = this.f13915a) != null && !arrayList.isEmpty()) {
            int i2 = Settings.System.getInt(this.f13916b.getContentResolver(), "navigationbar_is_min", 0);
            Iterator<g> it = this.f13915a.iterator();
            while (it.hasNext()) {
                g next = it.next();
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
        this.f13917c = false;
    }

    public void a(Application application) {
        Application application2;
        Uri uriFor;
        this.f13916b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f13916b) != null && application2.getContentResolver() != null && !this.f13917c.booleanValue() && (uriFor = Settings.System.getUriFor("navigationbar_is_min")) != null) {
            this.f13916b.getContentResolver().registerContentObserver(uriFor, true, this);
            this.f13917c = true;
        }
    }

    public void a(g gVar) {
        if (gVar != null) {
            if (this.f13915a == null) {
                this.f13915a = new ArrayList<>();
            }
            if (!this.f13915a.contains(gVar)) {
                this.f13915a.add(gVar);
            }
        }
    }
}
