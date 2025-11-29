package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.az */
/* loaded from: classes.dex */
final class C3462az extends ContentObserver {

    /* renamed from: a */
    private final /* synthetic */ C3460ax f21999a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3462az(C3460ax axVar, Handler handler) {
        super(null);
        this.f21999a = axVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f21999a.m20760b();
    }
}
