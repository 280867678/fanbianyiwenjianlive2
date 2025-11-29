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

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.gyf.immersionbar.k */
/* loaded from: classes.dex */
public final class C5165k extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractC5172p> f19941a;

    /* renamed from: b */
    private Application f19942b;

    /* renamed from: c */
    private Boolean f19943c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.k$b */
    /* loaded from: classes.dex */
    public static class C5167b {

        /* renamed from: a */
        private static final C5165k f19944a = new C5165k();
    }

    private C5165k() {
        super(new Handler(Looper.getMainLooper()));
        this.f19943c = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C5165k m9283a() {
        return C5167b.f19944a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m9282b(Application application) {
        this.f19942b = application;
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || application == null || application.getContentResolver() == null || this.f19943c.booleanValue()) {
            return;
        }
        Uri uri = null;
        if (C5169m.m9257l()) {
            uri = Settings.Global.getUriFor("force_fsg_nav_bar");
        } else if (C5169m.m9263f()) {
            uri = (C5169m.m9260i() || i < 21) ? Settings.System.getUriFor("navigationbar_is_min") : Settings.Global.getUriFor("navigationbar_is_min");
        }
        if (uri == null) {
            return;
        }
        this.f19942b.getContentResolver().registerContentObserver(uri, true, this);
        this.f19943c = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m9281c(AbstractC5172p abstractC5172p) {
        ArrayList<AbstractC5172p> arrayList;
        if (abstractC5172p == null || (arrayList = this.f19941a) == null) {
            return;
        }
        arrayList.remove(abstractC5172p);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractC5172p> arrayList;
        super.onChange(z);
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || (application = this.f19942b) == null || application.getContentResolver() == null || (arrayList = this.f19941a) == null || arrayList.isEmpty()) {
            return;
        }
        int i2 = C5169m.m9257l() ? Settings.Global.getInt(this.f19942b.getContentResolver(), "force_fsg_nav_bar", 0) : C5169m.m9263f() ? (C5169m.m9260i() || i < 21) ? Settings.System.getInt(this.f19942b.getContentResolver(), "navigationbar_is_min", 0) : Settings.Global.getInt(this.f19942b.getContentResolver(), "navigationbar_is_min", 0) : 0;
        Iterator<AbstractC5172p> it = this.f19941a.iterator();
        while (it.hasNext()) {
            AbstractC5172p next = it.next();
            boolean z2 = true;
            if (i2 == 1) {
                z2 = false;
            }
            next.mo9254a(z2);
        }
    }
}
