package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC3099p;
import com.google.android.gms.common.api.C2917a;
import com.google.android.gms.common.api.internal.C3032d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.internal.bs */
/* loaded from: classes.dex */
public interface AbstractC2996bs {
    /* renamed from: a */
    ConnectionResult mo22125a(long j, TimeUnit timeUnit);

    @Nullable
    /* renamed from: a */
    ConnectionResult mo22123a(@NonNull C2917a<?> aVar);

    /* renamed from: a */
    <A extends C2917a.AbstractC2919b, R extends AbstractC3099p, T extends C3032d.AbstractC3033a<R, A>> T mo22122a(@NonNull T t);

    /* renamed from: a */
    void mo22126a();

    /* renamed from: a */
    void mo22114a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: a */
    boolean mo22115a(AbstractC3079s sVar);

    /* renamed from: b */
    ConnectionResult mo22113b();

    /* renamed from: b */
    <A extends C2917a.AbstractC2919b, T extends C3032d.AbstractC3033a<? extends AbstractC3099p, A>> T mo22112b(@NonNull T t);

    /* renamed from: c */
    void mo22109c();

    /* renamed from: f */
    boolean mo22102f();

    /* renamed from: g */
    boolean mo22100g();

    /* renamed from: h */
    void mo22098h();

    /* renamed from: i */
    void mo22096i();
}
