package com.crashlytics.android.core;

import android.content.Context;
import android.os.Bundle;

/* renamed from: com.crashlytics.android.core.ac */
/* loaded from: classes2.dex */
class C4191ac implements AbstractC4219aw {

    /* renamed from: a */
    static final String f12275a = "io.fabric.unity.crashlytics.version";

    /* renamed from: b */
    private final Context f12276b;

    /* renamed from: c */
    private final String f12277c;

    public C4191ac(Context context, String str) {
        this.f12276b = context;
        this.f12277c = str;
    }

    @Override // com.crashlytics.android.core.AbstractC4219aw
    /* renamed from: a */
    public String mo56504a() {
        try {
            Bundle bundle = this.f12276b.getPackageManager().getApplicationInfo(this.f12277c, 128).metaData;
            if (bundle != null) {
                return bundle.getString(f12275a);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
