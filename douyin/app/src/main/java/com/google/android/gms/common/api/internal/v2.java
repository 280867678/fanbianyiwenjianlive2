package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.a;
import com.google.android.gms.common.api.internal.d;
import com.google.android.gms.common.api.internal.d.a;
import com.google.android.gms.common.api.internal.g;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
public final class v2<A extends d.a<? extends p, a.b>> extends a1 {

    /* renamed from: b  reason: collision with root package name */
    private final A f5894b;

    public v2(int i, A a2) {
        super(i);
        this.f5894b = a2;
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(g.a<?> aVar) throws DeadObjectException {
        try {
            this.f5894b.b(aVar.f());
        } catch (RuntimeException e) {
            a(e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(@NonNull Status status) {
        this.f5894b.a(status);
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(@NonNull RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        this.f5894b.a(new Status(10, sb.toString()));
    }

    @Override // com.google.android.gms.common.api.internal.a1
    public final void a(@NonNull b0 b0Var, boolean z) {
        b0Var.a(this.f5894b, z);
    }
}
