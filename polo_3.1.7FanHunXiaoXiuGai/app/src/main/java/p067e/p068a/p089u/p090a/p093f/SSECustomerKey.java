package p067e.p068a.p089u.p090a.p093f;

/* renamed from: e.a.u.a.f.o */
/* loaded from: classes.dex */
public class SSECustomerKey {

    /* renamed from: a */
    public final String f12058a = null;

    /* renamed from: b */
    public String f12059b;

    /* renamed from: c */
    public String f12060c;

    /* renamed from: a */
    public String m10552a() {
        return this.f12060c;
    }

    /* renamed from: b */
    public String m10550b() {
        return this.f12058a;
    }

    /* renamed from: c */
    public String m10548c() {
        return this.f12059b;
    }

    /* renamed from: c */
    public static SSECustomerKey m10547c(String str) {
        if (str != null) {
            SSECustomerKey oVar = new SSECustomerKey();
            oVar.m10549b(str);
            return oVar;
        }
        throw new IllegalArgumentException();
    }

    /* renamed from: a */
    public void m10551a(String str) {
        this.f12060c = str;
    }

    /* renamed from: b */
    public SSECustomerKey m10549b(String str) {
        m10551a(str);
        return this;
    }
}
