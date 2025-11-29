package d.c.b.a.e;

import android.text.TextUtils;

/* compiled from: Header.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final String f7367a;

    /* renamed from: b  reason: collision with root package name */
    private final String f7368b;

    public a(String str, String str2) {
        this.f7367a = str;
        this.f7368b = str2;
    }

    public final String a() {
        return this.f7367a;
    }

    public final String b() {
        return this.f7368b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return TextUtils.equals(this.f7367a, aVar.f7367a) && TextUtils.equals(this.f7368b, aVar.f7368b);
    }

    public int hashCode() {
        return (this.f7367a.hashCode() * 31) + this.f7368b.hashCode();
    }

    public String toString() {
        return "Header[name=" + this.f7367a + ",value=" + this.f7368b + "]";
    }
}
