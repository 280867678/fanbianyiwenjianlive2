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
public final class C5156f extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractRunnableC5163i> f19890a;

    /* renamed from: b */
    private Application f19891b;

    /* renamed from: c */
    private Boolean f19892c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.f$b */
    /* loaded from: classes.dex */
    public static class C5158b {

        /* renamed from: a */
        private static final C5156f f19893a = new C5156f();
    }

    private C5156f() {
        super(new Handler(Looper.getMainLooper()));
        this.f19892c = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C5156f m9366b() {
        return C5158b.f19893a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void m9367a(AbstractRunnableC5163i abstractRunnableC5163i) {
        if (abstractRunnableC5163i == null) {
            return;
        }
        if (this.f19890a == null) {
            this.f19890a = new ArrayList<>();
        }
        if (this.f19890a.contains(abstractRunnableC5163i)) {
            return;
        }
        this.f19890a.add(abstractRunnableC5163i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void m9365c(Application application) {
        Uri uriFor;
        this.f19891b = application;
        if (Build.VERSION.SDK_INT < 17 || application == null || application.getContentResolver() == null || this.f19892c.booleanValue() || (uriFor = Settings.System.getUriFor("navigationbar_is_min")) == null) {
            return;
        }
        this.f19891b.getContentResolver().registerContentObserver(uriFor, true, this);
        this.f19892c = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void m9364d(AbstractRunnableC5163i abstractRunnableC5163i) {
        ArrayList<AbstractRunnableC5163i> arrayList;
        if (abstractRunnableC5163i == null || (arrayList = this.f19890a) == null) {
            return;
        }
        arrayList.remove(abstractRunnableC5163i);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractRunnableC5163i> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT < 17 || (application = this.f19891b) == null || application.getContentResolver() == null || (arrayList = this.f19890a) == null || arrayList.isEmpty()) {
            return;
        }
        int i = Settings.System.getInt(this.f19891b.getContentResolver(), "navigationbar_is_min", 0);
        Iterator<AbstractRunnableC5163i> it = this.f19890a.iterator();
        while (it.hasNext()) {
            AbstractRunnableC5163i next = it.next();
            boolean z2 = true;
            if (i == 1) {
                z2 = false;
            }
            next.mo9254a(z2);
        }
    }
}
