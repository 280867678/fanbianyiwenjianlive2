package com.google.firebase;

import android.content.Context;
import com.google.firebase.k.a;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: com.google.firebase:firebase-common@@19.0.0 */
/* loaded from: classes.dex */
public final /* synthetic */ class c implements a {

    /* renamed from: a  reason: collision with root package name */
    private final d f7022a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f7023b;

    private c(d dVar, Context context) {
        this.f7022a = dVar;
        this.f7023b = context;
    }

    public static a a(d dVar, Context context) {
        return new c(dVar, context);
    }

    @Override // com.google.firebase.k.a
    public Object get() {
        return d.a(this.f7022a, this.f7023b);
    }
}
