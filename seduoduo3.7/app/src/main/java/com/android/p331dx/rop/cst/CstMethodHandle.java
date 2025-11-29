package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;

/* renamed from: com.android.dx.rop.cst.CstMethodHandle */
/* loaded from: classes.dex */
public final class CstMethodHandle extends TypedConstant {

    /* renamed from: a */
    public static final String[] f10807a = {"static-put", "static-get", "instance-put", "instance-get", "invoke-static", "invoke-instance", "invoke-constructor", "invoke-direct", "invoke-interface"};

    /* renamed from: b */
    public final int f10808b;

    /* renamed from: c */
    public final Constant f10809c;

    public CstMethodHandle(int i, Constant constant) {
        this.f10808b = i;
        this.f10809c = constant;
    }

    /* renamed from: a */
    public static CstMethodHandle m33793a(int i, Constant constant) {
        if (m33792b(i)) {
            if (!(constant instanceof CstFieldRef)) {
                throw new IllegalArgumentException("ref has wrong type: " + constant.getClass());
            }
        } else if (!m33791c(i)) {
            throw new IllegalArgumentException("type is out of range: " + i);
        } else if (!(constant instanceof CstBaseMethodRef)) {
            throw new IllegalArgumentException("ref has wrong type: " + constant.getClass());
        }
        return new CstMethodHandle(i, constant);
    }

    /* renamed from: b */
    public static boolean m33792b(int i) {
        return i == 0 || i == 1 || i == 2 || i == 3;
    }

    /* renamed from: c */
    public static boolean m33791c(int i) {
        switch (i) {
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
                return true;
            default:
                return false;
        }
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        CstMethodHandle cstMethodHandle = (CstMethodHandle) constant;
        if (m33790i() == cstMethodHandle.m33790i()) {
            return m33789j().compareTo(cstMethodHandle.m33789j());
        }
        return Integer.compare(m33790i(), cstMethodHandle.m33790i());
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return m33794a(this.f10808b) + "," + this.f10809c.toString();
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10912p;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "method handle";
    }

    /* renamed from: i */
    public int m33790i() {
        return this.f10808b;
    }

    /* renamed from: j */
    public Constant m33789j() {
        return this.f10809c;
    }

    /* renamed from: k */
    public boolean m33788k() {
        return m33792b(this.f10808b);
    }

    /* renamed from: p */
    public boolean m33787p() {
        return m33791c(this.f10808b);
    }

    public String toString() {
        return "method-handle{" + mo33264c() + "}";
    }

    /* renamed from: a */
    public static String m33794a(int i) {
        return f10807a[i];
    }
}
