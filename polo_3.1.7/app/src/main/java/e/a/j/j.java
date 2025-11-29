package e.a.j;

/* compiled from: BasicSessionCredentials.java */
/* loaded from: classes.dex */
public class j implements f {

    /* renamed from: a  reason: collision with root package name */
    public final String f7571a;

    /* renamed from: b  reason: collision with root package name */
    public final String f7572b;

    /* renamed from: c  reason: collision with root package name */
    public final String f7573c;

    public j(String str, String str2, String str3) {
        this.f7571a = str;
        this.f7572b = str2;
        this.f7573c = str3;
    }

    @Override // e.a.j.c
    public String a() {
        return this.f7571a;
    }

    @Override // e.a.j.c
    public String b() {
        return this.f7572b;
    }

    @Override // e.a.j.f
    public String getSessionToken() {
        return this.f7573c;
    }
}
