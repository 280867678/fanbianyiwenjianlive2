package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.util.ra0;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Optional;
import javax.annotation.Nullable;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

@IgnoreJRERequirement
/* loaded from: classes6.dex */
public final class ya0 extends ra0.OooO00o {
    public static final ra0.OooO00o OooO00o = new ya0();

    @IgnoreJRERequirement
    /* loaded from: classes6.dex */
    public static final class OooO00o<T> implements ra0<c60, Optional<T>> {
        public final ra0<c60, T> OooO00o;

        public OooO00o(ra0<c60, T> ra0Var) {
            this.OooO00o = ra0Var;
        }

        /* renamed from: OooO0O0 */
        public Optional<T> OooO00o(c60 c60Var) throws IOException {
            return Optional.ofNullable(this.OooO00o.OooO00o(c60Var));
        }
    }

    @Override // com.google.android.exoplayer2.util.ra0.OooO00o
    @Nullable
    public ra0<c60, ?> OooO0Oo(Type type, Annotation[] annotationArr, eb0 eb0Var) {
        if (ra0.OooO00o.OooO0O0(type) != Optional.class) {
            return null;
        }
        return new OooO00o(eb0Var.OooO0oo(ra0.OooO00o.OooO00o(0, (ParameterizedType) type), annotationArr));
    }
}
