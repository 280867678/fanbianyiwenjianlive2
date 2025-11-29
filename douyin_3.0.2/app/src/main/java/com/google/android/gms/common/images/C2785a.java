package com.google.android.gms.common.images;

/* renamed from: com.google.android.gms.common.images.a */
/* loaded from: classes.dex */
public final class C2785a {

    /* renamed from: a */
    private final int f19376a;

    /* renamed from: b */
    private final int f19377b;

    public C2785a(int i, int i2) {
        this.f19376a = i;
        this.f19377b = i2;
    }

    /* renamed from: a */
    public final int m19096a() {
        return this.f19376a;
    }

    /* renamed from: b */
    public final int m19094b() {
        return this.f19377b;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2785a)) {
            return false;
        }
        C2785a aVar = (C2785a) obj;
        return this.f19376a == aVar.f19376a && this.f19377b == aVar.f19377b;
    }

    public final String toString() {
        int i = this.f19376a;
        int i2 = this.f19377b;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        return sb.toString();
    }

    /* renamed from: b */
    private static NumberFormatException m19093b(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16);
        sb.append("Invalid Size: \"");
        sb.append(str);
        sb.append("\"");
        throw new NumberFormatException(sb.toString());
    }

    /* renamed from: a */
    public static C2785a m19095a(String str) throws NumberFormatException {
        if (str != null) {
            int indexOf = str.indexOf(42);
            if (indexOf < 0) {
                indexOf = str.indexOf(120);
            }
            if (indexOf >= 0) {
                try {
                    return new C2785a(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
                } catch (NumberFormatException unused) {
                    throw m19093b(str);
                }
            } else {
                throw m19093b(str);
            }
        } else {
            throw new IllegalArgumentException("string must not be null");
        }
    }

    public final int hashCode() {
        int i = this.f19377b;
        int i2 = this.f19376a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }
}
