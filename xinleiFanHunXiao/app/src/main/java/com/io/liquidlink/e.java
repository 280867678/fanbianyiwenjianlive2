package com.io.liquidlink;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* loaded from: classes6.dex */
class e implements Callable {
    private final Context a;
    private final String b;
    private final f c;

    public e(Context context, String str, f fVar) {
        this.a = context;
        this.b = str;
        this.c = fVar;
    }

    /* renamed from: a */
    public SharedPreferences call() {
        SharedPreferences sharedPreferences = this.a.getSharedPreferences(this.b, 0);
        f fVar = this.c;
        if (fVar != null) {
            fVar.a(sharedPreferences);
        }
        return sharedPreferences;
    }
}
