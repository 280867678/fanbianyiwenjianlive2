package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.p;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* loaded from: classes.dex */
public abstract class k<R extends p> {

    @KeepForSdk
    /* loaded from: classes.dex */
    public interface a {
        @KeepForSdk
        void a(Status status);
    }

    @NonNull
    public abstract R a();

    @NonNull
    public abstract R a(long j, @NonNull TimeUnit timeUnit);

    @KeepForSdk
    public void a(@NonNull a aVar) {
        throw new UnsupportedOperationException();
    }

    public abstract void a(@NonNull q<? super R> qVar);

    public abstract void a(@NonNull q<? super R> qVar, long j, @NonNull TimeUnit timeUnit);

    public abstract void b();

    public abstract boolean c();

    @Nullable
    public Integer d() {
        throw new UnsupportedOperationException();
    }

    @NonNull
    public <S extends p> t<S> a(@NonNull s<? super R, ? extends S> sVar) {
        throw new UnsupportedOperationException();
    }
}
