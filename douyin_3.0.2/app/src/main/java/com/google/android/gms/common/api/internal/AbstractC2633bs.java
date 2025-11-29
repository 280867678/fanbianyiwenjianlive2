package com.google.android.gms.common.api.internal;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.AbstractC2736p;
import com.google.android.gms.common.api.C2554a;
import com.google.android.gms.common.api.internal.C2669d;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.concurrent.TimeUnit;

/* renamed from: com.google.android.gms.common.api.internal.bs */
/* loaded from: classes.dex */
public interface AbstractC2633bs {
    /* renamed from: a */
    ConnectionResult mo19540a(long j, TimeUnit timeUnit);

    @Nullable
    /* renamed from: a */
    ConnectionResult mo19538a(@NonNull C2554a<?> aVar);

    /* renamed from: a */
    <A extends C2554a.AbstractC2556b, R extends AbstractC2736p, T extends C2669d.AbstractC2670a<R, A>> T mo19537a(@NonNull T t);

    /* renamed from: a */
    void mo19541a();

    /* renamed from: a */
    void mo19529a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    /* renamed from: a */
    boolean mo19530a(AbstractC2716s sVar);

    /* renamed from: b */
    ConnectionResult mo19528b();

    /* renamed from: b */
    <A extends C2554a.AbstractC2556b, T extends C2669d.AbstractC2670a<? extends AbstractC2736p, A>> T mo19527b(@NonNull T t);

    /* renamed from: c */
    void mo19524c();

    /* renamed from: f */
    boolean mo19517f();

    /* renamed from: g */
    boolean mo19515g();

    /* renamed from: h */
    void mo19513h();

    /* renamed from: i */
    void mo19511i();
}
