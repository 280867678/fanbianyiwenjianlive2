package retrofit2;

import java.util.Objects;

/* loaded from: classes3.dex */
public class HttpException extends RuntimeException {

    /* renamed from: a */
    public final int f44461a;

    /* renamed from: b */
    public final String f44462b;

    /* renamed from: c */
    public final transient Response<?> f44463c;

    public HttpException(Response<?> response) {
        super(m251a(response));
        this.f44461a = response.m171b();
        this.f44462b = response.m169d();
        this.f44463c = response;
    }

    /* renamed from: a */
    public static String m251a(Response<?> response) {
        Objects.requireNonNull(response, "response == null");
        return "HTTP " + response.m171b() + " " + response.m169d();
    }

    /* renamed from: b */
    public int m250b() {
        return this.f44461a;
    }
}
