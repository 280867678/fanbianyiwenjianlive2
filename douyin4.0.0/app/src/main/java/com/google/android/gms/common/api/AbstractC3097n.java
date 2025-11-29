package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.IntentSender;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.internal.C3156aa;

/* renamed from: com.google.android.gms.common.api.n */
/* loaded from: classes.dex */
public abstract class AbstractC3097n<R extends AbstractC3099p> extends AbstractC3101r<R> {

    /* renamed from: a */
    private final Activity f21284a;

    /* renamed from: b */
    private final int f21285b;

    protected AbstractC3097n(@NonNull Activity activity, int i) {
        this.f21284a = (Activity) C3156aa.m21634a(activity, "Activity must not be null");
        this.f21285b = i;
    }

    @Override // com.google.android.gms.common.api.AbstractC3101r
    /* renamed from: a */
    public abstract void mo21906a(@NonNull R r);

    /* renamed from: b */
    public abstract void m21910b(@NonNull Status status);

    @Override // com.google.android.gms.common.api.AbstractC3101r
    @KeepForSdk
    /* renamed from: a */
    public final void mo21907a(@NonNull Status status) {
        if (status.m22451c()) {
            try {
                status.m22453a(this.f21284a, this.f21285b);
            } catch (IntentSender.SendIntentException e) {
                Log.e("ResolvingResultCallback", "Failed to start resolution", e);
                m21910b(new Status(8));
            }
        } else {
            m21910b(status);
        }
    }
}
