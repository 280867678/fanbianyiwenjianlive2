package com.lxj.xpopup.p253c.p254a;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.lxj.xpopup.c.a.a */
/* loaded from: classes2.dex */
public final class NavigationBarObserver extends ContentObserver {

    /* renamed from: a */
    static final String f25623a = "force_fsg_nav_bar";

    /* renamed from: b */
    static final String f25624b = "navigationbar_is_min";

    /* renamed from: c */
    private ArrayList<OnNavigationBarListener> f25625c;

    /* renamed from: d */
    private Context f25626d;

    /* renamed from: e */
    private Boolean f25627e;

    /* renamed from: a */
    public static NavigationBarObserver m10720a() {
        return C4516a.f25628a;
    }

    private NavigationBarObserver() {
        super(new Handler(Looper.getMainLooper()));
        this.f25627e = false;
    }

    /* renamed from: a */
    public void m10719a(Context context) {
        this.f25626d = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 17 && context != null && context.getContentResolver() != null && !this.f25627e.booleanValue()) {
            Uri uri = null;
            if (OSUtils.m10714a()) {
                uri = Settings.Global.getUriFor(f25623a);
            } else if (OSUtils.m10709b()) {
                if (OSUtils.m10704f() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor(f25624b);
                } else {
                    uri = Settings.Global.getUriFor(f25624b);
                }
            }
            if (uri != null) {
                context.getContentResolver().registerContentObserver(uri, true, this);
                this.f25627e = true;
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Context context;
        ArrayList<OnNavigationBarListener> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (context = this.f25626d) != null && context.getContentResolver() != null && (arrayList = this.f25625c) != null && !arrayList.isEmpty()) {
            if (OSUtils.m10714a()) {
                i = Settings.Global.getInt(this.f25626d.getContentResolver(), f25623a, 0);
            } else if (!OSUtils.m10709b()) {
                i = 0;
            } else if (OSUtils.m10704f() || Build.VERSION.SDK_INT < 21) {
                i = Settings.System.getInt(this.f25626d.getContentResolver(), f25624b, 0);
            } else {
                i = Settings.Global.getInt(this.f25626d.getContentResolver(), f25624b, 0);
            }
            Iterator<OnNavigationBarListener> it = this.f25625c.iterator();
            while (it.hasNext()) {
                OnNavigationBarListener next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.mo10539a(z2);
            }
        }
    }

    /* renamed from: a */
    public void m10718a(OnNavigationBarListener cVar) {
        if (cVar != null) {
            if (this.f25625c == null) {
                this.f25625c = new ArrayList<>();
            }
            if (!this.f25625c.contains(cVar)) {
                this.f25625c.add(cVar);
            }
        }
    }

    /* renamed from: b */
    public void m10717b(OnNavigationBarListener cVar) {
        ArrayList<OnNavigationBarListener> arrayList;
        if (this.f25627e.booleanValue()) {
            this.f25626d.getContentResolver().unregisterContentObserver(this);
            this.f25627e = false;
        }
        this.f25626d = null;
        if (cVar != null && (arrayList = this.f25625c) != null) {
            arrayList.remove(cVar);
        }
    }

    /* compiled from: NavigationBarObserver.java */
    /* renamed from: com.lxj.xpopup.c.a.a$a */
    /* loaded from: classes2.dex */
    private static class C4516a {

        /* renamed from: a */
        private static final NavigationBarObserver f25628a = new NavigationBarObserver();

        private C4516a() {
        }
    }
}
