package com.tencent.p352a.p353a.p354a.p355a;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;

/* renamed from: com.tencent.a.a.a.a.d */
/* loaded from: classes5.dex */
final class C12162d extends AbstractC12164f {
    public C12162d(Context context) {
        super(context);
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: a */
    protected final void mo31146a(String str) {
        synchronized (this) {
            Log.i("MID", "write mid to sharedPreferences");
            SharedPreferences.Editor edit = PreferenceManager.getDefaultSharedPreferences(this.f41248a).edit();
            edit.putString(C12166h.m31132f("4kU71lN96TJUomD1vOU9lgj9Tw=="), str);
            edit.commit();
        }
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: a */
    protected final boolean mo31148a() {
        return true;
    }

    @Override // com.tencent.p352a.p353a.p354a.p355a.AbstractC12164f
    /* renamed from: b */
    protected final String mo31145b() {
        String string;
        synchronized (this) {
            Log.i("MID", "read mid from sharedPreferences");
            string = PreferenceManager.getDefaultSharedPreferences(this.f41248a).getString(C12166h.m31132f("4kU71lN96TJUomD1vOU9lgj9Tw=="), null);
        }
        return string;
    }
}
