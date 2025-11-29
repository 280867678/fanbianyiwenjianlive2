package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import androidx.annotation.NonNull;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.C3032d;
import com.google.android.gms.common.api.internal.C3032d.AbstractC3033a;
import com.google.android.gms.common.api.internal.C3058g;

/* renamed from: com.google.android.gms.common.api.internal.cv */
/* loaded from: classes.dex */
public final class C3027cv<A extends C3032d.AbstractC3033a<? extends AbstractC3099p, C2917a.AbstractC2919b>> extends AbstractC2978ba {

    /* renamed from: a */
    private final A f21115a;

    public C3027cv(int i, A a) {
        super(i);
        this.f21115a = a;
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22192a(C3058g.C3059a<?> aVar) throws DeadObjectException {
        try {
            this.f21115a.m22181a(aVar.m22039b());
        } catch (RuntimeException e) {
            mo22189a(e);
        }
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22191a(@NonNull Status status) {
        this.f21115a.mo22177a(status);
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22189a(@NonNull RuntimeException runtimeException) {
        String simpleName = runtimeException.getClass().getSimpleName();
        String localizedMessage = runtimeException.getLocalizedMessage();
        StringBuilder sb = new StringBuilder(String.valueOf(simpleName).length() + 2 + String.valueOf(localizedMessage).length());
        sb.append(simpleName);
        sb.append(": ");
        sb.append(localizedMessage);
        this.f21115a.mo22177a(new Status(10, sb.toString()));
    }

    @Override // com.google.android.gms.common.api.internal.AbstractC2978ba
    /* renamed from: a */
    public final void mo22190a(@NonNull C2952ab abVar, boolean z) {
        abVar.m22339a(this.f21115a, z);
    }
}
