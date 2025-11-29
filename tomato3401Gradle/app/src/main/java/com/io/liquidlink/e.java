package com.io.liquidlink;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.Callable;

/* loaded from: classes3.dex */
class e implements Callable {

    /* renamed from: a  reason: collision with root package name */
    private final Context f525a;

    /* renamed from: b  reason: collision with root package name */
    private final String f526b;
    private final f c;

    public e(Context context, String str, f fVar) {
        this.f525a = context;
        this.f526b = str;
        this.c = fVar;
    }

    /* renamed from: a */
    public SharedPreferences call() {
        SharedPreferences sharedPreferences = this.f525a.getSharedPreferences(this.f526b, 0);
        f fVar = this.c;
        if (fVar != null) {
            fVar.a(sharedPreferences);
        }
        return sharedPreferences;
    }
}
