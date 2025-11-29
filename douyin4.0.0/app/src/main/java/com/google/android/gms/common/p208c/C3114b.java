package com.google.android.gms.common.p208c;

import com.google.android.gms.common.p208c.C3112a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.gms.common.c.b */
/* loaded from: classes.dex */
public final class C3114b implements C3112a.AbstractC3113a {
    @Override // com.google.android.gms.common.p208c.C3112a.AbstractC3113a
    /* renamed from: a */
    public final ScheduledExecutorService mo21885a() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
