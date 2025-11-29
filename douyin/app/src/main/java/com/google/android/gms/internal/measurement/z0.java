package com.google.android.gms.internal.measurement;

import android.database.ContentObserver;
import android.os.Handler;

/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.2.0 */
/* loaded from: classes.dex */
final class z0 extends ContentObserver {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ x0 f6380a;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(x0 x0Var, Handler handler) {
        super(null);
        this.f6380a = x0Var;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        this.f6380a.b();
    }
}
