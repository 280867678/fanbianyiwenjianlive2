package com.google.android.exoplayer2.util;

import android.app.Application;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import com.google.android.exoplayer2.util.C1898tn;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: com.google.android.exoplayer2.util.xn */
/* loaded from: classes6.dex */
public final class C2044xn extends ContentObserver {
    public ArrayList<AbstractC1293co> OooO00o;
    public Application OooO0O0;
    public boolean OooO0OO;

    /* renamed from: com.google.android.exoplayer2.util.xn$OooO0O0 */
    /* loaded from: classes6.dex */
    public static class OooO0O0 {
        public static final C2044xn OooO00o = new C2044xn();
    }

    public static C2044xn OooO00o() {
        return OooO0O0.OooO00o;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:54:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void OooO0O0(android.app.Application r6) {
        /*
            r5 = this;
            r5.OooO0O0 = r6
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 17
            if (r0 < r1) goto Ld9
            if (r6 == 0) goto Ld9
            android.content.ContentResolver r6 = r6.getContentResolver()
            if (r6 == 0) goto Ld9
            boolean r6 = r5.OooO0OO
            if (r6 != 0) goto Ld9
            boolean r6 = com.gyf.immersionbar.OSUtils.isHuaWei()
            r0 = 0
            if (r6 != 0) goto L9c
            boolean r6 = com.gyf.immersionbar.OSUtils.isEMUI()
            if (r6 == 0) goto L23
            goto L9c
        L23:
            boolean r6 = com.gyf.immersionbar.OSUtils.isXiaoMi()
            if (r6 != 0) goto L8c
            boolean r6 = com.gyf.immersionbar.OSUtils.isMIUI()
            if (r6 == 0) goto L30
            goto L8c
        L30:
            boolean r6 = com.gyf.immersionbar.OSUtils.isVivo()
            if (r6 != 0) goto L85
            boolean r6 = com.gyf.immersionbar.OSUtils.isFuntouchOrOriginOs()
            if (r6 == 0) goto L3d
            goto L85
        L3d:
            boolean r6 = com.gyf.immersionbar.OSUtils.isOppo()
            if (r6 != 0) goto L7e
            boolean r6 = com.gyf.immersionbar.OSUtils.isColorOs()
            if (r6 == 0) goto L4a
            goto L7e
        L4a:
            boolean r6 = com.gyf.immersionbar.OSUtils.isSamsung()
            if (r6 == 0) goto L77
            android.app.Application r6 = r5.OooO0O0
            android.content.ContentResolver r6 = r6.getContentResolver()
            java.lang.String r1 = "navigationbar_hide_bar_enabled"
            r2 = -1
            int r6 = android.provider.Settings.Global.getInt(r6, r1, r2)
            if (r6 != r2) goto L72
            java.lang.String r6 = "navigation_bar_gesture_while_hidden"
            android.net.Uri r6 = android.provider.Settings.Global.getUriFor(r6)
            java.lang.String r0 = "navigation_bar_gesture_detail_type"
            android.net.Uri r0 = android.provider.Settings.Global.getUriFor(r0)
            java.lang.String r1 = "navigation_bar_gesture_hint"
            android.net.Uri r1 = android.provider.Settings.Global.getUriFor(r1)
            goto Lb5
        L72:
            android.net.Uri r6 = android.provider.Settings.Global.getUriFor(r1)
            goto Lb4
        L77:
            java.lang.String r6 = "navigation_mode"
            android.net.Uri r6 = android.provider.Settings.Secure.getUriFor(r6)
            goto Lb4
        L7e:
            java.lang.String r6 = "hide_navigationbar_enable"
            android.net.Uri r6 = android.provider.Settings.Secure.getUriFor(r6)
            goto Lb4
        L85:
            java.lang.String r6 = "navigation_gesture_on"
            android.net.Uri r6 = android.provider.Settings.Secure.getUriFor(r6)
            goto Lb4
        L8c:
            java.lang.String r6 = "force_fsg_nav_bar"
            android.net.Uri r6 = android.provider.Settings.Global.getUriFor(r6)
            java.lang.String r1 = "hide_gesture_line"
            android.net.Uri r1 = android.provider.Settings.Global.getUriFor(r1)
            r4 = r1
            r1 = r0
            r0 = r4
            goto Lb5
        L9c:
            boolean r6 = com.gyf.immersionbar.OSUtils.isEMUI3_x()
            java.lang.String r1 = "navigationbar_is_min"
            if (r6 != 0) goto Lb0
            int r6 = android.os.Build.VERSION.SDK_INT
            r2 = 21
            if (r6 >= r2) goto Lab
            goto Lb0
        Lab:
            android.net.Uri r6 = android.provider.Settings.Global.getUriFor(r1)
            goto Lb4
        Lb0:
            android.net.Uri r6 = android.provider.Settings.System.getUriFor(r1)
        Lb4:
            r1 = r0
        Lb5:
            r2 = 1
            if (r6 == 0) goto Lc3
            android.app.Application r3 = r5.OooO0O0
            android.content.ContentResolver r3 = r3.getContentResolver()
            r3.registerContentObserver(r6, r2, r5)
            r5.OooO0OO = r2
        Lc3:
            if (r0 == 0) goto Lce
            android.app.Application r6 = r5.OooO0O0
            android.content.ContentResolver r6 = r6.getContentResolver()
            r6.registerContentObserver(r0, r2, r5)
        Lce:
            if (r1 == 0) goto Ld9
            android.app.Application r6 = r5.OooO0O0
            android.content.ContentResolver r6 = r6.getContentResolver()
            r6.registerContentObserver(r1, r2, r5)
        Ld9:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.util.C2044xn.OooO0O0(android.app.Application):void");
    }

    public void OooO0OO(AbstractC1293co coVar) {
        ArrayList<AbstractC1293co> arrayList;
        if (coVar != null && (arrayList = this.OooO00o) != null) {
            arrayList.remove(coVar);
        }
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        ArrayList<AbstractC1293co> arrayList = this.OooO00o;
        if (arrayList != null && !arrayList.isEmpty()) {
            C1898tn.OooO00o OooO00o2 = C1898tn.OooO00o(this.OooO0O0);
            boolean z2 = false;
            if (!OooO00o2.OooO00o || (OooO00o2.OooO0O0 && C1646mn.OooO0o(this.OooO0O0) > 0)) {
                z2 = true;
            }
            Iterator<AbstractC1293co> it = this.OooO00o.iterator();
            while (it.hasNext()) {
                it.next().OooO00o(z2, OooO00o2.OooO0OO);
            }
        }
    }

    public C2044xn() {
        super(new Handler(Looper.getMainLooper()));
        this.OooO0OO = false;
    }
}
