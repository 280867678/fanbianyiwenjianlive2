package com.android.p331dx.rop.type;

import com.android.p331dx.util.Hex;
import com.swift.sandhook.annotation.MethodReflectParams;
import de.robv.android.xposed.callbacks.XCallback;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* renamed from: com.android.dx.rop.type.Type */
/* loaded from: classes.dex */
public final class Type implements TypeBearer, Comparable<Type> {

    /* renamed from: O */
    public final String f10923O;

    /* renamed from: P */
    public final int f10924P;

    /* renamed from: Q */
    public final int f10925Q;

    /* renamed from: R */
    public String f10926R;

    /* renamed from: S */
    public Type f10927S;

    /* renamed from: T */
    public Type f10928T;

    /* renamed from: U */
    public Type f10929U;

    /* renamed from: a */
    public static final ConcurrentMap<String, Type> f10897a = new ConcurrentHashMap(XCallback.PRIORITY_HIGHEST, 0.75f);

    /* renamed from: b */
    public static final Type f10898b = new Type("Z", 1);

    /* renamed from: c */
    public static final Type f10899c = new Type("B", 2);

    /* renamed from: d */
    public static final Type f10900d = new Type("C", 3);

    /* renamed from: e */
    public static final Type f10901e = new Type("D", 4);

    /* renamed from: f */
    public static final Type f10902f = new Type("F", 5);

    /* renamed from: g */
    public static final Type f10903g = new Type("I", 6);

    /* renamed from: h */
    public static final Type f10904h = new Type("J", 7);

    /* renamed from: i */
    public static final Type f10905i = new Type("S", 8);

    /* renamed from: j */
    public static final Type f10906j = new Type("V", 0);

    /* renamed from: k */
    public static final Type f10907k = new Type("<null>", 9);

    /* renamed from: l */
    public static final Type f10908l = new Type("<addr>", 10);

    /* renamed from: m */
    public static final Type f10909m = new Type("Ljava/lang/annotation/Annotation;", 9);

    /* renamed from: n */
    public static final Type f10910n = new Type("Ljava/lang/Class;", 9);

    /* renamed from: o */
    public static final Type f10911o = new Type("Ljava/lang/Cloneable;", 9);

    /* renamed from: p */
    public static final Type f10912p = new Type("Ljava/lang/invoke/MethodHandle;", 9);

    /* renamed from: q */
    public static final Type f10913q = new Type("Ljava/lang/invoke/MethodType;", 9);

    /* renamed from: r */
    public static final Type f10914r = new Type("Ljava/lang/invoke/VarHandle;", 9);

    /* renamed from: s */
    public static final Type f10915s = new Type("Ljava/lang/Object;", 9);

    /* renamed from: t */
    public static final Type f10916t = new Type("Ljava/io/Serializable;", 9);

    /* renamed from: u */
    public static final Type f10917u = new Type("Ljava/lang/String;", 9);

    /* renamed from: v */
    public static final Type f10918v = new Type("Ljava/lang/Throwable;", 9);

    /* renamed from: w */
    public static final Type f10919w = new Type("Ljava/lang/Boolean;", 9);

    /* renamed from: x */
    public static final Type f10920x = new Type("Ljava/lang/Byte;", 9);

    /* renamed from: y */
    public static final Type f10921y = new Type("Ljava/lang/Character;", 9);

    /* renamed from: z */
    public static final Type f10922z = new Type("Ljava/lang/Double;", 9);

    /* renamed from: A */
    public static final Type f10883A = new Type("Ljava/lang/Float;", 9);

    /* renamed from: B */
    public static final Type f10884B = new Type("Ljava/lang/Integer;", 9);

    /* renamed from: C */
    public static final Type f10885C = new Type("Ljava/lang/Long;", 9);

    /* renamed from: D */
    public static final Type f10886D = new Type("Ljava/lang/Short;", 9);

    /* renamed from: E */
    public static final Type f10887E = new Type("Ljava/lang/Void;", 9);

    /* renamed from: F */
    public static final Type f10888F = new Type("[" + f10898b.f10923O, 9);

    /* renamed from: G */
    public static final Type f10889G = new Type("[" + f10899c.f10923O, 9);

    /* renamed from: H */
    public static final Type f10890H = new Type("[" + f10900d.f10923O, 9);

    /* renamed from: I */
    public static final Type f10891I = new Type("[" + f10901e.f10923O, 9);

    /* renamed from: J */
    public static final Type f10892J = new Type("[" + f10902f.f10923O, 9);

