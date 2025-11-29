package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import com.google.android.gms.common.api.w;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class s2 implements IBinder.DeathRecipient, t2 {

    /* renamed from: a  reason: collision with root package name */
    private final WeakReference<BasePendingResult<?>> f5884a;

    /* renamed from: b  reason: collision with root package name */
    private final WeakReference<w> f5885b;

    /* renamed from: c  reason: collision with root package name */
    private final WeakReference<IBinder> f5886c;

    private s2(BasePendingResult<?> basePendingResult, w wVar, IBinder iBinder) {
        this.f5885b = new WeakReference<>(wVar);
        this.f5884a = new WeakReference<>(basePendingResult);
        this.f5886c = new WeakReference<>(iBinder);
    }

    @Override // com.google.android.gms.common.api.internal.t2
    public final void a(BasePendingResult<?> basePendingResult) {
        a();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        a();
    }

    private final void a() {
        BasePendingResult<?> basePendingResult = this.f5884a.get();
        w wVar = this.f5885b.get();
        if (!(wVar == null || basePendingResult == null)) {
            wVar.a(basePendingResult.d().intValue());
        }
        IBinder iBinder = this.f5886c.get();
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this, 0);
            } catch (NoSuchElementException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ s2(BasePendingResult basePendingResult, w wVar, IBinder iBinder, r2 r2Var) {
        this(basePendingResult, null, iBinder);
    }
}
