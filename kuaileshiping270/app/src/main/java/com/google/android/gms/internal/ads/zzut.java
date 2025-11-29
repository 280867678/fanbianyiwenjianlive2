package com.google.android.gms.internal.ads;

import android.view.Surface;
import androidx.annotation.Nullable;

/* loaded from: classes6.dex */
public final class zzut extends zzog {
    public zzut(Throwable th, @Nullable zzoh zzohVar, @Nullable Surface surface) {
        super(th, zzohVar);
        System.identityHashCode(surface);
        if (surface != null) {
            surface.isValid();
        }
    }
}
