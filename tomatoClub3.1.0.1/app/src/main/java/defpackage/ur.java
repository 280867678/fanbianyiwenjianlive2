package defpackage;

import android.annotation.TargetApi;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import io.fabric.sdk.android.h;

/* compiled from: PreferenceStoreImpl.java */
/* renamed from: ur  reason: default package */
/* loaded from: classes2.dex */
public class ur implements tr {
    private final SharedPreferences a;
    private final String b;
    private final Context c;

    public ur(Context context, String str) {
        if (context != null) {
            this.c = context;
            this.b = str;
            this.a = this.c.getSharedPreferences(this.b, 0);
            return;
        }
        throw new IllegalStateException("Cannot get directory before context has been set. Call Fabric.with() first");
    }

    @Override // defpackage.tr
    public SharedPreferences.Editor a() {
        return this.a.edit();
    }

    @Override // defpackage.tr
    public SharedPreferences get() {
        return this.a;
    }

    @Override // defpackage.tr
    @TargetApi(9)
    public boolean a(SharedPreferences.Editor editor) {
        if (Build.VERSION.SDK_INT < 9) {
            return editor.commit();
        }
        editor.apply();
        return true;
    }

    @Deprecated
    public ur(h hVar) {
        this(hVar.d(), hVar.getClass().getName());
    }
}
