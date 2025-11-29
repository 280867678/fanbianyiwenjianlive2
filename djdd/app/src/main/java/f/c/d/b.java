package f.c.d;

import java.util.Arrays;

/* compiled from: BaseOutDo.java */
/* loaded from: classes.dex */
public abstract class b implements e {

    /* renamed from: a  reason: collision with root package name */
    private String f11514a;

    /* renamed from: b  reason: collision with root package name */
    private String f11515b;

    /* renamed from: c  reason: collision with root package name */
    private String[] f11516c;

    public String a() {
        return this.f11514a;
    }

    public abstract Object b();

    public void b(String str) {
        this.f11515b = str;
    }

    public String[] c() {
        return this.f11516c;
    }

    public String d() {
        return this.f11515b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(64);
        sb.append("BaseOutDo [api=");
        sb.append(this.f11514a);
        sb.append(", v=");
        sb.append(this.f11515b);
        sb.append(", ret=");
        sb.append(Arrays.toString(this.f11516c));
        sb.append("]");
        return sb.toString();
    }

    public void a(String str) {
        this.f11514a = str;
    }

    public void a(String[] strArr) {
        this.f11516c = strArr;
    }
}
