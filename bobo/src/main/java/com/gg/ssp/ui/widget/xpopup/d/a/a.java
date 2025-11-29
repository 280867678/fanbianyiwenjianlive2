package com.gg.ssp.ui.widget.xpopup.d.a;

import android.content.Context;
import android.database.ContentObserver;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: NavigationBarObserver */
public final class a extends ContentObserver {
    private ArrayList<e> a;
    private Context b;
    private Boolean c;

    public static a a() {
        return c.a();
    }

    private a() {
        super(new Handler(Looper.getMainLooper()));
        this.c = false;
    }

    public void onChange(boolean z) {
        Context context;
        ArrayList<e> arrayList;
        int i;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (context = this.b) != null && context.getContentResolver() != null && (arrayList = this.a) != null && !arrayList.isEmpty()) {
            if (d.a()) {
                i = Settings.Global.getInt(this.b.getContentResolver(), "force_fsg_nav_bar", 0);
            } else {
                i = d.b() ? (d.f() || Build.VERSION.SDK_INT < 21) ? Settings.System.getInt(this.b.getContentResolver(), "navigationbar_is_min", 0) : Settings.Global.getInt(this.b.getContentResolver(), "navigationbar_is_min", 0) : 0;
            }
            Iterator<e> it2 = this.a.iterator();
            while (it2.hasNext()) {
                e next = it2.next();
                boolean z2 = true;
                if (i == 1) {
                    z2 = false;
                }
                next.a(z2);
            }
        }
    }

    public void addOnNavigationBarListener(e eVar) {
        if (eVar != null) {
            if (this.a == null) {
                this.a = new ArrayList<>();
            }
            if (!this.a.contains(eVar)) {
                this.a.add(eVar);
            }
        }
    }

    public void removeOnNavigationBarListener(e eVar) {
        ArrayList<e> arrayList;
        if (this.c.booleanValue()) {
            this.b.getContentResolver().unregisterContentObserver(this);
            this.c = false;
        }
        this.b = null;
        if (eVar != null && (arrayList = this.a) != null) {
            arrayList.remove(eVar);
        }
    }
}
