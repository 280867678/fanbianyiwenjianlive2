package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.5.0 */
/* loaded from: classes.dex */
public final class zzcq extends ContentObserver {

    /* renamed from: a */
    public final /* synthetic */ zzco f20370a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzcq(zzco zzcoVar, Handler handler) {
        super(null);
        this.f20370a = zzcoVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f20370a.m23949b();
    }
}
