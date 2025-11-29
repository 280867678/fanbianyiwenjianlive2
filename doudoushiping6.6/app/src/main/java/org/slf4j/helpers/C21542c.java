package org.slf4j.helpers;

/* renamed from: org.slf4j.helpers.c */
/* loaded from: classes.dex */
public class C21542c {

    /* renamed from: a */
    public static C21542c f66728a = new C21542c(null);

    /* renamed from: b */
    private String f66729b;

    /* renamed from: c */
    private Throwable f66730c;

    /* renamed from: d */
    private Object[] f66731d;

    public C21542c(String str) {
        this(str, null, null);
    }

    public C21542c(String str, Object[] objArr, Throwable th) {
        this.f66729b = str;
        this.f66730c = th;
        this.f66731d = objArr;
    }

    /* renamed from: a */
    public String m1064a() {
        return this.f66729b;
    }

    /* renamed from: b */
    public Object[] m1063b() {
        return this.f66731d;
    }

    /* renamed from: c */
    public Throwable m1062c() {
        return this.f66730c;
    }
}
