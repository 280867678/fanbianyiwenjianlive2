package com;

/* compiled from: ۢۖۢۖۢۖۢۖۖۢۢۢۖۖۢۖۢۖۢۖۢۖۖۢۖۢۢۢۖۖ */
/* renamed from: com.qh */
/* loaded from: classes6.dex */
public final class C11401qh {

    /* renamed from: a */
    public boolean f39032a;

    /* renamed from: b */
    public String[] f39033b;

    /* renamed from: c */
    public String[] f39034c;

    /* renamed from: d */
    public boolean f39035d;

    public C11401qh(C11402qi qiVar) {
        this.f39032a = qiVar.f39039a;
        this.f39033b = qiVar.f39041c;
        this.f39034c = qiVar.f39042d;
        this.f39035d = qiVar.f39040b;
    }

    public C11401qh(boolean z) {
        this.f39032a = z;
    }

    /* renamed from: a */
    public C11401qh m33676a(EnumC8050lT... lTVarArr) {
        if (this.f39032a) {
            String[] strArr = new String[lTVarArr.length];
            for (int i = 0; i < lTVarArr.length; i++) {
                strArr[i] = lTVarArr[i].javaName;
            }
            m33674b(strArr);
            return this;
        }
        throw new IllegalStateException("no TLS versions for cleartext connections");
    }

    /* renamed from: a */
    public C11401qh m33675a(String... strArr) {
        if (!this.f39032a) {
            throw new IllegalStateException("no cipher suites for cleartext connections");
        } else if (strArr.length != 0) {
            this.f39033b = (String[]) strArr.clone();
            return this;
        } else {
            throw new IllegalArgumentException("At least one cipher suite is required");
        }
    }

    /* renamed from: b */
    public C11401qh m33674b(String... strArr) {
        if (!this.f39032a) {
            throw new IllegalStateException("no TLS versions for cleartext connections");
        } else if (strArr.length != 0) {
            this.f39034c = (String[]) strArr.clone();
            return this;
        } else {
            throw new IllegalArgumentException("At least one TLS version is required");
        }
    }
}
