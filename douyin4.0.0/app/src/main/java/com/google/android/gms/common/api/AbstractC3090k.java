package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC3099p;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.k */
/* loaded from: classes.dex */
public abstract class AbstractC3090k<R extends AbstractC3099p> {

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC3091a {
        @KeepForSdk
        /* renamed from: a */
        void mo21617a(Status status);
    }

    @NonNull
    /* renamed from: a */
    public abstract R mo21925a(long j, @NonNull TimeUnit timeUnit);

    /* renamed from: a */
    public abstract void mo21926a();

    /* renamed from: a */
    public abstract void mo21923a(@NonNull AbstractC3100q<? super R> qVar);

    /* renamed from: a */
    public abstract void mo21922a(@NonNull AbstractC3100q<? super R> qVar, long j, @NonNull TimeUnit timeUnit);

    @NonNull
    /* renamed from: d */
    public abstract R mo21920d();

    /* renamed from: e */
    public abstract boolean mo21919e();

    @KeepForSdk
    /* renamed from: a */
    public void mo21924a(@NonNull AbstractC3091a aVar) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* renamed from: a */
    public <S extends AbstractC3099p> AbstractC3103t<S> mo21921a(@NonNull AbstractC3102s<? super R, ? extends S> sVar) {
        throw new UnsupportedOperationException();
    }

    @Nullable
    /* renamed from: f */
    public Integer mo21918f() {
        throw new UnsupportedOperationException();
    }
}
