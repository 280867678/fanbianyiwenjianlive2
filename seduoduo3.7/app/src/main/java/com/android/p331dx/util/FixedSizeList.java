package com.android.p331dx.util;

import java.util.Arrays;

/* renamed from: com.android.dx.util.FixedSizeList */
/* loaded from: classes.dex */
public class FixedSizeList extends MutabilityControl implements ToHuman {

    /* renamed from: b */
    public Object[] f11129b;

    public FixedSizeList(int i) {
        super(i != 0);
        try {
            this.f11129b = new Object[i];
        } catch (NegativeArraySizeException unused) {
            throw new IllegalArgumentException("size < 0");
        }
    }

    /* renamed from: a */
    public String m33321a(String str, String str2, String str3) {
        return m33320a(str, str2, str3, true);
    }

    /* renamed from: b */
    public String m33319b(String str, String str2, String str3) {
        return m33320a(str, str2, str3, false);
    }

    /* renamed from: c */
    public String mo33264c() {
        String name = getClass().getName();
        return m33320a(name.substring(name.lastIndexOf(46) + 1) + '{', ", ", "}", true);
    }

    /* renamed from: d */
    public final Object m33317d(int i) {
        return this.f11129b[i];
    }

    /* renamed from: e */
    public final Object m33316e(int i) {
        if (i < 0) {
            throw new IndexOutOfBoundsException("n < 0");
        }
        throw new IndexOutOfBoundsException("n >= size()");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return Arrays.equals(this.f11129b, ((FixedSizeList) obj).f11129b);
    }

    public int hashCode() {
        return Arrays.hashCode(this.f11129b);
    }

    /* renamed from: q */
    public void mo33282q() {
        int length = this.f11129b.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f11129b[i2] != null) {
                i++;
            }
        }
        if (length != i) {
            m33272k();
            Object[] objArr = new Object[i];
            int i3 = 0;
            for (int i4 = 0; i4 < length; i4++) {
                Object obj = this.f11129b[i4];
                if (obj != null) {
                    objArr[i3] = obj;
                    i3++;
                }
            }
            this.f11129b = objArr;
            if (i == 0) {
                mo33273j();
            }
        }
    }

    public final int size() {
        return this.f11129b.length;
    }

    public String toString() {
        String name = getClass().getName();
        return m33320a(name.substring(name.lastIndexOf(46) + 1) + '{', ", ", "}", false);
    }

    /* renamed from: a */
    public final void m33322a(int i, Object obj) {
        m33272k();
        try {
            this.f11129b[i] = obj;
        } catch (ArrayIndexOutOfBoundsException unused) {
            m33316e(i);
            throw null;
        }
    }

    /* renamed from: c */
    public final Object m33318c(int i) {
        try {
            Object obj = this.f11129b[i];
            if (obj != null) {
                return obj;
            }
            throw new NullPointerException("unset: " + i);
        } catch (ArrayIndexOutOfBoundsException unused) {
            m33316e(i);
            throw null;
        }
    }

    /* renamed from: a */
    public final String m33320a(String str, String str2, String str3, boolean z) {
        int length = this.f11129b.length;
        StringBuilder sb = new StringBuilder((length * 10) + 10);
        if (str != null) {
            sb.append(str);
        }
        for (int i = 0; i < length; i++) {
            if (!(i == 0 || str2 == null)) {
                sb.append(str2);
            }
            if (z) {
                sb.append(((ToHuman) this.f11129b[i]).mo33264c());
            } else {
                sb.append(this.f11129b[i]);
            }
        }
        if (str3 != null) {
            sb.append(str3);
        }
        return sb.toString();
    }
}
