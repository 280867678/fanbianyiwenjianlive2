package com.google.android.gms.common.n;

import com.google.android.gms.common.n.a;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b implements a.AbstractC0224a {
    @Override // com.google.android.gms.common.n.a.AbstractC0224a
    public final ScheduledExecutorService a() {
        return Executors.newSingleThreadScheduledExecutor();
    }
}
