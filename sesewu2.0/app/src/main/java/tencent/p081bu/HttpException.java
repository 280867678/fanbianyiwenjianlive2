package tencent.p081bu;

import java.util.Objects;
import tencent.p332jt.C2793i0;

/* renamed from: tencent.bu.j */
/* loaded from: classes.dex */
public class HttpException extends RuntimeException {
    private final int code;
    private final String message;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HttpException(Response<?> a0Var) {
        super("HTTP " + a0Var.f6238a.f12173c + " " + a0Var.f6238a.f12174d);
        Objects.requireNonNull(a0Var, "response == null");
        C2793i0 i0Var = a0Var.f6238a;
        this.code = i0Var.f12173c;
        this.message = i0Var.f12174d;
    }

    /* renamed from: a */
    public int m9585a() {
        return this.code;
    }
}
