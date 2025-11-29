package com.google.firebase.iid;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.tasks.k;
import javax.annotation.Nullable;

@KeepForSdk
/* loaded from: classes.dex */
public interface b {
    @KeepForSdk
    k<Void> a(String str);

    @KeepForSdk
    k<Void> a(String str, @Nullable String str2);

    @KeepForSdk
    k<Void> a(String str, String str2, String str3);

    @KeepForSdk
    k<String> a(String str, @Nullable String str2, String str3, String str4);

    @KeepForSdk
    boolean a();

    @KeepForSdk
    k<Void> b(String str);

    @KeepForSdk
    k<Void> b(String str, String str2, String str3);

    @KeepForSdk
    k<Void> b(String str, @Nullable String str2, String str3, String str4);

    @KeepForSdk
    boolean b();

    @KeepForSdk
    boolean c();
}
