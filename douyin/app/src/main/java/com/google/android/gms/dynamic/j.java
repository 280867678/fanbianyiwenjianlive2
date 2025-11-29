package com.google.android.gms.dynamic;

import android.app.Activity;
import android.os.Bundle;
import com.google.android.gms.dynamic.a;

/* loaded from: classes.dex */
final class j implements a.AbstractC0225a {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ Activity f6132a;

    /* renamed from: b  reason: collision with root package name */
    private final /* synthetic */ Bundle f6133b;

    /* renamed from: c  reason: collision with root package name */
    private final /* synthetic */ Bundle f6134c;

    /* renamed from: d  reason: collision with root package name */
    private final /* synthetic */ a f6135d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public j(a aVar, Activity activity, Bundle bundle, Bundle bundle2) {
        this.f6135d = aVar;
        this.f6132a = activity;
        this.f6133b = bundle;
        this.f6134c = bundle2;
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final void a(e eVar) {
        e eVar2;
        eVar2 = this.f6135d.f6124a;
        eVar2.a(this.f6132a, this.f6133b, this.f6134c);
    }

    @Override // com.google.android.gms.dynamic.a.AbstractC0225a
    public final int getState() {
        return 0;
    }
}
