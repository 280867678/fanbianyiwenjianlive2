package com.lxj.xpopup.e.d;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: NavigationBarObserver.java */
/* loaded from: classes2.dex */
public final class a extends ContentObserver {

    /* renamed from: d  reason: collision with root package name */
    static final String f8097d = "force_fsg_nav_bar";
    static final String e = "navigationbar_is_min";

    /* renamed from: a  reason: collision with root package name */
    private ArrayList<c> f8098a;

    /* renamed from: b  reason: collision with root package name */
    private Context f8099b;

    /* renamed from: c  reason: collision with root package name */
    private Boolean f8100c;

    /* compiled from: NavigationBarObserver.java */
    /* loaded from: classes2.dex */
    private static class b {

        /* renamed from: a  reason: collision with root package name */
        private static final a f8101a = new a();

        private b() {
        }
    }

    public static a a() {
        return b.f8101a;
    }

    public void b(c cVar) {
        ArrayList<c> arrayList;
        if (this.f8100c.booleanValue()) {
            this.f8099b.getContentResolver().unregisterContentObserver(this);
            this.f8100c = false;
        }
        this.f8099b = null;
        if (cVar != null && (arrayList = this.f8098a) != null) {
            arrayList.remove(cVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Context context;
        ArrayList<c> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (context = this.f8099b) != null && context.getContentResolver() != null && (arrayList = this.f8098a) != null && !arrayList.isEmpty()) {
            if (com.lxj.xpopup.e.d.b.f()) {
                i = Settings.Global.getInt(this.f8099b.getContentResolver(), f8097d, 0);
            } else if (!com.lxj.xpopup.e.d.b.b()) {
                i = 0;
            } else if (com.lxj.xpopup.e.d.b.e() || Build.VERSION.SDK_INT < 21) {
                i = Settings.System.getInt(this.f8099b.getContentResolver(), e, 0);
            } else {
                i = Settings.Global.getInt(this.f8099b.getContentResolver(), e, 0);
            }
            Iterator<c> it = this.f8098a.iterator();
            while (it.hasNext()) {
                c next = it.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.b(z2);
            }
        }
    }

    private a() {
        super(new Handler(Looper.getMainLooper()));
        this.f8100c = false;
    }

    public void a(Context context) {
        this.f8099b = context.getApplicationContext();
        if (Build.VERSION.SDK_INT >= 17 && context != null && context.getContentResolver() != null && !this.f8100c.booleanValue()) {
            Uri uri = null;
            if (com.lxj.xpopup.e.d.b.f()) {
                uri = Settings.Global.getUriFor(f8097d);
            } else if (com.lxj.xpopup.e.d.b.b()) {
                if (com.lxj.xpopup.e.d.b.e() || Build.VERSION.SDK_INT < 21) {
                    uri = Settings.System.getUriFor(e);
                } else {
                    uri = Settings.Global.getUriFor(e);
                }
            }
            if (uri != null) {
                context.getContentResolver().registerContentObserver(uri, true, this);
                this.f8100c = true;
            }
        }
    }

    public void a(c cVar) {
        if (cVar != null) {
            if (this.f8098a == null) {
                this.f8098a = new ArrayList<>();
            }
            if (!this.f8098a.contains(cVar)) {
                this.f8098a.add(cVar);
            }
        }
    }
}