    /* renamed from: K */
    public static final Type f10893K = new Type("[" + f10903g.f10923O, 9);

    /* renamed from: L */
    public static final Type f10894L = new Type("[" + f10904h.f10923O, 9);

    /* renamed from: M */
    public static final Type f10895M = new Type("[" + f10915s.f10923O, 9);

    /* renamed from: N */
    public static final Type f10896N = new Type("[" + f10905i.f10923O, 9);

    static {
        m33718q();
    }

    public Type(String str, int i, int i2) {
        if (str == null) {
            throw new NullPointerException("descriptor == null");
        } else if (i < 0 || i >= 11) {
            throw new IllegalArgumentException("bad basicType");
        } else if (i2 >= -1) {
            this.f10923O = str;
            this.f10924P = i;
            this.f10925Q = i2;
            this.f10927S = null;
            this.f10928T = null;
            this.f10929U = null;
        } else {
            throw new IllegalArgumentException("newAt < -1");
        }
    }

    /* renamed from: a */
    public static Type m33727a(String str) {
        Type type = f10897a.get(str);
        if (type != null) {
            return type;
        }
        try {
            char charAt = str.charAt(0);
            if (charAt == '[') {
                return m33727a(str.substring(1)).m33730a();
            }
            int length = str.length();
            if (charAt == 'L') {
                int i = length - 1;
                if (str.charAt(i) == ';') {
                    for (int i2 = 1; i2 < i; i2++) {
                        char charAt2 = str.charAt(i2);
                        if (!(charAt2 == '(' || charAt2 == ')' || charAt2 == '.')) {
                            if (charAt2 != '/') {
                                if (!(charAt2 == ';' || charAt2 == '[')) {
                                }
                            } else if (i2 == 1 || i2 == i || str.charAt(i2 - 1) == '/') {
                                throw new IllegalArgumentException("bad descriptor: " + str);
                            }
                        }
                        throw new IllegalArgumentException("bad descriptor: " + str);
                    }
                    return m33726b(new Type(str, 9));
                }
            }
            throw new IllegalArgumentException("bad descriptor: " + str);
        } catch (IndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("descriptor is empty");
        } catch (NullPointerException unused2) {
            throw new NullPointerException("descriptor == null");
        }
    }

    /* renamed from: b */
    public static Type m33725b(String str) {
        if (str == null) {
            throw new NullPointerException("name == null");
        } else if (str.startsWith("[")) {
            return m33727a(str);
        } else {
            return m33727a('L' + str + ';');
        }
    }

    /* renamed from: c */
    public static Type m33724c(String str) {
        try {
            if (str.equals("V")) {
                return f10906j;
            }
            return m33727a(str);
        } catch (NullPointerException unused) {
            throw new NullPointerException("descriptor == null");
        }
    }

