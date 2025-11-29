package com.google.android.gms.common.api.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.b;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.i;
import com.google.android.gms.common.api.q;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class b1 implements q<Status> {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ v f5783a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ boolean f5784b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ i f5785c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ w0 f5786d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public b1(w0 w0Var, v vVar, boolean z, i iVar) {
        this.f5786d = w0Var;
        this.f5783a = vVar;
        this.f5784b = z;
        this.f5785c = iVar;
    }

    @Override // com.google.android.gms.common.api.q
    public final /* synthetic */ void a(@NonNull Status status) {
        Context context;
        Status status2 = status;
        context = this.f5786d.j;
        b.a(context).e();
        if (status2.d0() && this.f5786d.g()) {
            this.f5786d.j();
        }
        this.f5783a.a((v) status2);
        if (this.f5784b) {
            this.f5785c.d();
        }
    }
}
