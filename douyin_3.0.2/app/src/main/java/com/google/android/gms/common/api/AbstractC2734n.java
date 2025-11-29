package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.IntentSender;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.internal.C2793aa;

/* renamed from: com.google.android.gms.common.api.n */
/* loaded from: classes.dex */
public abstract class AbstractC2734n<R extends AbstractC2736p> extends AbstractC2738r<R> {

    /* renamed from: a */
    private final Activity f19258a;

    /* renamed from: b */
    private final int f19259b;

    protected AbstractC2734n(@NonNull Activity activity, int i) {
        this.f19258a = (Activity) C2793aa.m19049a(activity, "Activity must not be null");
        this.f19259b = i;
    }

    @Override // com.google.android.gms.common.api.AbstractC2738r
    /* renamed from: a */
    public abstract void mo19321a(@NonNull R r);

    /* renamed from: b */
    public abstract void m19325b(@NonNull Status status);

    @Override // com.google.android.gms.common.api.AbstractC2738r
    @KeepForSdk
    /* renamed from: a */
    public final void mo19322a(@NonNull Status status) {
        if (status.m19866c()) {
            try {
                status.m19868a(this.f19258a, this.f19259b);
            } catch (IntentSender.SendIntentException e) {
                Log.e("ResolvingResultCallback", "Failed to start resolution", e);
                m19325b(new Status(8));
            }
        } else {
            m19325b(status);
        }
    }
}
