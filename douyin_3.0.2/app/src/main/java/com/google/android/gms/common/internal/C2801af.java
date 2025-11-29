package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.C2544R;
import com.google.android.gms.common.annotation.KeepForSdk;
import javax.annotation.Nullable;

@KeepForSdk
/* renamed from: com.google.android.gms.common.internal.af */
/* loaded from: classes.dex */
public class C2801af {

    /* renamed from: a */
    private final Resources f19437a;

    /* renamed from: b */
    private final String f19438b;

    public C2801af(Context context) {
        C2793aa.m19050a(context);
        this.f19437a = context.getResources();
        this.f19438b = this.f19437a.getResourcePackageName(C2544R.string.common_google_play_services_unknown_issue);
    }

    @KeepForSdk
    @Nullable
    /* renamed from: a */
    public String m19034a(String str) {
        int identifier = this.f19437a.getIdentifier(str, "string", this.f19438b);
        if (identifier == 0) {
            return null;
        }
        return this.f19437a.getString(identifier);
    }
}
