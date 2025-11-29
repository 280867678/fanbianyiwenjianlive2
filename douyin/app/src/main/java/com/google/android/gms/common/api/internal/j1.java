package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.internal.c;

/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public final class j1 implements c.a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ g f5833a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j1(g gVar) {
        this.f5833a = gVar;
    }

    @Override // com.google.android.gms.common.api.internal.c.a
    public final void a(boolean z) {
        this.f5833a.A0.sendMessage(this.f5833a.A0.obtainMessage(1, Boolean.valueOf(z)));
    }
}
