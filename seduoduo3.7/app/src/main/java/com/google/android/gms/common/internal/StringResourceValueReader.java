package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.C3155R;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public class StringResourceValueReader {

    /* renamed from: a */
    public final Resources f20011a;

    /* renamed from: b */
    public final String f20012b;

    public StringResourceValueReader(Context context) {
        Preconditions.m24858a(context);
        this.f20011a = context.getResources();
        this.f20012b = this.f20011a.getResourcePackageName(C3155R.string.common_google_play_services_unknown_issue);
    }

    @KeepForSdk
    /* renamed from: a */
    public String m24847a(String str) {
        int identifier = this.f20011a.getIdentifier(str, "string", this.f20012b);
        if (identifier == 0) {
            return null;
        }
        return this.f20011a.getString(identifier);
    }
}
