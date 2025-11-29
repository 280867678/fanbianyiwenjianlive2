package com.google.android.gms.common.images;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    private final int f5960a;

    /* renamed from: b  reason: collision with root package name */
    private final int f5961b;

    public a(int i, int i2) {
        this.f5960a = i;
        this.f5961b = i2;
    }

    public final int a() {
        return this.f5961b;
    }

    public final int b() {
        return this.f5960a;
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f5960a == aVar.f5960a && this.f5961b == aVar.f5961b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.f5961b;
        int i2 = this.f5960a;
        return i ^ ((i2 >>> 16) | (i2 << 16));
    }

    public final String toString() {
        int i = this.f5960a;
        int i2 = this.f5961b;
        StringBuilder sb = new StringBuilder(23);
        sb.append(i);
        sb.append("x");
        sb.append(i2);
        return sb.toString();
    }

    public static a a(String str) throws NumberFormatException {
        if (str != null) {
            int indexOf = str.indexOf(42);
            if (indexOf < 0) {
                indexOf = str.indexOf(120);
            }
            if (indexOf >= 0) {
                try {
                    return new a(Integer.parseInt(str.substring(0, indexOf)), Integer.parseInt(str.substring(indexOf + 1)));
                } catch (NumberFormatException unused) {
                    throw b(str);
                }
            } else {
                throw b(str);
            }
        } else {
            throw new IllegalArgumentException("string must not be null");
        }
    }

    private static NumberFormatException b(String str) {
        StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 16);
        sb.append("Invalid Size: \"");
        sb.append(str);
        sb.append("\"");
        throw new NumberFormatException(sb.toString());
    }
}
