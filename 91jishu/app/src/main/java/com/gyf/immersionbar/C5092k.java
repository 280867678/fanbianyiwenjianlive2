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
public final class C5092k extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractC5099p> f19768a;

    /* renamed from: b */
    private Application f19769b;

    /* renamed from: c */
    private Boolean f19770c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.k$b */
    /* loaded from: classes.dex */
    public static class C5094b {

        /* renamed from: a */
        private static final C5092k f19771a = new C5092k();
    }

    private C5092k() {
        super(new Handler(Looper.getMainLooper()));
        this.f19770c = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C5092k m8373a() {
        return C5094b.f19771a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void m8372b(Application application) {
        this.f19769b = application;
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || application == null || application.getContentResolver() == null || this.f19770c.booleanValue()) {
            return;
        }
        Uri uri = null;
        if (C5096m.m8347l()) {
            uri = Settings.Global.getUriFor("force_fsg_nav_bar");
        } else if (C5096m.m8353f()) {
            uri = (C5096m.m8350i() || i < 21) ? Settings.System.getUriFor("navigationbar_is_min") : Settings.Global.getUriFor("navigationbar_is_min");
        }
        if (uri == null) {
            return;
        }
        this.f19769b.getContentResolver().registerContentObserver(uri, true, this);
        this.f19770c = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m8371c(AbstractC5099p abstractC5099p) {
        ArrayList<AbstractC5099p> arrayList;
        if (abstractC5099p == null || (arrayList = this.f19768a) == null) {
            return;
        }
        arrayList.remove(abstractC5099p);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractC5099p> arrayList;
        super.onChange(z);
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || (application = this.f19769b) == null || application.getContentResolver() == null || (arrayList = this.f19768a) == null || arrayList.isEmpty()) {
            return;
        }
        int i2 = C5096m.m8347l() ? Settings.Global.getInt(this.f19769b.getContentResolver(), "force_fsg_nav_bar", 0) : C5096m.m8353f() ? (C5096m.m8350i() || i < 21) ? Settings.System.getInt(this.f19769b.getContentResolver(), "navigationbar_is_min", 0) : Settings.Global.getInt(this.f19769b.getContentResolver(), "navigationbar_is_min", 0) : 0;
        Iterator<AbstractC5099p> it = this.f19768a.iterator();
        while (it.hasNext()) {
            AbstractC5099p next = it.next();
            boolean z2 = true;
            if (i2 == 1) {
                z2 = false;
            }
            next.mo8344a(z2);
        }
    }
}
