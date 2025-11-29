package com.android.p331dx.dex.code;

import com.android.p331dx.p334io.OpcodeInfo;
import com.android.p331dx.p334io.Opcodes;

/* renamed from: com.android.dx.dex.code.Dop */
/* loaded from: classes.dex */
public final class Dop {

    /* renamed from: a */
    public final int f9642a;

    /* renamed from: b */
    public final int f9643b;

    /* renamed from: c */
    public final int f9644c;

    /* renamed from: d */
    public final InsnFormat f9645d;

    /* renamed from: e */
    public final boolean f9646e;

    public Dop(int i, int i2, int i3, InsnFormat insnFormat, boolean z) {
        if (!Opcodes.m34081a(i)) {
            throw new IllegalArgumentException("bogus opcode");
        } else if (!Opcodes.m34081a(i2)) {
            throw new IllegalArgumentException("bogus family");
        } else if (!Opcodes.m34081a(i3)) {
            throw new IllegalArgumentException("bogus nextOpcode");
        } else if (insnFormat != null) {
            this.f9642a = i;
            this.f9643b = i2;
            this.f9644c = i3;
            this.f9645d = insnFormat;
            this.f9646e = z;
        } else {
            throw new NullPointerException("format == null");
        }
    }

    /* renamed from: a */
    public int m34516a() {
        return this.f9643b;
    }

    /* renamed from: b */
    public InsnFormat m34515b() {
        return this.f9645d;
    }

    /* renamed from: c */
    public String m34514c() {
        return OpcodeInfo.m34084b(this.f9642a);
    }

    /* renamed from: d */
    public int m34513d() {
        return this.f9644c;
    }

    /* renamed from: e */
    public int m34512e() {
        return this.f9642a;
    }

    /* renamed from: f */
    public Dop m34511f() {
        switch (this.f9642a) {
            case 50:
                return Dops.f9760ba;
            case 51:
                return Dops.f9755aa;
            case 52:
                return Dops.f9770da;
            case 53:
                return Dops.f9765ca;
            case 54:
                return Dops.f9780fa;
            case 55:
                return Dops.f9775ea;
            case 56:
                return Dops.f9790ha;
            case 57:
                return Dops.f9785ga;
            case 58:
                return Dops.f9800ja;
            case 59:
                return Dops.f9795ia;
            case 60:
                return Dops.f9810la;
            case 61:
                return Dops.f9805ka;
            default:
                throw new IllegalArgumentException("bogus opcode: " + this);
        }
    }

    /* renamed from: g */
    public boolean m34510g() {
        return this.f9646e;
    }

    public String toString() {
        return m34514c();
    }
}
