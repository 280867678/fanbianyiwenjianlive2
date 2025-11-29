package io.fabric.sdk.android.services.p463c;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import io.fabric.sdk.android.AbstractC17568i;

/* renamed from: io.fabric.sdk.android.services.c.e */
/* loaded from: classes.dex */
public class C17603e implements AbstractC17602d {

    /* renamed from: a */
    private final SharedPreferences f55840a;

    /* renamed from: b */
    private final String f55841b;

    /* renamed from: c */
    private final Context f55842c;

    public C17603e(Context context, String str) {
        if (context != null) {
            this.f55842c = context;
            this.f55841b = str;
            this.f55840a = this.f55842c.getSharedPreferences(this.f55841b, 0);
            return;
        }
        throw new IllegalStateException("Cannot get directory before context has been set. Call Fabric.with() first");
    }

    @Deprecated
    public C17603e(AbstractC17568i iVar) {
        this(iVar.m18028u(), iVar.getClass().getName());
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17602d
    /* renamed from: a */
    public SharedPreferences mo17930a() {
        return this.f55840a;
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17602d
    /* renamed from: b */
    public SharedPreferences.Editor mo17928b() {
        return this.f55840a.edit();
    }

    @Override // io.fabric.sdk.android.services.p463c.AbstractC17602d
    @TargetApi(9)
    /* renamed from: a */
    public boolean mo17929a(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT < 9) {
            return editor.commit();
        }
        editor.apply();
        return true;
    }
}
