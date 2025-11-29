package tencent.p081bu;

import javax.annotation.Nullable;
import tencent.p332jt.AbstractC2797k0;
import tencent.p332jt.C2793i0;

/* renamed from: tencent.bu.a0 */
/* loaded from: classes.dex */
public final class Response<T> {

    /* renamed from: a */
    public final C2793i0 f6238a;
    @Nullable

    /* renamed from: b */
    public final T f6239b;

    public Response(C2793i0 i0Var, @Nullable T t, @Nullable AbstractC2797k0 k0Var) {
        this.f6238a = i0Var;
        this.f6239b = t;
    }

    /* renamed from: b */
    public static <T> Response<T> m9612b(@Nullable T t, C2793i0 i0Var) {
        if (i0Var.m7642q()) {
            return new Response<>(i0Var, t, null);
        }
        throw new IllegalArgumentException("rawResponse must be successful response");
    }

    /* renamed from: a */
    public boolean m9613a() {
        return this.f6238a.m7642q();
    }

    public String toString() {
        return this.f6238a.toString();
    }
}
