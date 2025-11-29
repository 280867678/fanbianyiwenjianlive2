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
public final class C5067k extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractC5074p> f19755a;

    /* renamed from: b */
    private Application f19756b;

    /* renamed from: c */
    private Boolean f19757c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.k$b */
    /* loaded from: classes.dex */
    public static class C5069b {

        /* renamed from: a */
        private static final C5067k f19758a = new C5067k();
    }

    private C5067k() {
        super(new Handler(Looper.getMainLooper()));
        this.f19757c = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public static C5067k m22732a() {
        return C5069b.f19758a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo18471b(Application application) {
        this.f19756b = application;
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || application == null || application.getContentResolver() == null || this.f19757c.booleanValue()) {
            return;
        }
        Uri uri = null;
        if (C5071m.m22758l()) {
            uri = Settings.Global.getUriFor("force_fsg_nav_bar");
        } else if (C5071m.m22752f()) {
            uri = (C5071m.m22755i() || i < 21) ? Settings.System.getUriFor("navigationbar_is_min") : Settings.Global.getUriFor("navigationbar_is_min");
        }
        if (uri == null) {
            return;
        }
        this.f19756b.getContentResolver().registerContentObserver(uri, true, this);
        this.f19757c = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo18472c(AbstractC5074p abstractC5074p) {
        ArrayList<AbstractC5074p> arrayList;
        if (abstractC5074p == null || (arrayList = this.f19755a) == null) {
            return;
        }
        arrayList.remove(abstractC5074p);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractC5074p> arrayList;
        super.onChange(z);
        int i = Build.VERSION.SDK_INT;
        if (i < 17 || (application = this.f19756b) == null || application.getContentResolver() == null || (arrayList = this.f19755a) == null || arrayList.isEmpty()) {
            return;
        }
        int i2 = C5071m.m22758l() ? Settings.Global.getInt(this.f19756b.getContentResolver(), "force_fsg_nav_bar", 0) : C5071m.m22752f() ? (C5071m.m22755i() || i < 21) ? Settings.System.getInt(this.f19756b.getContentResolver(), "navigationbar_is_min", 0) : Settings.Global.getInt(this.f19756b.getContentResolver(), "navigationbar_is_min", 0) : 0;
        Iterator<AbstractC5074p> it = this.f19755a.iterator();
        while (it.hasNext()) {
            AbstractC5074p next = it.next();
            boolean z2 = true;
            if (i2 == 1) {
                z2 = false;
            }
            next.mo18446a(z2);
        }
    }
}
