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

/* compiled from: EMUI3NavigationBarObserver.java */
/* renamed from: e.t.a.i.j0.e */
/* loaded from: classes2.dex */
public final class C5996e extends ContentObserver {

    /* renamed from: a */
    public ArrayList<AbstractRunnableC6000g> f20149a;

    /* renamed from: b */
    public Application f20150b;

    /* renamed from: c */
    public Boolean f20151c;

    /* compiled from: EMUI3NavigationBarObserver.java */
    /* renamed from: e.t.a.i.j0.e$b */
    /* loaded from: classes2.dex */
    public static class C5998b {

        /* renamed from: a */
        public static final C5996e f20152a = new C5996e();
    }

    /* renamed from: a */
    public static C5996e m1446a() {
        return C5998b.f20152a;
    }

    /* renamed from: b */
    public void m1443b(AbstractRunnableC6000g gVar) {
        ArrayList<AbstractRunnableC6000g> arrayList;
        if (gVar != null && (arrayList = this.f20149a) != null) {
            arrayList.remove(gVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractRunnableC6000g> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f20150b) != null && application.getContentResolver() != null && (arrayList = this.f20149a) != null && !arrayList.isEmpty()) {
            int i = Settings.System.getInt(this.f20150b.getContentResolver(), "navigationbar_is_min", 0);
            Iterator<AbstractRunnableC6000g> it = this.f20149a.iterator();
            while (it.hasNext()) {
                AbstractRunnableC6000g next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.onNavigationBarChange(z2);
            }
        }
    }

    public C5996e() {
        super(new Handler(Looper.getMainLooper()));
        this.f20151c = false;
    }

    /* renamed from: a */
    public void m1445a(Application application) {
        Application application2;
        Uri uriFor;
        this.f20150b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f20150b) != null && application2.getContentResolver() != null && !this.f20151c.booleanValue() && (uriFor = Settings.System.getUriFor("navigationbar_is_min")) != null) {
            this.f20150b.getContentResolver().registerContentObserver(uriFor, true, this);
            this.f20151c = true;
        }
    }

    /* renamed from: a */
    public void m1444a(AbstractRunnableC6000g gVar) {
        if (gVar != null) {
            if (this.f20149a == null) {
                this.f20149a = new ArrayList<>();
            }
            if (!this.f20149a.contains(gVar)) {
                this.f20149a.add(gVar);
            }
        }
    }
}
