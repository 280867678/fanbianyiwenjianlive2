package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.k;
import com.google.android.gms.common.internal.z;
import com.google.android.gms.tasks.l;
import java.util.concurrent.TimeUnit;

/* loaded from: classes.dex */
final class s0 implements k.a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ k f6033a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ l f6034b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ z.a f6035c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ z.b f6036d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public s0(k kVar, l lVar, z.a aVar, z.b bVar) {
        this.f6033a = kVar;
        this.f6034b = lVar;
        this.f6035c = aVar;
        this.f6036d = bVar;
    }

    @Override // com.google.android.gms.common.api.k.a
    public final void a(Status status) {
        if (status.d0()) {
            this.f6034b.a((l) this.f6035c.a(this.f6033a.a(0L, TimeUnit.MILLISECONDS)));
            return;
        }
        this.f6034b.a((Exception) this.f6036d.a(status));
    }
}
