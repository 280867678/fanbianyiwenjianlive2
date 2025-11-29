package com.google.android.gms.common.api;

import androidx.annotation.NonNull;
import com.google.android.gms.common.api.p;

/* loaded from: classes.dex */
public abstract class t<R extends p> {
    @NonNull
    public abstract <S extends p> t<S> a(@NonNull s<? super R, ? extends S> sVar);

    public abstract void a(@NonNull r<? super R> rVar);
}
