package e.a.u.a.f;

/* compiled from: SSECustomerKey.java */
/* loaded from: classes.dex */
public class o {

    /* renamed from: a  reason: collision with root package name */
    public final String f7816a = null;

    /* renamed from: b  reason: collision with root package name */
    public String f7817b;

    /* renamed from: c  reason: collision with root package name */
    public String f7818c;

    public String a() {
        return this.f7818c;
    }

    public String b() {
        return this.f7816a;
    }

    public String c() {
        return this.f7817b;
    }

    public static o c(String str) {
        if (str != null) {
            o oVar = new o();
            oVar.b(str);
            return oVar;
        }
        throw new IllegalArgumentException();
    }

    public void a(String str) {
        this.f7818c = str;
    }

    public o b(String str) {
        a(str);
        return this;
    }
}
