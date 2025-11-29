package com.google.android.gms.common.api;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2736p;

/* renamed from: com.google.android.gms.common.api.r */
/* loaded from: classes.dex */
public abstract class AbstractC2738r<R extends AbstractC2736p> implements AbstractC2737q<R> {
    /* renamed from: a */
    public abstract void mo19322a(@NonNull Status status);

    /* renamed from: a */
    public abstract void mo19321a(@NonNull R r);

    @Override // com.google.android.gms.common.api.AbstractC2737q
    @KeepForSdk
    /* renamed from: b */
    public final void mo19320b(@NonNull R r) {
        Status a = r.mo15624a();
        if (a.m19865d()) {
            mo19321a((AbstractC2738r<R>) r);
            return;
        }
        mo19322a(a);
        if (r instanceof AbstractC2733m) {
            try {
                ((AbstractC2733m) r).mo19244f();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(r);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("ResultCallbacks", sb.toString(), e);
            }
        }
    }
}
