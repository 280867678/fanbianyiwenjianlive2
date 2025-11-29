package com.google.android.exoplayer2.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.text.TextUtils;

/* renamed from: com.google.android.exoplayer2.util.se */
/* loaded from: classes6.dex */
public final class C1854se extends AbstractC1395fg {
    public C1854se(AbstractC1465hg hgVar) {
        super(hgVar);
    }

    public static void OooO0o0() {
        String OooO0O0 = C1242ba.OooO00o().OooO0O0();
        String str = C1242ba.OooO00o().OooO00o;
        if (TextUtils.isEmpty(str)) {
            str = "";
        }
        Context OooO00o = C1742p9.OooO00o();
        int i = 0;
        try {
            i = OooO00o.getPackageManager().getPackageInfo(OooO00o.getPackageName(), 0).versionCode;
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        C1208ac.OooO00o().OooO0O0(new C1854se(new C1891te(OooO0O0, str, String.valueOf(i), C1708ob.OooO00o(C1742p9.OooO00o()))));
    }

    @Override // com.google.android.exoplayer2.util.AbstractC1499ig
    /* renamed from: a */
    public final EnumC1430gg mo938a() {
        return EnumC1430gg.APP_INFO;
    }
}
