package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.meizu.flyme.openidsdk.OpenIdHelper;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.af */
/* loaded from: classes.dex */
public class C6466af implements AbstractC6603z {
    @Override // com.umeng.analytics.pro.AbstractC6603z
    /* renamed from: a */
    public String mo3467a(Context context) {
        if (context == null) {
            return null;
        }
        boolean m89a = OpenIdHelper.m89a();
        C6474al.m3997a("getOAID", "isSupported", Boolean.valueOf(m89a));
        if (m89a) {
            return OpenIdHelper.m86b(context);
        }
        return null;
    }
}
