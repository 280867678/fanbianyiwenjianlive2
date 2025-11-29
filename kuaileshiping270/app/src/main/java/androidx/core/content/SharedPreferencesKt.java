package androidx.core.content;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import com.google.android.exoplayer2.util.AbstractC2015wv;
import com.google.android.exoplayer2.util.C1907tw;
import com.google.android.exoplayer2.util.C2122zs;

/* loaded from: classes3.dex */
public final class SharedPreferencesKt {
    @SuppressLint({"ApplySharedPref"})
    public static final void edit(SharedPreferences sharedPreferences, boolean z, AbstractC2015wv<? super SharedPreferences.Editor, C2122zs> wvVar) {
        C1907tw.OooO0o0(sharedPreferences, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        SharedPreferences.Editor edit = sharedPreferences.edit();
        C1907tw.OooO0Oo(edit, "editor");
        wvVar.invoke(edit);
        if (z) {
            edit.commit();
        } else {
            edit.apply();
        }
    }

    public static /* synthetic */ void edit$default(SharedPreferences sharedPreferences, boolean z, AbstractC2015wv wvVar, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        C1907tw.OooO0o0(sharedPreferences, "<this>");
        C1907tw.OooO0o0(wvVar, "action");
        SharedPreferences.Editor edit = sharedPreferences.edit();
        C1907tw.OooO0Oo(edit, "editor");
        wvVar.invoke(edit);
        if (z) {
            edit.commit();
        } else {
            edit.apply();
        }
    }
}
