package retrofit2;

import com.tomatolive.library.utils.ConstantUtils;

/* loaded from: classes.dex */
public class HttpException extends RuntimeException {

    /* renamed from: a */
    private final transient C21806r<?> f67393a;
    private final int code;
    private final String message;

    /* renamed from: a */
    private static String m421a(C21806r<?> rVar) {
        C21811u.m255a(rVar, "response == null");
        return "HTTP " + rVar.m292b() + ConstantUtils.PLACEHOLDER_STR_ONE + rVar.m291c();
    }

    public HttpException(C21806r<?> rVar) {
        super(m421a(rVar));
        this.code = rVar.m292b();
        this.message = rVar.m291c();
        this.f67393a = rVar;
    }

    public int code() {
        return this.code;
    }

    public String message() {
        return this.message;
    }

    public C21806r<?> response() {
        return this.f67393a;
    }
}
