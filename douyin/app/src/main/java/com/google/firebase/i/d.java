package com.google.firebase.i;

import com.google.android.gms.common.annotation.KeepForSdk;
import java.util.concurrent.Executor;

/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
@KeepForSdk
/* loaded from: classes.dex */
public interface d {
    @KeepForSdk
    <T> void a(Class<T> cls, b<? super T> bVar);

    @KeepForSdk
    <T> void a(Class<T> cls, Executor executor, b<? super T> bVar);

    @KeepForSdk
    <T> void b(Class<T> cls, b<? super T> bVar);
}
