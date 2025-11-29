package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.internal.k */
/* loaded from: classes.dex */
public interface AbstractC3067k {
    @KeepForSdk
    /* renamed from: a */
    Activity mo21936a();

    @KeepForSdk
    /* renamed from: a */
    <T extends LifecycleCallback> T mo21932a(String str, Class<T> cls);

    @KeepForSdk
    /* renamed from: a */
    void mo21933a(String str, @NonNull LifecycleCallback lifecycleCallback);

    @KeepForSdk
    /* renamed from: b */
    boolean mo21931b();

    @KeepForSdk
    /* renamed from: c */
    boolean mo21929c();

    @KeepForSdk
    void startActivityForResult(Intent intent, int i);
}
