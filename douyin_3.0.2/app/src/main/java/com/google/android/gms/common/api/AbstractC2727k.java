package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.api.AbstractC2736p;
import java.util.concurrent.TimeUnit;

@KeepForSdk
/* renamed from: com.google.android.gms.common.api.k */
/* loaded from: classes.dex */
public abstract class AbstractC2727k<R extends AbstractC2736p> {

    @KeepForSdk
    /* renamed from: com.google.android.gms.common.api.k$a */
    /* loaded from: classes.dex */
    public interface AbstractC2728a {
        @KeepForSdk
        /* renamed from: a */
        void mo19032a(Status status);
    }

    @NonNull
    /* renamed from: a */
    public abstract R mo19340a(long j, @NonNull TimeUnit timeUnit);

    /* renamed from: a */
    public abstract void mo19341a();

    /* renamed from: a */
    public abstract void mo19338a(@NonNull AbstractC2737q<? super R> qVar);

    /* renamed from: a */
    public abstract void mo19337a(@NonNull AbstractC2737q<? super R> qVar, long j, @NonNull TimeUnit timeUnit);

    @NonNull
    /* renamed from: d */
    public abstract R mo19335d();

    /* renamed from: e */
    public abstract boolean mo19334e();

    @KeepForSdk
    /* renamed from: a */
    public void mo19339a(@NonNull AbstractC2728a aVar) {
        throw new UnsupportedOperationException();
    }

    @NonNull
    /* renamed from: a */
    public <S extends AbstractC2736p> AbstractC2740t<S> mo19336a(@NonNull AbstractC2739s<? super R, ? extends S> sVar) {
        throw new UnsupportedOperationException();
    }

    @Nullable
    /* renamed from: f */
    public Integer mo19333f() {
        throw new UnsupportedOperationException();
    }
}
