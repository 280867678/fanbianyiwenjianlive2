package com.google.android.gms.common.api;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3099p;

/* renamed from: com.google.android.gms.common.api.r */
/* loaded from: classes.dex */
public abstract class AbstractC3101r<R extends AbstractC3099p> implements AbstractC3100q<R> {
    /* renamed from: a */
    public abstract void mo21907a(@NonNull Status status);

    /* renamed from: a */
    public abstract void mo21906a(@NonNull R r);

    @Override // com.google.android.gms.common.api.AbstractC3100q
    @KeepForSdk
    /* renamed from: b */
    public final void mo21905b(@NonNull R r) {
        Status a = r.mo18209a();
        if (a.m22450d()) {
            mo21906a((AbstractC3101r<R>) r);
            return;
        }
        mo21907a(a);
        if (r instanceof AbstractC3096m) {
            try {
                ((AbstractC3096m) r).mo21829f();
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
