package com.google.android.gms.common.p188c;

import com.google.android.gms.common.p188c.C2749a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.c.b */
/* loaded from: classes.dex */
public final class C2751b implements C2749a.AbstractC2750a {
    @Override // com.google.android.gms.common.p188c.C2749a.AbstractC2750a
    /* renamed from: a */
    public final ScheduledExecutorService mo19300a() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
