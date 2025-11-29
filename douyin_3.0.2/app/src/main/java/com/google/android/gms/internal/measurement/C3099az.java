package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* renamed from: com.google.android.gms.internal.measurement.az */
/* loaded from: classes.dex */
final class C3099az extends ContentObserver {

    /* renamed from: a */
    private final /* synthetic */ C3097ax f19973a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3099az(C3097ax axVar, Handler handler) {
        super(null);
        this.f19973a = axVar;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f19973a.m18175b();
    }
}
