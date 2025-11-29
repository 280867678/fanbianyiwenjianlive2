package com.google.android.gms.auth.api.signin;

import android.os.Bundle;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.Scope;
import java.util.List;

/* loaded from: classes.dex */
public interface a {
    @KeepForSdk

    /* renamed from: a  reason: collision with root package name */
    public static final int f5730a = 1;
    @KeepForSdk

    /* renamed from: b  reason: collision with root package name */
    public static final int f5731b = 3;

    Bundle a();

    @KeepForSdk
    int b();

    @Nullable
    @KeepForSdk
    List<Scope> c();
}
