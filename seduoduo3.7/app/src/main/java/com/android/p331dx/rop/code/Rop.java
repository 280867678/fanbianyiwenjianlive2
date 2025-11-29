package com.android.p331dx.rop.code;

import com.android.p331dx.rop.type.StdTypeList;
import com.android.p331dx.rop.type.Type;
import com.android.p331dx.rop.type.TypeList;
import com.android.p331dx.util.Hex;

/* renamed from: com.android.dx.rop.code.Rop */
/* loaded from: classes.dex */
public final class Rop {

    /* renamed from: a */
    public final int f10544a;

    /* renamed from: b */
    public final Type f10545b;

    /* renamed from: c */
    public final TypeList f10546c;

    /* renamed from: d */
    public final TypeList f10547d;

    /* renamed from: e */
    public final int f10548e;

    /* renamed from: f */
    public final boolean f10549f;

    /* renamed from: g */
    public final String f10550g;

    public Rop(int i, Type type, TypeList typeList, TypeList typeList2, int i2, boolean z, String str) {
        if (type == null) {
            throw new NullPointerException("result == null");
        } else if (typeList == null) {
            throw new NullPointerException("sources == null");
        } else if (typeList2 == null) {
            throw new NullPointerException("exceptions == null");
        } else if (i2 < 1 || i2 > 6) {
            throw new IllegalArgumentException("invalid branchingness: " + i2);
        } else if (typeList2.size() == 0 || i2 == 6) {
            this.f10544a = i;
            this.f10545b = type;
            this.f10546c = typeList;
            this.f10547d = typeList2;
            this.f10548e = i2;
            this.f10549f = z;
            this.f10550g = str;
        } else {
            throw new IllegalArgumentException("exceptions / branchingness mismatch");
        }
    }

    /* renamed from: a */
    public final boolean m33919a() {
        return this.f10547d.size() != 0;
    }

    /* renamed from: b */
    public int m33918b() {
        return this.f10548e;
    }

    /* renamed from: c */
    public String m33917c() {
        String str = this.f10550g;
        return str != null ? str : toString();
    }

    /* renamed from: d */
    public int m33916d() {
        return this.f10544a;
    }

    /* renamed from: e */
    public Type m33915e() {
        return this.f10545b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rop)) {
            return false;
        }
        Rop rop = (Rop) obj;
        return this.f10544a == rop.f10544a && this.f10548e == rop.f10548e && this.f10545b == rop.f10545b && this.f10546c.equals(rop.f10546c) && this.f10547d.equals(rop.f10547d);
    }

    /* renamed from: f */
    public TypeList m33914f() {
        return this.f10546c;
    }

    /* renamed from: g */
    public boolean m33913g() {
        return this.f10549f;
    }

    /* renamed from: h */
    public boolean m33912h() {
        int i = this.f10544a;
        if (i == 14 || i == 16) {
            return true;
        }
        switch (i) {
            case 20:
            case 21:
            case 22:
                return true;
            default:
                return false;
        }
    }

    public int hashCode() {
        return (((((((this.f10544a * 31) + this.f10548e) * 31) + this.f10545b.hashCode()) * 31) + this.f10546c.hashCode()) * 31) + this.f10547d.hashCode();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(40);
        sb.append("Rop{");
        sb.append(RegOps.m33981b(this.f10544a));
        if (this.f10545b != Type.f10906j) {
            sb.append(" ");
            sb.append(this.f10545b);
        } else {
            sb.append(" .");
        }
        sb.append(" <-");
        int size = this.f10546c.size();
        if (size == 0) {
            sb.append(" .");
        } else {
            for (int i = 0; i < size; i++) {
                sb.append(' ');
                sb.append(this.f10546c.getType(i));
            }
        }
        if (this.f10549f) {
            sb.append(" call");
        }
        int size2 = this.f10547d.size();
        if (size2 != 0) {
            sb.append(" throws");
            for (int i2 = 0; i2 < size2; i2++) {
                sb.append(' ');
                if (this.f10547d.getType(i2) == Type.f10918v) {
                    sb.append("<any>");
                } else {
                    sb.append(this.f10547d.getType(i2));
                }
            }
        } else {
            int i3 = this.f10548e;
            if (i3 == 1) {
                sb.append(" flows");
            } else if (i3 == 2) {
                sb.append(" returns");
            } else if (i3 == 3) {
                sb.append(" gotos");
            } else if (i3 == 4) {
                sb.append(" ifs");
            } else if (i3 != 5) {
                sb.append(" " + Hex.m33309d(this.f10548e));
            } else {
                sb.append(" switches");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Rop(int i, Type type, TypeList typeList, int i2, String str) {
        this(i, type, typeList, StdTypeList.f10859c, i2, false, str);
    }

    public Rop(int i, Type type, TypeList typeList, String str) {
        this(i, type, typeList, StdTypeList.f10859c, 1, false, str);
    }

    public Rop(int i, Type type, TypeList typeList, TypeList typeList2, String str) {
        this(i, type, typeList, typeList2, 6, false, str);
    }

    public Rop(int i, TypeList typeList, TypeList typeList2) {
        this(i, Type.f10906j, typeList, typeList2, 6, true, null);
    }
}
