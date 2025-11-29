package com.google.android.gms.measurement.internal;

import androidx.annotation.WorkerThread;
import com.google.android.gms.common.internal.a0;
import com.google.android.gms.internal.measurement.zzbr;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class x9 extends h9 {
    /* JADX INFO: Access modifiers changed from: package-private */
    public x9(l9 l9Var) {
        super(l9Var);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @WorkerThread
    public final List<zzbr.a> a(String str, List<zzbr.c> list, List<zzbr.j> list2, Long l) {
        a0.b(str);
        a0.a(list);
        a0.a(list2);
        return new ca(this, str).a(list, list2, l);
    }

    @Override // com.google.android.gms.measurement.internal.h9
    protected final boolean v() {
        return false;
    }
}
