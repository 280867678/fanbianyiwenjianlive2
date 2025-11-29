package com.google.android.gms.common.images;

/* renamed from: com.google.android.gms.common.images.a */
/* loaded from: classes.dex */
public final class C3148a {

    /* renamed from: a */
    private final int f21402a;

    /* renamed from: b */
    private final int f21403b;

    public C3148a(int i, int i2) {
        this.f21402a = i;
        this.f21403b = i2;
    }

    /* renamed from: a */
    public final int m21681a() {
        return this.f21402a;
    }

    /* renamed from: b */
    public final int m21679b() {
        return this.f21403b;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C3148a)) {
            return false;
        }
        C3148a aVar = (C3148a) obj;
        return this.f21402a == aVar.f21402a && this.f21403b == aVar.f21403b;
    }

    public final String toString() {
        int i = this.f21402a;
        int i2 = this.f21403b;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        return sb.toString();
    }

    /* renamed from: b */
    private static NumberFormatException m21678b(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16);
        sb.append("Invalid Size: \"");
        sb.append(str);
        sb.append("\"");
        throw new NumberFormatException(sb.toString());
    }

    /* renamed from: a */
    public static C3148a m21680a(String str) throws NumberFormatException {
        if (str != null) {
            int indexOf = str.indexOf(42);
            if (indexOf < 0) {
                indexOf = str.indexOf(120);
            }
            if (indexOf >= 0) {
                try {
                    return new C3148a(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
                } catch (NumberFormatException unused) {
                    throw m21678b(str);
                }
            } else {
                throw m21678b(str);
            }
        } else {
            throw new IllegalArgumentException("string must not be null");
        }
    }

    public final int hashCode() {
        int i = this.f21403b;
        int i2 = this.f21402a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }
}
