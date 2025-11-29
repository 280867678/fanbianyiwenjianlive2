package com.google.android.gms.common;

import android.content.Intent;

/* loaded from: classes.dex */
public class GooglePlayServicesRepairableException extends UserRecoverableException {

    /* renamed from: b */
    public final int f19884b;

    public GooglePlayServicesRepairableException(int i, String str, Intent intent) {
        super(str, intent);
        this.f19884b = i;
    }

    /* renamed from: b */
    public int m24978b() {
        return this.f19884b;
    }
}
