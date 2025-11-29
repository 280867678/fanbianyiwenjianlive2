package com.google.android.exoplayer2.util;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import androidx.collection.ArrayMap;
import java.util.Map;

/* renamed from: com.google.android.exoplayer2.util.x6 */
/* loaded from: classes6.dex */
public class C2027x6<T> {
    public Bundle OooO0O0 = new Bundle();
    public Map<String, Object> OooO0OO = new ArrayMap();
    public final T OooO00o = this;

    @NonNull
    public Map<String, Object> OooO00o() {
        return this.OooO0OO;
    }

    @NonNull
    public Bundle OooO0O0() {
        return this.OooO0O0;
    }

    public int OooO0OO(String str) {
        return this.OooO0O0.getInt(str);
    }

    public int[] OooO0Oo(String str) {
        return this.OooO0O0.getIntArray(str);
    }

    public String OooO0o(String str) {
        return this.OooO0O0.getString(str);
    }

    public <M extends Parcelable> M OooO0o0(String str) {
        return (M) this.OooO0O0.getParcelable(str);
    }

    public T OooO0oO(String str, String str2) {
        this.OooO0O0.putString(str, str2);
        return this.OooO00o;
    }
}
