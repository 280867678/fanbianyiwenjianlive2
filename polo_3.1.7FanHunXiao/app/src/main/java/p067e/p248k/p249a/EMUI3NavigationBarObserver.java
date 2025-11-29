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

/* renamed from: e.k.a.e */
/* loaded from: classes.dex */
public final class EMUI3NavigationBarObserver extends ContentObserver {

    /* renamed from: a */
    public ArrayList<ImmersionCallback> f17082a;

    /* renamed from: b */
    public Application f17083b;

    /* renamed from: c */
    public Boolean f17084c;

    /* compiled from: EMUI3NavigationBarObserver.java */
    /* renamed from: e.k.a.e$b */
    /* loaded from: classes.dex */
    public static class C4699b {

        /* renamed from: a */
        public static final EMUI3NavigationBarObserver f17085a = new EMUI3NavigationBarObserver();
    }

    /* renamed from: a */
    public static EMUI3NavigationBarObserver m5116a() {
        return C4699b.f17085a;
    }

    /* renamed from: b */
    public void m5113b(ImmersionCallback hVar) {
        ArrayList<ImmersionCallback> arrayList;
        if (hVar != null && (arrayList = this.f17082a) != null) {
            arrayList.remove(hVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<ImmersionCallback> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f17083b) != null && application.getContentResolver() != null && (arrayList = this.f17082a) != null && !arrayList.isEmpty()) {
            int i = Settings.System.getInt(this.f17083b.getContentResolver(), "navigationbar_is_min", 0);
            Iterator<ImmersionCallback> it = this.f17082a.iterator();
            while (it.hasNext()) {
                ImmersionCallback next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public EMUI3NavigationBarObserver() {
        super(new Handler(Looper.getMainLooper()));
        this.f17084c = false;
    }

    /* renamed from: a */
    public void m5115a(Application application) {
        Application application2;
        Uri uriFor;
        this.f17083b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f17083b) != null && application2.getContentResolver() != null && !this.f17084c.booleanValue() && (uriFor = Settings.System.getUriFor("navigationbar_is_min")) != null) {
            this.f17083b.getContentResolver().registerContentObserver(uriFor, true, this);
            this.f17084c = true;
        }
    }

    /* renamed from: a */
    public void m5114a(ImmersionCallback hVar) {
        if (hVar != null) {
            if (this.f17082a == null) {
                this.f17082a = new ArrayList<>();
            }
            if (!this.f17082a.contains(hVar)) {
                this.f17082a.add(hVar);
            }
        }
    }
}
