package com.lxj.xpopup.p277c.p278a;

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
    static final String f27807a = "force_fsg_nav_bar";

    /* renamed from: b */
    static final String f27808b = "navigationbar_is_min";

    /* renamed from: c */
    private ArrayList<OnNavigationBarListener> f27809c;

    /* renamed from: d */
    private Context f27810d;

    /* renamed from: e */
    private Boolean f27811e;

    /* renamed from: a */
    public static NavigationBarObserver m13122a() {
        return C4905a.f27812a;
    }

    private NavigationBarObserver() {
        super(new Handler(Looper.getMainLooper()));
        this.f27811e = false;
    }

    /* renamed from: a */
    public void m13121a(Context context) {
        this.f27810d = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 17 && context != null && context.getContentResolver() != null && !this.f27811e.booleanValue()) {
            Uri uri = null;
            if (OSUtils.m13116a()) {
                uri = Settings.Global.getUriFor(f27807a);
            } else if (OSUtils.m13111b()) {
                if (OSUtils.m13106f() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor(f27808b);
                } else {
                    uri = Settings.Global.getUriFor(f27808b);
                }
            }
            if (uri != null) {
                context.getContentResolver().registerContentObserver(uri, true, this);
                this.f27811e = true;
            }
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Context context;
        ArrayList<OnNavigationBarListener> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (context = this.f27810d) != null && context.getContentResolver() != null && (arrayList = this.f27809c) != null && !arrayList.isEmpty()) {
            if (OSUtils.m13116a()) {
                i = Settings.Global.getInt(this.f27810d.getContentResolver(), f27807a, 0);
            } else if (!OSUtils.m13111b()) {
                i = 0;
            } else if (OSUtils.m13106f() || Build.VERSION.SDK_INT < 21) {
                i = Settings.System.getInt(this.f27810d.getContentResolver(), f27808b, 0);
            } else {
                i = Settings.Global.getInt(this.f27810d.getContentResolver(), f27808b, 0);
            }
            Iterator<OnNavigationBarListener> it = this.f27809c.iterator();
            while (it.hasNext()) {
                OnNavigationBarListener next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.mo12952a(z2);
            }
        }
    }

    /* renamed from: a */
    public void m13120a(OnNavigationBarListener cVar) {
        if (cVar != null) {
            if (this.f27809c == null) {
                this.f27809c = new ArrayList<>();
            }
            if (!this.f27809c.contains(cVar)) {
                this.f27809c.add(cVar);
            }
        }
    }

    /* renamed from: b */
    public void m13119b(OnNavigationBarListener cVar) {
        ArrayList<OnNavigationBarListener> arrayList;
        if (this.f27811e.booleanValue()) {
            this.f27810d.getContentResolver().unregisterContentObserver(this);
            this.f27811e = false;
        }
        this.f27810d = null;
        if (cVar != null && (arrayList = this.f27809c) != null) {
            arrayList.remove(cVar);
        }
    }

    /* compiled from: NavigationBarObserver.java */
    /* renamed from: com.lxj.xpopup.c.a.a$a */
    /* loaded from: classes2.dex */
    private static class C4905a {

        /* renamed from: a */
        private static final NavigationBarObserver f27812a = new NavigationBarObserver();

        private C4905a() {
        }
    }
}
