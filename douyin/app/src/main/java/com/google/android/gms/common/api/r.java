package com.google.android.gms.common.api;

import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
public abstract class r<R extends p> implements q<R> {
    public abstract void a(@NonNull Status status);

    @Override // com.google.android.gms.common.api.q
    @KeepForSdk
    public final void a(@NonNull R r) {
        Status U = r.U();
        if (U.d0()) {
            b(r);
            return;
        }
        a(U);
        if (r instanceof m) {
            try {
                ((m) r).release();
            } catch (RuntimeException e) {
                String valueOf = String.valueOf(r);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf).length() + 18);
                sb.append("Unable to release ");
                sb.append(valueOf);
                Log.w("ResultCallbacks", sb.toString(), e);
            }
        }
    }

    public abstract void b(@NonNull R r);
}
