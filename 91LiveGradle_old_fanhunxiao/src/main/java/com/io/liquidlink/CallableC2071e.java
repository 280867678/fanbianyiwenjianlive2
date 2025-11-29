package com.io.liquidlink;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* access modifiers changed from: package-private */
/* renamed from: com.io.liquidlink.e */
public class CallableC2071e implements Callable {

    /* renamed from: a */
    private final Context f1454a;

    /* renamed from: b */
    private final String f1455b;

    /* renamed from: c */
    private final AbstractC2089f f1456c;

    public CallableC2071e(Context context, String str, AbstractC2089f fVar) {
        this.f1454a = context;
        this.f1455b = str;
        this.f1456c = fVar;
    }

    /* renamed from: a */
    public SharedPreferences call() {
        SharedPreferences sharedPreferences = this.f1454a.getSharedPreferences(this.f1455b, 0);
        AbstractC2089f fVar = this.f1456c;
        if (fVar != null) {
            fVar.mo33447a(sharedPreferences);
        }
        return sharedPreferences;
    }
}
