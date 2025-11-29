package com.google.android.exoplayer2.util;

import androidx.annotation.NonNull;

/* renamed from: com.google.android.exoplayer2.util.u7 */
/* loaded from: classes6.dex */
public class C1919u7<T> {
    public final C1847s7<T> OooO00o;

    public C1919u7(Class<T> cls) {
        this.OooO00o = new C1847s7<>(cls);
    }

    @NonNull
    public static <T> C1919u7<T> OooO00o(Class<T> cls) {
        if (cls != null) {
            return new C1919u7<>(cls);
        }
        throw new RuntimeException("DRouter function class can't be null");
    }

    public T OooO0O0(Object... objArr) {
        return this.OooO00o.OooO0Oo(objArr);
    }

    public C1919u7<T> OooO0OO(String str) {
        this.OooO00o.OooO0oo(str);
        return this;
    }

    public C1919u7<T> OooO0Oo(Object obj) {
        this.OooO00o.OooO(obj);
        return this;
    }
}
