package com.google.android.gms.common.api.internal;

import android.os.IBinder;
import com.google.android.gms.common.api.AbstractC2743w;
import java.lang.ref.WeakReference;
import java.util.NoSuchElementException;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.api.internal.cs */
/* loaded from: classes.dex */
public final class C2661cs implements IBinder.DeathRecipient, AbstractC2662ct {

    /* renamed from: a */
    private final WeakReference<BasePendingResult<?>> f19085a;

    /* renamed from: b */
    private final WeakReference<AbstractC2743w> f19086b;

    /* renamed from: c */
    private final WeakReference<IBinder> f19087c;

    private C2661cs(BasePendingResult<?> basePendingResult, AbstractC2743w wVar, IBinder iBinder) {
        this.f19086b = new WeakReference<>(wVar);
        this.f19085a = new WeakReference<>(basePendingResult);
        this.f19087c = new WeakReference<>(iBinder);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2662ct
    /* renamed from: a */
    public final void mo19608a(BasePendingResult<?> basePendingResult) {
        m19609a();
    }

    @Override // android.os.IBinder.DeathRecipient
    public final void binderDied() {
        m19609a();
    }

    /* renamed from: a */
    private final void m19609a() {
        BasePendingResult<?> basePendingResult = this.f19085a.get();
        AbstractC2743w wVar = this.f19086b.get();
        if (!(wVar == null || basePendingResult == null)) {
            wVar.m19314a(basePendingResult.mo19333f().intValue());
        }
        IBinder iBinder = this.f19087c.get();
        if (iBinder != null) {
            try {
                iBinder.unlinkToDeath(this, 0);
            } catch (NoSuchElementException unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public /* synthetic */ C2661cs(BasePendingResult basePendingResult, AbstractC2743w wVar, IBinder iBinder, C2660cr crVar) {
        this(basePendingResult, null, iBinder);
    }
}
