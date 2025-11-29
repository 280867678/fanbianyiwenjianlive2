package external.org.apache.commons.lang3.builder;

/* loaded from: classes2.dex */
public class ToStringBuilder implements Builder<String> {

    /* renamed from: a */
    public static volatile ToStringStyle f35306a = ToStringStyle.f35310a;

    /* renamed from: b */
    public final StringBuffer f35307b;

    /* renamed from: c */
    public final Object f35308c;

    /* renamed from: d */
    public final ToStringStyle f35309d;

    /* renamed from: a */
    public ToStringBuilder m6009a(String str, Object obj) {
        this.f35309d.m5992a(this.f35307b, str, obj, (Boolean) null);
        return this;
    }

    /* renamed from: b */
    public StringBuffer m6008b() {
        return this.f35307b;
    }

    /* renamed from: c */
    public ToStringStyle m6007c() {
        return this.f35309d;
    }

    public String toString() {
        if (m6010a() == null) {
            m6008b().append(m6007c().m5976b());
        } else {
            this.f35309d.m6001a(m6008b(), m6010a());
        }
        return m6008b().toString();
    }

    /* renamed from: a */
    public Object m6010a() {
        return this.f35308c;
    }
}
