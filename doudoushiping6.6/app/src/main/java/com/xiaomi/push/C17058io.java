package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;

/* renamed from: com.xiaomi.push.io */
/* loaded from: classes3.dex */
public class C17058io implements AbstractC17060iq<C17058io, Object>, Serializable, Cloneable {

    /* renamed from: h */
    private static final C17019hc f54359h = new C17019hc("XmPushActionUnSubscriptionResult");

    /* renamed from: i */
    private static final C17008gv f54360i = new C17008gv("", (byte) 11, 1);

    /* renamed from: j */
    private static final C17008gv f54361j = new C17008gv("", (byte) 12, 2);

    /* renamed from: k */
    private static final C17008gv f54362k = new C17008gv("", (byte) 11, 3);

    /* renamed from: l */
    private static final C17008gv f54363l = new C17008gv("", (byte) 11, 4);

    /* renamed from: m */
    private static final C17008gv f54364m = new C17008gv("", (byte) 10, 6);

    /* renamed from: n */
    private static final C17008gv f54365n = new C17008gv("", (byte) 11, 7);

    /* renamed from: o */
    private static final C17008gv f54366o = new C17008gv("", (byte) 11, 8);

    /* renamed from: p */
    private static final C17008gv f54367p = new C17008gv("", (byte) 11, 9);

    /* renamed from: q */
    private static final C17008gv f54368q = new C17008gv("", (byte) 11, 10);

    /* renamed from: a */
    public long f54369a;

    /* renamed from: a */
    public C17037hu f54370a;

    /* renamed from: a */
    public String f54371a;

    /* renamed from: a */
    private BitSet f54372a = new BitSet(1);

    /* renamed from: b */
    public String f54373b;

    /* renamed from: c */
    public String f54374c;

    /* renamed from: d */
    public String f54375d;

    /* renamed from: e */
    public String f54376e;

    /* renamed from: f */
    public String f54377f;

    /* renamed from: g */
    public String f54378g;

