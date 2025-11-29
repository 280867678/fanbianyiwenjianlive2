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
public final class C5058f extends ContentObserver {

    /* renamed from: a */
    private ArrayList<AbstractRunnableC5065i> f19704a;

    /* renamed from: b */
    private Application f19705b;

    /* renamed from: c */
    private Boolean f19706c;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.gyf.immersionbar.f$b */
    /* loaded from: classes.dex */
    public static class C5060b {

        /* renamed from: a */
        private static final C5058f f19707a = new C5058f();
    }

    private C5058f() {
        super(new Handler(Looper.getMainLooper()));
        this.f19706c = Boolean.FALSE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public static C5058f m22647b() {
        return C5060b.f19707a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public void mo18421a(AbstractRunnableC5065i abstractRunnableC5065i) {
        if (abstractRunnableC5065i == null) {
            return;
        }
        if (this.f19704a == null) {
            this.f19704a = new ArrayList<>();
        }
        if (this.f19704a.contains(abstractRunnableC5065i)) {
            return;
        }
        this.f19704a.add(abstractRunnableC5065i);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: c */
    public void mo18422c(Application application) {
        Uri uriFor;
        this.f19705b = application;
        if (Build.VERSION.SDK_INT < 17 || application == null || application.getContentResolver() == null || this.f19706c.booleanValue() || (uriFor = Settings.System.getUriFor("navigationbar_is_min")) == null) {
            return;
        }
        this.f19705b.getContentResolver().registerContentObserver(uriFor, true, this);
        this.f19706c = Boolean.TRUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: d */
    public void mo18423d(AbstractRunnableC5065i abstractRunnableC5065i) {
        ArrayList<AbstractRunnableC5065i> arrayList;
        if (abstractRunnableC5065i == null || (arrayList = this.f19704a) == null) {
            return;
        }
        arrayList.remove(abstractRunnableC5065i);
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractRunnableC5065i> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT < 17 || (application = this.f19705b) == null || application.getContentResolver() == null || (arrayList = this.f19704a) == null || arrayList.isEmpty()) {
            return;
        }
        int i = Settings.System.getInt(this.f19705b.getContentResolver(), "navigationbar_is_min", 0);
        Iterator<AbstractRunnableC5065i> it = this.f19704a.iterator();
        while (it.hasNext()) {
            AbstractRunnableC5065i next = it.next();
            boolean z2 = true;
            if (i == 1) {
                z2 = false;
            }
            next.mo18446a(z2);
        }
    }
}
