package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.C2907R;
import com.google.android.gms.common.annotation.KeepForSdk;
import javax.annotation.Nullable;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.af */
/* loaded from: classes.dex */
public class C3164af {

    /* renamed from: a */
    private final Resources f21463a;

    /* renamed from: b */
    private final String f21464b;

    public C3164af(Context context) {
        C3156aa.m21635a(context);
        this.f21463a = context.getResources();
        this.f21464b = this.f21463a.getResourcePackageName(C2907R.string.common_google_play_services_unknown_issue);
    }

    @KeepForSdk
    @Nullable
    /* renamed from: a */
    public String m21619a(String str) {
        int identifier = this.f21463a.getIdentifier(str, "string", this.f21464b);
        if (identifier == 0) {
            return null;
        }
        return this.f21463a.getString(identifier);
    }
}