    /* renamed from: a */
    public int compareTo(C17058io ioVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        if (!getClass().equals(ioVar.getClass())) {
            return getClass().getName().compareTo(ioVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m19736a()).compareTo(Boolean.valueOf(ioVar.m19736a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m19736a() && (a9 = C17002gq.m20334a(this.f54371a, ioVar.f54371a)) != 0) {
            return a9;
        }
        int compareTo2 = Boolean.valueOf(m19731b()).compareTo(Boolean.valueOf(ioVar.m19731b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m19731b() && (a8 = C17002gq.m20335a(this.f54370a, ioVar.f54370a)) != 0) {
            return a8;
        }
        int compareTo3 = Boolean.valueOf(m19729c()).compareTo(Boolean.valueOf(ioVar.m19729c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m19729c() && (a7 = C17002gq.m20334a(this.f54373b, ioVar.f54373b)) != 0) {
            return a7;
        }
        int compareTo4 = Boolean.valueOf(m19728d()).compareTo(Boolean.valueOf(ioVar.m19728d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m19728d() && (a6 = C17002gq.m20334a(this.f54374c, ioVar.f54374c)) != 0) {
            return a6;
        }
        int compareTo5 = Boolean.valueOf(m19727e()).compareTo(Boolean.valueOf(ioVar.m19727e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m19727e() && (a5 = C17002gq.m20336a(this.f54369a, ioVar.f54369a)) != 0) {
            return a5;
        }
        int compareTo6 = Boolean.valueOf(m19726f()).compareTo(Boolean.valueOf(ioVar.m19726f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m19726f() && (a4 = C17002gq.m20334a(this.f54375d, ioVar.f54375d)) != 0) {
            return a4;
        }
        int compareTo7 = Boolean.valueOf(m19725g()).compareTo(Boolean.valueOf(ioVar.m19725g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m19725g() && (a3 = C17002gq.m20334a(this.f54376e, ioVar.f54376e)) != 0) {
            return a3;
        }
        int compareTo8 = Boolean.valueOf(m19724h()).compareTo(Boolean.valueOf(ioVar.m19724h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m19724h() && (a2 = C17002gq.m20334a(this.f54377f, ioVar.f54377f)) != 0) {
            return a2;
        }
        int compareTo9 = Boolean.valueOf(m19723i()).compareTo(Boolean.valueOf(ioVar.m19723i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (!m19723i() || (a = C17002gq.m20334a(this.f54378g, ioVar.f54378g)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public String m19738a() {
        return this.f54373b;
    }

    /* renamed from: a */
    public void m19737a() {
        if (this.f54373b == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        }
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                m19737a();
                return;
            }
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f54371a = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 2:
                    if (h.f53527b == 12) {
                        this.f54370a = new C17037hu();
                        this.f54370a.mo19720a(gzVar);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f54373b = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f54374c = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 6:
                    if (h.f53527b == 10) {
                        this.f54369a = gzVar.mo19661t();
                        m19733a(true);
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f54375d = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 8:
                    if (h.f53527b == 11) {
                        this.f54376e = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 9:
                    if (h.f53527b == 11) {
                        this.f54377f = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
                case 10:
                    if (h.f53527b == 11) {
                        this.f54378g = gzVar.mo19631v();
                        continue;
                        gzVar.mo19669i();
                    }
                    break;
            }
            C17017ha.m20312a(gzVar, h.f53527b);
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public void m19733a(boolean z) {
        this.f54372a.set(0, z);
    }

    /* renamed from: a */
    public boolean m19736a() {
        return this.f54371a != null;
    }

    /* renamed from: a */
    public boolean m19734a(C17058io ioVar) {
        if (ioVar == null) {
            return false;
        }
        boolean a = m19736a();
        boolean a2 = ioVar.m19736a();
        if ((a || a2) && (!a || !a2 || !this.f54371a.equals(ioVar.f54371a))) {
            return false;
        }
        boolean b = m19731b();
        boolean b2 = ioVar.m19731b();
        if ((b || b2) && (!b || !b2 || !this.f54370a.m20139a(ioVar.f54370a))) {
            return false;
        }
        boolean c = m19729c();
        boolean c2 = ioVar.m19729c();
        if ((c || c2) && (!c || !c2 || !this.f54373b.equals(ioVar.f54373b))) {
            return false;
        }
        boolean d = m19728d();
        boolean d2 = ioVar.m19728d();
        if ((d || d2) && (!d || !d2 || !this.f54374c.equals(ioVar.f54374c))) {
            return false;
        }
        boolean e = m19727e();
        boolean e2 = ioVar.m19727e();
        if ((e || e2) && (!e || !e2 || this.f54369a != ioVar.f54369a)) {
            return false;
        }
        boolean f = m19726f();
        boolean f2 = ioVar.m19726f();
        if ((f || f2) && (!f || !f2 || !this.f54375d.equals(ioVar.f54375d))) {
            return false;
        }
        boolean g = m19725g();
        boolean g2 = ioVar.m19725g();
        if ((g || g2) && (!g || !g2 || !this.f54376e.equals(ioVar.f54376e))) {
            return false;
        }
        boolean h = m19724h();
        boolean h2 = ioVar.m19724h();
        if ((h || h2) && (!h || !h2 || !this.f54377f.equals(ioVar.f54377f))) {
            return false;
        }
        boolean i = m19723i();
        boolean i2 = ioVar.m19723i();
        if (i || i2) {
            return i && i2 && this.f54378g.equals(ioVar.f54378g);
        }
        return true;
    }

    /* renamed from: b */
    public String m19732b() {
        return this.f54376e;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m19737a();
        gzVar.mo19685a(f54359h);
        if (this.f54371a != null && m19736a()) {
            gzVar.mo19688a(f54360i);
            gzVar.mo19684a(this.f54371a);
            gzVar.mo19679b();
        }
        if (this.f54370a != null && m19731b()) {
            gzVar.mo19688a(f54361j);
            this.f54370a.mo19719b(gzVar);
            gzVar.mo19679b();
        }
        if (this.f54373b != null) {
            gzVar.mo19688a(f54362k);
            gzVar.mo19684a(this.f54373b);
            gzVar.mo19679b();
        }
        if (this.f54374c != null && m19728d()) {
            gzVar.mo19688a(f54363l);
            gzVar.mo19684a(this.f54374c);
            gzVar.mo19679b();
        }
        if (m19727e()) {
            gzVar.mo19688a(f54364m);
            gzVar.mo19689a(this.f54369a);
            gzVar.mo19679b();
        }
        if (this.f54375d != null && m19726f()) {
            gzVar.mo19688a(f54365n);
            gzVar.mo19684a(this.f54375d);
            gzVar.mo19679b();
        }
        if (this.f54376e != null && m19725g()) {
            gzVar.mo19688a(f54366o);
            gzVar.mo19684a(this.f54376e);
            gzVar.mo19679b();
        }
        if (this.f54377f != null && m19724h()) {
            gzVar.mo19688a(f54367p);
            gzVar.mo19684a(this.f54377f);
            gzVar.mo19679b();
        }
        if (this.f54378g != null && m19723i()) {
            gzVar.mo19688a(f54368q);
            gzVar.mo19684a(this.f54378g);
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public boolean m19731b() {
        return this.f54370a != null;
    }

    /* renamed from: c */
    public String m19730c() {
        return this.f54378g;
    }

    /* renamed from: c */
    public boolean m19729c() {
        return this.f54373b != null;
    }

    /* renamed from: d */
    public boolean m19728d() {
        return this.f54374c != null;
    }

    /* renamed from: e */
    public boolean m19727e() {
        return this.f54372a.get(0);
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17058io)) {
            return m19734a((C17058io) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m19726f() {
        return this.f54375d != null;
    }

    /* renamed from: g */
    public boolean m19725g() {
        return this.f54376e != null;
    }

    /* renamed from: h */
    public boolean m19724h() {
        return this.f54377f != null;
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m19723i() {
        return this.f54378g != null;
    }

    public String toString() {
        boolean z;
        StringBuilder sb = new StringBuilder("XmPushActionUnSubscriptionResult(");
        if (m19736a()) {
            sb.append("debug:");
            String str = this.f54371a;
            if (str == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str);
            }
            z = false;
        } else {
            z = true;
        }
        if (m19731b()) {
            if (!z) {
                sb.append(", ");
            }
            sb.append("target:");
            C17037hu huVar = this.f54370a;
            if (huVar == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(huVar);
            }
            z = false;
        }
        if (!z) {
            sb.append(", ");
        }
        sb.append("id:");
        String str2 = this.f54373b;
        if (str2 == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str2);
        }
        if (m19728d()) {
            sb.append(", ");
            sb.append("appId:");
            String str3 = this.f54374c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m19727e()) {
            sb.append(", ");
            sb.append("errorCode:");
            sb.append(this.f54369a);
        }
        if (m19726f()) {
            sb.append(", ");
            sb.append("reason:");
            String str4 = this.f54375d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m19725g()) {
            sb.append(", ");
            sb.append("topic:");
            String str5 = this.f54376e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m19724h()) {
            sb.append(", ");
            sb.append("packageName:");
            String str6 = this.f54377f;
            if (str6 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str6);
            }
        }
        if (m19723i()) {
            sb.append(", ");
            sb.append("category:");
            String str7 = this.f54378g;
            if (str7 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str7);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
