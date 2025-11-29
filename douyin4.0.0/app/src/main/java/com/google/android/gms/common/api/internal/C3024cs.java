package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import com.google.android.gms.common.api.AbstractC3106w;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cs */
/* loaded from: classes.dex */
public final class C3024cs implements IBinder.DeathRecipient, AbstractC3025ct {

    /* renamed from: a */
    private final WeakReference<BasePendingResult<?>> f21111a;

    /* renamed from: b */
    private final WeakReference<AbstractC3106w> f21112b;

    /* renamed from: c */
    private final WeakReference<IBinder> f21113c;

    private C3024cs(BasePendingResult<?> basePendingResult, AbstractC3106w wVar, IBinder iBinder) {
        this.f21112b = new WeakReference<>(wVar);
        this.f21111a = new WeakReference<>(basePendingResult);
        this.f21113c = new WeakReference<>(iBinder);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC3025ct
    /* renamed from: a */
    public final void mo22193a(BasePendingResult<?> basePendingResult) {
        m22194a();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        m22194a();
    }

    /* renamed from: a */
    private final void m22194a() {
        BasePendingResult<?> basePendingResult = this.f21111a.get();
        AbstractC3106w wVar = this.f21112b.get();
        if (!(wVar == null || basePendingResult == null)) {
            wVar.m21899a(basePendingResult.mo21918f().intValue());
        }
        IBinder iBinder = this.f21113c.get();
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this, 0);
            } catch (NoSuchElementException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C3024cs(BasePendingResult basePendingResult, AbstractC3106w wVar, IBinder iBinder, C3023cr crVar) {
        this(basePendingResult, null, iBinder);
    }
}
