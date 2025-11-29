package com.p037io.liquidlink;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* renamed from: com.io.liquidlink.e */
/* loaded from: classes6.dex */
class CallableC3055e implements Callable {

    /* renamed from: a */
    private final Context f1284a;

    /* renamed from: b */
    private final String f1285b;

    /* renamed from: c */
    private final AbstractC3073f f1286c;

    public CallableC3055e(Context context, String str, AbstractC3073f fVar) {
        this.f1284a = context;
        this.f1285b = str;
        this.f1286c = fVar;
    }

    /* renamed from: a */
    public SharedPreferences call() {
        SharedPreferences sharedPreferences = this.f1284a.getSharedPreferences(this.f1285b, 0);
        AbstractC3073f fVar = this.f1286c;
        if (fVar != null) {
            fVar.m1521a(sharedPreferences);
        }
        return sharedPreferences;
    }
}
