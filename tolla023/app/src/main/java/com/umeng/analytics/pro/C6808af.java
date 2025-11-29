package com.umeng.analytics.pro;

import android.content.Context;
import org.repackage.com.meizu.flyme.openidsdk.OpenIdHelper;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.umeng.analytics.pro.af */
/* loaded from: classes2.dex */
public class C6808af implements AbstractC6945z {
    @Override // com.umeng.analytics.pro.AbstractC6945z
    /* renamed from: a */
    public String mo3596a(Context context) {
        if (context == null) {
            return null;
        }
        boolean m89a = OpenIdHelper.m89a();
        C6816al.m4126a("getOAID", "isSupported", Boolean.valueOf(m89a));
        if (m89a) {
            return OpenIdHelper.m86b(context);
        }
        return null;
    }
}
