package com.android.p331dx.rop.cst;

import com.android.p331dx.rop.type.Type;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.android.dx.rop.cst.CstType */
/* loaded from: classes.dex */
public final class CstType extends TypedConstant {

    /* renamed from: a */
    public static final ConcurrentMap<Type, CstType> f10818a = new ConcurrentHashMap(1000, 0.75f);

    /* renamed from: b */
    public static final CstType f10819b = new CstType(Type.f10915s);

    /* renamed from: c */
    public static final CstType f10820c = new CstType(Type.f10919w);

    /* renamed from: d */
    public static final CstType f10821d = new CstType(Type.f10920x);

    /* renamed from: e */
    public static final CstType f10822e = new CstType(Type.f10921y);

    /* renamed from: f */
    public static final CstType f10823f = new CstType(Type.f10922z);

    /* renamed from: g */
    public static final CstType f10824g = new CstType(Type.f10883A);

    /* renamed from: h */
    public static final CstType f10825h = new CstType(Type.f10885C);

    /* renamed from: i */
    public static final CstType f10826i = new CstType(Type.f10884B);

    /* renamed from: j */
    public static final CstType f10827j = new CstType(Type.f10886D);

    /* renamed from: k */
    public static final CstType f10828k = new CstType(Type.f10887E);

    /* renamed from: l */
    public static final CstType f10829l = new CstType(Type.f10888F);

    /* renamed from: m */
    public static final CstType f10830m = new CstType(Type.f10889G);

    /* renamed from: n */
    public static final CstType f10831n = new CstType(Type.f10890H);

    /* renamed from: o */
    public static final CstType f10832o = new CstType(Type.f10891I);

    /* renamed from: p */
    public static final CstType f10833p = new CstType(Type.f10892J);

    /* renamed from: q */
    public static final CstType f10834q = new CstType(Type.f10894L);

    /* renamed from: r */
    public static final CstType f10835r = new CstType(Type.f10893K);

    /* renamed from: s */
    public static final CstType f10836s = new CstType(Type.f10896N);

    /* renamed from: t */
    public static final CstType f10837t = new CstType(Type.f10912p);

    /* renamed from: u */
    public static final CstType f10838u = new CstType(Type.f10914r);

    /* renamed from: v */
    public final Type f10839v;

    /* renamed from: w */
    public CstString f10840w;

    static {
        m33759p();
    }

    public CstType(Type type) {
        if (type == null) {
            throw new NullPointerException("type == null");
        } else if (type != Type.f10907k) {
            this.f10839v = type;
            this.f10840w = null;
        } else {
            throw new UnsupportedOperationException("KNOWN_NULL is not representable");
        }
    }

    /* renamed from: a */
    public static void m33767a(CstType cstType) {
        if (f10818a.putIfAbsent(cstType.m33762i(), cstType) != null) {
            throw new IllegalStateException("Attempted re-init of " + cstType);
        }
    }

    /* renamed from: b */
    public static CstType m33764b(Type type) {
        CstType cstType = new CstType(type);
        CstType putIfAbsent = f10818a.putIfAbsent(type, cstType);
        return putIfAbsent != null ? putIfAbsent : cstType;
    }

    /* renamed from: p */
    public static void m33759p() {
        m33767a(f10819b);
        m33767a(f10820c);
        m33767a(f10821d);
        m33767a(f10822e);
        m33767a(f10823f);
        m33767a(f10824g);
        m33767a(f10825h);
        m33767a(f10826i);
        m33767a(f10827j);
        m33767a(f10828k);
        m33767a(f10829l);
        m33767a(f10830m);
        m33767a(f10831n);
        m33767a(f10832o);
        m33767a(f10833p);
        m33767a(f10834q);
        m33767a(f10835r);
        m33767a(f10836s);
        m33767a(f10837t);
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: a */
    public boolean mo33768a() {
        return false;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        return this.f10839v.mo33264c();
    }

    public boolean equals(Object obj) {
        return (obj instanceof CstType) && this.f10839v == ((CstType) obj).f10839v;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return Type.f10910n;
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: h */
    public String mo33763h() {
        return "type";
    }

    public int hashCode() {
        return this.f10839v.hashCode();
    }

    /* renamed from: i */
    public Type m33762i() {
        return this.f10839v;
    }

    /* renamed from: j */
    public CstString m33761j() {
        if (this.f10840w == null) {
            this.f10840w = new CstString(this.f10839v.m33720k());
        }
        return this.f10840w;
    }

    /* renamed from: k */
    public String m33760k() {
        String j = m33761j().m33772j();
        int lastIndexOf = j.lastIndexOf(47);
        return lastIndexOf == -1 ? "default" : j.substring(j.lastIndexOf(91) + 2, lastIndexOf).replace('/', '.');
    }

    public String toString() {
        return "type{" + mo33264c() + '}';
    }

    /* renamed from: a */
    public static CstType m33766a(Type type) {
        switch (type.mo33709d()) {
            case 0:
                return f10828k;
            case 1:
                return f10820c;
            case 2:
                return f10821d;
            case 3:
                return f10822e;
            case 4:
                return f10823f;
            case 5:
                return f10824g;
            case 6:
                return f10826i;
            case 7:
                return f10825h;
            case 8:
                return f10827j;
            default:
                throw new IllegalArgumentException("not primitive: " + type);
        }
    }

    @Override // com.android.p331dx.rop.cst.Constant
    /* renamed from: b */
    public int mo33765b(Constant constant) {
        return this.f10839v.m33720k().compareTo(((CstType) constant).f10839v.m33720k());
    }
}
