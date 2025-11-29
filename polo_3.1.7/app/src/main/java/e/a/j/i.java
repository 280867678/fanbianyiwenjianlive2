package e.a.j;

/* compiled from: BasicAWSCredentials.java */
/* loaded from: classes.dex */
public class i implements c {

    /* renamed from: a  reason: collision with root package name */
    public final String f7569a;

    /* renamed from: b  reason: collision with root package name */
    public final String f7570b;

    public i(String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("Access key cannot be null.");
        } else if (str2 != null) {
            this.f7569a = str;
            this.f7570b = str2;
        } else {
            throw new IllegalArgumentException("Secret key cannot be null.");
        }
    }

    @Override // e.a.j.c
    public String a() {
        return this.f7569a;
    }

    @Override // e.a.j.c
    public String b() {
        return this.f7570b;
    }
}
