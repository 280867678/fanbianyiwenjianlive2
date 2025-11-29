package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.ra0;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;

/* loaded from: classes6.dex */
public final class jb0 extends ra0.OooO00o {
    public final Gson OooO00o;

    public jb0(Gson gson) {
        this.OooO00o = gson;
    }

    public static jb0 OooO0o() {
        return OooO0oO(new Gson());
    }

    public static jb0 OooO0oO(Gson gson) {
        if (gson != null) {
            return new jb0(gson);
        }
        throw new NullPointerException("gson == null");
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    public ra0<?, a60> OooO0OO(Type type, Annotation[] annotationArr, Annotation[] annotationArr2, eb0 eb0Var) {
        return new kb0(this.OooO00o, this.OooO00o.getAdapter(TypeToken.get(type)));
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    public ra0<c60, ?> OooO0Oo(Type type, Annotation[] annotationArr, eb0 eb0Var) {
        return new lb0(this.OooO00o, this.OooO00o.getAdapter(TypeToken.get(type)));
    }
}
