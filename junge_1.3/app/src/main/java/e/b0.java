package e;

/* loaded from: classes.dex */
public enum b0 {
    HTTP_1_0("http/1.0"),
    HTTP_1_1("http/1.1"),
    SPDY_3("spdy/3.1"),
    HTTP_2("h2"),
    H2_PRIOR_KNOWLEDGE("h2_prior_knowledge"),
    QUIC("quic");
    
    public static final a j = new Object(null) { // from class: e.b0.a
    };

    /* renamed from: b  reason: collision with root package name */
    public final String f2973b;

    b0(String str) {
        this.f2973b = str;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.f2973b;
    }
}
