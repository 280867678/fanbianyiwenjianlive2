package com.google.android.exoplayer2.util;

import java.lang.reflect.Method;
import java.util.Collections;
import java.util.List;

/* loaded from: classes6.dex */
public final class va0 {
    public final Method OooO00o;
    public final List<?> OooO0O0;

    public va0(Method method, List<?> list) {
        this.OooO00o = method;
        this.OooO0O0 = Collections.unmodifiableList(list);
    }

    public Method OooO00o() {
        return this.OooO00o;
    }

    public String toString() {
        return String.format("%s.%s() %s", this.OooO00o.getDeclaringClass().getName(), this.OooO00o.getName(), this.OooO0O0);
    }
}
