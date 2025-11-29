package com.google.android.gms.measurement.internal;

import java.util.List;
import java.util.Map;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.android.gms:play-services-measurement@@17.2.0 */
/* loaded from: classes.dex */
public final class m9 implements c4 {

    /* renamed from: a  reason: collision with root package name */
    private final /* synthetic */ l9 f6572a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m9(l9 l9Var) {
        this.f6572a = l9Var;
    }

    @Override // com.google.android.gms.measurement.internal.c4
    public final void a(String str, int i, Throwable th, byte[] bArr, Map<String, List<String>> map) {
        this.f6572a.a(str, i, th, bArr, map);
    }
}
