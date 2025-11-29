package p067e.p068a.p069j;

/* renamed from: e.a.j.j */
/* loaded from: classes.dex */
public class BasicSessionCredentials implements AWSSessionCredentials {

    /* renamed from: a */
    public final String f11791a;

    /* renamed from: b */
    public final String f11792b;

    /* renamed from: c */
    public final String f11793c;

    public BasicSessionCredentials(String str, String str2, String str3) {
        this.f11791a = str;
        this.f11792b = str2;
        this.f11793c = str3;
    }

    @Override // p067e.p068a.p069j.AWSCredentials
    /* renamed from: a */
    public String mo10908a() {
        return this.f11791a;
    }

    @Override // p067e.p068a.p069j.AWSCredentials
    /* renamed from: b */
    public String mo10907b() {
        return this.f11792b;
    }

    @Override // p067e.p068a.p069j.AWSSessionCredentials
    public String getSessionToken() {
        return this.f11793c;
    }
}
