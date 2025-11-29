package com.google.android.exoplayer2.util;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.rn */
/* loaded from: classes6.dex */
public final class C1826rn extends ContentObserver {
    public ArrayList<AbstractRunnableC1971vn> OooO00o;
    public Application OooO0O0;
    public Boolean OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.rn$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 {
        public static final C1826rn OooO00o = new C1826rn();
    }

    public static C1826rn OooO0O0() {
        return OooO0O0.OooO00o;
    }

    public void OooO00o(AbstractRunnableC1971vn vnVar) {
        if (vnVar != null) {
            if (this.OooO00o == null) {
                this.OooO00o = new ArrayList<>();
            }
            if (!this.OooO00o.contains(vnVar)) {
                this.OooO00o.add(vnVar);
            }
        }
    }

    public void OooO0OO(Application application) {
        Uri uriFor;
        this.OooO0O0 = application;
        if (Build.VERSION.SDK_INT >= 17 && application != null && application.getContentResolver() != null && !this.OooO0OO.booleanValue() && (uriFor = Settings.System.getUriFor("navigationbar_is_min")) != null) {
            this.OooO0O0.getContentResolver().registerContentObserver(uriFor, true, this);
            this.OooO0OO = Boolean.TRUE;
        }
    }

    public void OooO0Oo(AbstractRunnableC1971vn vnVar) {
        ArrayList<AbstractRunnableC1971vn> arrayList;
        if (vnVar != null && (arrayList = this.OooO00o) != null) {
            arrayList.remove(vnVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        Application application;
        ArrayList<AbstractRunnableC1971vn> arrayList;
        super.onChange(z);
        if (Build.VERSION.SDK_INT >= 17 && (application = this.OooO0O0) != null && application.getContentResolver() != null && (arrayList = this.OooO00o) != null && !arrayList.isEmpty()) {
            int i = Settings.System.getInt(this.OooO0O0.getContentResolver(), "navigationbar_is_min", 0);
            EnumC2081yn ynVar = EnumC2081yn.CLASSIC;
            if (i == 1) {
                ynVar = EnumC2081yn.GESTURES;
            }
            Iterator<AbstractRunnableC1971vn> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(i == 0, ynVar);
            }
        }
    }

    public C1826rn() {
        super(new Handler(Looper.getMainLooper()));
        this.OooO0OO = Boolean.FALSE;
    }
}
