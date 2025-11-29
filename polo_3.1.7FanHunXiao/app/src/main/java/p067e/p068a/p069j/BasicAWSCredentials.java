package p067e.p068a.p069j;

/* renamed from: e.a.j.i */
/* loaded from: classes.dex */
public class BasicAWSCredentials implements AWSCredentials {

    /* renamed from: a */
    public final String f11789a;

    /* renamed from: b */
    public final String f11790b;

    public BasicAWSCredentials(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Access key cannot be null.");
        } else if (str2 != null) {
            this.f11789a = str;
            this.f11790b = str2;
        } else {
            throw new IllegalArgumentException("Secret key cannot be null.");
        }
    }

    @Override // p067e.p068a.p069j.AWSCredentials
    /* renamed from: a */
    public String mo10908a() {
        return this.f11789a;
    }

    @Override // p067e.p068a.p069j.AWSCredentials
    /* renamed from: b */
    public String mo10907b() {
        return this.f11790b;
    }
}
