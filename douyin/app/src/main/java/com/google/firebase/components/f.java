package com.google.firebase.components;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.firebase.k.a;
import java.util.Set;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes.dex */
public interface f {
    @KeepForSdk
    <T> T a(Class<T> cls);

    @KeepForSdk
    <T> a<T> b(Class<T> cls);

    @KeepForSdk
    <T> a<Set<T>> c(Class<T> cls);

    @KeepForSdk
    <T> Set<T> d(Class<T> cls);
}
