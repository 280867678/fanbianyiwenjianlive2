package io.fabric.sdk.android.services.common;

import android.content.Context;
import io.fabric.sdk.android.C17558d;
import io.fabric.sdk.android.services.p461a.AbstractC17578d;
import io.fabric.sdk.android.services.p461a.C17576b;

/* renamed from: io.fabric.sdk.android.services.common.p */
/* loaded from: classes.dex */
public class C17631p {

    /* renamed from: a */
    private static final String f55971a = "";

    /* renamed from: b */
    private final AbstractC17578d<String> f55972b = new AbstractC17578d<String>() { // from class: io.fabric.sdk.android.services.common.p.1
        /* renamed from: a */
        public String mo17792b(Context context) throws Exception {
            String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
            return installerPackageName == null ? "" : installerPackageName;
        }
    };

    /* renamed from: c */
    private final C17576b<String> f55973c = new C17576b<>();

    /* renamed from: a */
    public String m17794a(Context context) {
        try {
            String a = this.f55973c.mo17986a(context, this.f55972b);
            if ("".equals(a)) {
                return null;
            }
            return a;
        } catch (Exception e) {
            C17558d.m18063i().mo17992e(C17558d.f55732a, "Failed to determine installer package name", e);
            return null;
        }
    }
}
