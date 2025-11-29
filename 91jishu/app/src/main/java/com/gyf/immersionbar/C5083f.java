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
/* renamed from: com.gyf.immersionbar.f */
/* loaded from: classes.dex */
public final class C5083f extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractRunnableC5090i> f19717a;

    /* renamed from: b */
    private Application f19718b;

    /* renamed from: c */
    private Boolean f19719c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.f$b */
    /* loaded from: classes.dex */
    public static class C5085b {

        /* renamed from: a */
        private static final C5083f f19720a = new C5083f();
    }

    private C5083f() {
        super(new Handler(Looper.getMainLooper()));
        this.f19719c = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C5083f m8456b() {
        return C5085b.f19720a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m8457a(AbstractRunnableC5090i abstractRunnableC5090i) {
        if (abstractRunnableC5090i == null) {
            return;
        }
        if (this.f19717a == null) {
            this.f19717a = new ArrayList<>();
        }
        if (this.f19717a.contains(abstractRunnableC5090i)) {
            return;
        }
        this.f19717a.add(abstractRunnableC5090i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m8455c(Application application) {
        Uri uriFor;
        this.f19718b = application;
        if (Build.VERSION.SDK_INT < 17 || application == null || application.getContentResolver() == null || this.f19719c.booleanValue() || (uriFor = Settings.System.getUriFor("navigationbar_is_min")) == null) {
            return;
        }
        this.f19718b.getContentResolver().registerContentObserver(uriFor, true, this);
        this.f19719c = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m8454d(AbstractRunnableC5090i abstractRunnableC5090i) {
        ArrayList<AbstractRunnableC5090i> arrayList;
        if (abstractRunnableC5090i == null || (arrayList = this.f19717a) == null) {
            return;
        }
        arrayList.remove(abstractRunnableC5090i);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractRunnableC5090i> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT < 17 || (application = this.f19718b) == null || application.getContentResolver() == null || (arrayList = this.f19717a) == null || arrayList.isEmpty()) {
            return;
        }
        int i = Settings.System.getInt(this.f19718b.getContentResolver(), "navigationbar_is_min", 0);
        Iterator<AbstractRunnableC5090i> it = this.f19717a.iterator();
        while (it.hasNext()) {
            AbstractRunnableC5090i next = it.next();
            boolean z2 = true;
            if (i == 1) {
                z2 = false;
            }
            next.mo8344a(z2);
        }
    }
}
