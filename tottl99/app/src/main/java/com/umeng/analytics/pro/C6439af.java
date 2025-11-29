package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.meizu.flyme.openidsdk.OpenIdHelper;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.af */
/* loaded from: classes.dex */
public class C6439af implements AbstractC6576z {
    @Override // com.umeng.analytics.pro.AbstractC6576z
    /* renamed from: a */
    public String mo23512a(Context context) {
        if (context == null) {
            return null;
        }
        boolean m32808a = OpenIdHelper.m32808a();
        C6447al.m28125a("getOAID", "isSupported", Boolean.valueOf(m32808a));
        if (m32808a) {
            return OpenIdHelper.m32809b(context);
        }
        return null;
    }
}
