package com.google.android.gms.common.api;

import android.app.Activity;
import android.content.IntentSender;
import android.util.Log;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.p;
import com.google.android.gms.common.internal.a0;

/* loaded from: classes.dex */
public abstract class n<R extends p> extends r<R> {

    /* renamed from: a  reason: collision with root package name */
    private final Activity f5922a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5923b;

    protected n(@NonNull Activity activity, int i) {
        this.f5922a = (Activity) a0.a(activity, "Activity must not be null");
        this.f5923b = i;
    }

    @Override // com.google.android.gms.common.api.r
    @KeepForSdk
    public final void a(@NonNull Status status) {
        if (status.a0()) {
            try {
                status.a(this.f5922a, this.f5923b);
            } catch (IntentSender.SendIntentException e) {
                Log.e("ResolvingResultCallback", "Failed to start resolution", e);
                b(new Status(8));
            }
        } else {
            b(status);
        }
    }

    public abstract void b(@NonNull Status status);

    @Override // com.google.android.gms.common.api.r
    public abstract void b(@NonNull R r);
}
