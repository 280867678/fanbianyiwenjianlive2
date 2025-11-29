package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.common.annotation.KeepForSdk;

@KeepForSdk
/* loaded from: classes.dex */
public interface e {
    @KeepForSdk
    View a(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle);

    @KeepForSdk
    void a();

    @KeepForSdk
    void a(Activity activity, Bundle bundle, Bundle bundle2);

    @KeepForSdk
    void a(Bundle bundle);

    @KeepForSdk
    void b();

    @KeepForSdk
    void b(Bundle bundle);

    @KeepForSdk
    void c();

    @KeepForSdk
    void onLowMemory();

    @KeepForSdk
    void onPause();

    @KeepForSdk
    void onStart();

    @KeepForSdk
    void onStop();
}
