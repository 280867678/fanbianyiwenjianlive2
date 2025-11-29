package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.gyf.immersionbar.k */
/* loaded from: classes4.dex */
final class C7537k extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractC7543o> f25235a;

    /* renamed from: b */
    private Application f25236b;

    /* renamed from: c */
    private Boolean f25237c;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C7537k m44646a() {
        return C7539a.f25238a;
    }

    private C7537k() {
        super(new Handler(Looper.getMainLooper()));
        this.f25237c = false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m44645a(Application application) {
        Application application2;
        this.f25236b = application;
        if (Build.VERSION.SDK_INT >= 17 && (application2 = this.f25236b) != null && application2.getContentResolver() != null && !this.f25237c.booleanValue()) {
            Uri uri = null;
            if (C7541m.m44633a()) {
                uri = Settings.Global.getUriFor("force_fsg_nav_bar");
            } else if (C7541m.m44629d()) {
                if (C7541m.m44625h() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor("navigationbar_is_min");
                } else {
                    uri = Settings.Global.getUriFor("navigationbar_is_min");
                }
            }
            if (uri != null) {
                this.f25236b.getContentResolver().registerContentObserver(uri, true, this);
                this.f25237c = true;
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractC7543o> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.f25236b) != null && application.getContentResolver() != null && (arrayList = this.f25235a) != null && !arrayList.isEmpty()) {
            if (C7541m.m44633a()) {
                i = Settings.Global.getInt(this.f25236b.getContentResolver(), "force_fsg_nav_bar", 0);
            } else if (!C7541m.m44629d()) {
                i = 0;
            } else if (C7541m.m44625h() || Build.VERSION.SDK_INT < 21) {
                i = Settings.System.getInt(this.f25236b.getContentResolver(), "navigationbar_is_min", 0);
            } else {
                i = Settings.Global.getInt(this.f25236b.getContentResolver(), "navigationbar_is_min", 0);
            }
            Iterator<AbstractC7543o> it2 = this.f25235a.iterator();
            while (it2.hasNext()) {
                AbstractC7543o next = it2.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.mo44618n(z2);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void addOnNavigationBarListener(AbstractC7543o oVar) {
        if (oVar != null) {
            if (this.f25235a == null) {
                this.f25235a = new ArrayList<>();
            }
            if (!this.f25235a.contains(oVar)) {
                this.f25235a.add(oVar);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void removeOnNavigationBarListener(AbstractC7543o oVar) {
        ArrayList<AbstractC7543o> arrayList;
        if (oVar != null && (arrayList = this.f25235a) != null) {
            arrayList.remove(oVar);
        }
    }

    /* renamed from: com.gyf.immersionbar.k$a */
    /* loaded from: classes4.dex */
    private static class C7539a {

        /* renamed from: a */
        private static final C7537k f25238a = new C7537k();

        private C7539a() {
        }
    }
}