    /* renamed from: q */
    public static void m33718q() {
        m33726b(f10898b);
        m33726b(f10899c);
        m33726b(f10900d);
        m33726b(f10901e);
        m33726b(f10902f);
        m33726b(f10903g);
        m33726b(f10904h);
        m33726b(f10905i);
        m33726b(f10909m);
        m33726b(f10910n);
        m33726b(f10911o);
        m33726b(f10912p);
        m33726b(f10914r);
        m33726b(f10915s);
        m33726b(f10916t);
        m33726b(f10917u);
        m33726b(f10918v);
        m33726b(f10919w);
        m33726b(f10920x);
        m33726b(f10921y);
        m33726b(f10922z);
        m33726b(f10883A);
        m33726b(f10884B);
        m33726b(f10885C);
        m33726b(f10886D);
        m33726b(f10887E);
        m33726b(f10888F);
        m33726b(f10889G);
        m33726b(f10890H);
        m33726b(f10891I);
        m33726b(f10892J);
        m33726b(f10893K);
        m33726b(f10894L);
        m33726b(f10895M);
        m33726b(f10896N);
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: d */
    public int mo33709d() {
        return this.f10924P;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: e */
    public int mo33708e() {
        int i = this.f10924P;
        if (i == 1 || i == 2 || i == 3 || i == 6 || i == 8) {
            return 6;
        }
        return i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Type)) {
            return false;
        }
        return this.f10923O.equals(((Type) obj).f10923O);
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: g */
    public boolean mo33706g() {
        return false;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    public Type getType() {
        return this;
    }

    /* renamed from: h */
    public int m33723h() {
        int i = this.f10924P;
        return (i == 4 || i == 7) ? 2 : 1;
    }

    public int hashCode() {
        return this.f10923O.hashCode();
    }

    /* renamed from: i */
    public String m33722i() {
        if (this.f10926R == null) {
            if (!m33711x()) {
                throw new IllegalArgumentException("not an object type: " + this.f10923O);
            } else if (this.f10923O.charAt(0) == '[') {
                this.f10926R = this.f10923O;
            } else {
                String str = this.f10923O;
                this.f10926R = str.substring(1, str.length() - 1);
            }
        }
        return this.f10926R;
    }

    /* renamed from: j */
    public Type m33721j() {
        if (this.f10928T == null) {
            if (this.f10923O.charAt(0) == '[') {
                this.f10928T = m33727a(this.f10923O.substring(1));
            } else {
                throw new IllegalArgumentException("not an array type: " + this.f10923O);
            }
        }
        return this.f10928T;
    }

    /* renamed from: k */
    public String m33720k() {
        return this.f10923O;
    }

    /* renamed from: p */
    public Type m33719p() {
        Type type = this.f10929U;
        if (type != null) {
            return type;
        }
        throw new IllegalArgumentException("initialized type: " + this.f10923O);
    }

    /* renamed from: r */
    public boolean m33717r() {
        return this.f10923O.charAt(0) == '[';
    }

    /* renamed from: s */
    public boolean m33716s() {
        return m33717r() || equals(f10907k);
    }

    /* renamed from: t */
    public boolean m33715t() {
        int i = this.f10924P;
        return (i == 4 || i == 7) ? false : true;
    }

    public String toString() {
        return this.f10923O;
    }

    /* renamed from: u */
    public boolean m33714u() {
        int i = this.f10924P;
        return i == 4 || i == 7;
    }

    /* renamed from: v */
    public boolean m33713v() {
        int i = this.f10924P;
        return i == 1 || i == 2 || i == 3 || i == 6 || i == 8;
    }

    /* renamed from: w */
    public boolean m33712w() {
        switch (this.f10924P) {
            case 0:
            case 1:
            case 2:
            case 3:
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

    /* renamed from: x */
    public boolean m33711x() {
        return this.f10924P == 9;
    }

    /* renamed from: y */
    public boolean m33710y() {
        return this.f10925Q >= 0;
    }

    @Override // com.android.p331dx.rop.type.TypeBearer
    /* renamed from: f */
    public Type mo33707f() {
        int i = this.f10924P;
        return (i == 1 || i == 2 || i == 3 || i == 6 || i == 8) ? f10903g : this;
    }

    /* renamed from: b */
    public static Type m33726b(Type type) {
        Type putIfAbsent = f10897a.putIfAbsent(type.m33720k(), type);
        return putIfAbsent != null ? putIfAbsent : type;
    }

    @Override // com.android.p331dx.util.ToHuman
    /* renamed from: c */
    public String mo33264c() {
        switch (this.f10924P) {
            case 0:
                return "void";
            case 1:
                return MethodReflectParams.BOOLEAN;
            case 2:
                return MethodReflectParams.BYTE;
            case 3:
                return MethodReflectParams.CHAR;
            case 4:
                return MethodReflectParams.DOUBLE;
            case 5:
                return MethodReflectParams.FLOAT;
            case 6:
                return MethodReflectParams.INT;
            case 7:
                return MethodReflectParams.LONG;
            case 8:
                return MethodReflectParams.SHORT;
            case 9:
                if (!m33717r()) {
                    return m33722i().replace("/", ".");
                }
                return m33721j().mo33264c() + "[]";
            default:
                return this.f10923O;
        }
    }

    public Type(String str, int i) {
        this(str, i, -1);
    }

    /* renamed from: a */
    public int compareTo(Type type) {
        return this.f10923O.compareTo(type.f10923O);
    }

    /* renamed from: a */
    public Type m33730a() {
        if (this.f10927S == null) {
            this.f10927S = m33726b(new Type('[' + this.f10923O, 9));
        }
        return this.f10927S;
    }

    /* renamed from: a */
    public Type m33729a(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("newAt < 0");
        } else if (!m33711x()) {
            throw new IllegalArgumentException("not a reference type: " + this.f10923O);
        } else if (!m33710y()) {
            Type type = new Type('N' + Hex.m33308e(i) + this.f10923O, 9, i);
            type.f10929U = this;
            return m33726b(type);
        } else {
            throw new IllegalArgumentException("already uninitialized: " + this.f10923O);
        }
    }
}
