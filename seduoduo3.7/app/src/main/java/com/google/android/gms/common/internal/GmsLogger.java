package com.google.android.gms.common.internal;

import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public final class GmsLogger {

    /* renamed from: a */
    public final String f20002a;

    /* renamed from: b */
    public final String f20003b;

    public GmsLogger(String str, String str2) {
        Preconditions.m24857a(str, (Object) "log tag cannot be null");
        Preconditions.m24852a(str.length() <= 23, "tag \"%s\" is longer than the %d character maximum", str, 23);
        this.f20002a = str;
        if (str2 == null || str2.length() <= 0) {
            this.f20003b = null;
        } else {
            this.f20003b = str2;
        }
    }
}
