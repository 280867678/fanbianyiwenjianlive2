package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public interface k {
    @KeepForSdk
    <T extends LifecycleCallback> T a(String str, Class<T> cls);

    @KeepForSdk
    void a(String str, @NonNull LifecycleCallback lifecycleCallback);

    @KeepForSdk
    boolean a();

    @KeepForSdk
    Activity d();

    @KeepForSdk
    boolean g();

    @KeepForSdk
    void startActivityForResult(Intent intent, int i);
}
