package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.res.Resources;
import com.google.android.gms.common.R;
import com.google.android.gms.common.annotation.KeepForSdk;
import javax.annotation.Nullable;

@KeepForSdk
/* loaded from: classes.dex */
public class f0 {

    /* renamed from: a  reason: collision with root package name */
    private final Resources f6003a;

    /* renamed from: b  reason: collision with root package name */
    private final String f6004b;

    public f0(Context context) {
        a0.a(context);
        this.f6003a = context.getResources();
        this.f6004b = this.f6003a.getResourcePackageName(R.string.common_google_play_services_unknown_issue);
    }

    @KeepForSdk
    @Nullable
    public String a(String str) {
        int identifier = this.f6003a.getIdentifier(str, "string", this.f6004b);
        if (identifier == 0) {
            return null;
        }
        return this.f6003a.getString(identifier);
    }
}
