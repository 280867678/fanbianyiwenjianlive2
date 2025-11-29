package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.k */
/* loaded from: classes.dex */
public interface AbstractC2704k {
    @KeepForSdk
    /* renamed from: a */
    Activity mo19351a();

    @KeepForSdk
    /* renamed from: a */
    <T extends LifecycleCallback> T mo19347a(String str, Class<T> cls);

    @KeepForSdk
    /* renamed from: a */
    void mo19348a(String str, @NonNull LifecycleCallback lifecycleCallback);

    @KeepForSdk
    /* renamed from: b */
    boolean mo19346b();

    @KeepForSdk
    /* renamed from: c */
    boolean mo19344c();

    @KeepForSdk
    void startActivityForResult(Intent intent, int i);
}
