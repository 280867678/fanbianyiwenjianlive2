package com.xiaomi.push;

import com.amazonaws.services.p092s3.internal.Constants;
import java.io.Serializable;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.xiaomi.push.hs */
/* loaded from: classes3.dex */
public class C17035hs implements AbstractC17060iq<C17035hs, Object>, Serializable, Cloneable {

    /* renamed from: f */
    private static final C17019hc f53897f = new C17019hc("PushMetaInfo");

    /* renamed from: g */
    private static final C17008gv f53898g = new C17008gv("", (byte) 11, 1);

    /* renamed from: h */
    private static final C17008gv f53899h = new C17008gv("", (byte) 10, 2);

    /* renamed from: i */
    private static final C17008gv f53900i = new C17008gv("", (byte) 11, 3);

    /* renamed from: j */
    private static final C17008gv f53901j = new C17008gv("", (byte) 11, 4);

    /* renamed from: k */
    private static final C17008gv f53902k = new C17008gv("", (byte) 11, 5);

    /* renamed from: l */
    private static final C17008gv f53903l = new C17008gv("", (byte) 8, 6);

    /* renamed from: m */
    private static final C17008gv f53904m = new C17008gv("", (byte) 11, 7);

    /* renamed from: n */
    private static final C17008gv f53905n = new C17008gv("", (byte) 8, 8);

    /* renamed from: o */
    private static final C17008gv f53906o = new C17008gv("", (byte) 8, 9);

    /* renamed from: p */
    private static final C17008gv f53907p = new C17008gv("", (byte) 13, 10);

    /* renamed from: q */
    private static final C17008gv f53908q = new C17008gv("", (byte) 13, 11);

    /* renamed from: r */
    private static final C17008gv f53909r = new C17008gv("", (byte) 2, 12);

    /* renamed from: s */
    private static final C17008gv f53910s = new C17008gv("", (byte) 13, 13);

    /* renamed from: a */
    public int f53911a;

    /* renamed from: a */
    public long f53912a;

    /* renamed from: a */
    public String f53913a;

    /* renamed from: a */
    private BitSet f53914a;

    /* renamed from: a */
    public Map<String, String> f53915a;

    /* renamed from: a */
    public boolean f53916a;

    /* renamed from: b */
    public int f53917b;

    /* renamed from: b */
    public String f53918b;

    /* renamed from: b */
    public Map<String, String> f53919b;

    /* renamed from: c */
    public int f53920c;

    /* renamed from: c */
    public String f53921c;

    /* renamed from: c */
    public Map<String, String> f53922c;

    /* renamed from: d */
    public String f53923d;

    /* renamed from: e */
    public String f53924e;

    public C17035hs() {
        this.f53914a = new BitSet(5);
        this.f53916a = false;
    }

    public C17035hs(C17035hs hsVar) {
        this.f53914a = new BitSet(5);
        this.f53914a.clear();
        this.f53914a.or(hsVar.f53914a);
        if (hsVar.m20181a()) {
            this.f53913a = hsVar.f53913a;
        }
        this.f53912a = hsVar.f53912a;
        if (hsVar.m20163c()) {
            this.f53918b = hsVar.f53918b;
        }
        if (hsVar.m20158d()) {
            this.f53921c = hsVar.f53921c;
        }
        if (hsVar.m20155e()) {
            this.f53923d = hsVar.f53923d;
        }
        this.f53911a = hsVar.f53911a;
        if (hsVar.m20152g()) {
            this.f53924e = hsVar.f53924e;
        }
        this.f53917b = hsVar.f53917b;
        this.f53920c = hsVar.f53920c;
        if (hsVar.m20149j()) {
            HashMap hashMap = new HashMap();
            for (Map.Entry<String, String> entry : hsVar.f53915a.entrySet()) {
                hashMap.put(entry.getKey(), entry.getValue());
            }
            this.f53915a = hashMap;
        }
        if (hsVar.m20148k()) {
            HashMap hashMap2 = new HashMap();
            for (Map.Entry<String, String> entry2 : hsVar.f53919b.entrySet()) {
                hashMap2.put(entry2.getKey(), entry2.getValue());
            }
            this.f53919b = hashMap2;
        }
        this.f53916a = hsVar.f53916a;
        if (hsVar.m20145n()) {
            HashMap hashMap3 = new HashMap();
            for (Map.Entry<String, String> entry3 : hsVar.f53922c.entrySet()) {
                hashMap3.put(entry3.getKey(), entry3.getValue());
            }
            this.f53922c = hashMap3;
        }
    }

    /* renamed from: a */
    public int m20187a() {
        return this.f53911a;
    }

    /* renamed from: a */
    public int compareTo(C17035hs hsVar) {
        int a;
        int a2;
        int a3;
        int a4;
        int a5;
        int a6;
        int a7;
        int a8;
        int a9;
        int a10;
        int a11;
        int a12;
        int a13;
        if (!getClass().equals(hsVar.getClass())) {
            return getClass().getName().compareTo(hsVar.getClass().getName());
        }
        int compareTo = Boolean.valueOf(m20181a()).compareTo(Boolean.valueOf(hsVar.m20181a()));
        if (compareTo != 0) {
            return compareTo;
        }
        if (m20181a() && (a13 = C17002gq.m20334a(this.f53913a, hsVar.f53913a)) != 0) {
            return a13;
        }
        int compareTo2 = Boolean.valueOf(m20170b()).compareTo(Boolean.valueOf(hsVar.m20170b()));
        if (compareTo2 != 0) {
            return compareTo2;
        }
        if (m20170b() && (a12 = C17002gq.m20336a(this.f53912a, hsVar.f53912a)) != 0) {
            return a12;
        }
        int compareTo3 = Boolean.valueOf(m20163c()).compareTo(Boolean.valueOf(hsVar.m20163c()));
        if (compareTo3 != 0) {
            return compareTo3;
        }
        if (m20163c() && (a11 = C17002gq.m20334a(this.f53918b, hsVar.f53918b)) != 0) {
            return a11;
        }
        int compareTo4 = Boolean.valueOf(m20158d()).compareTo(Boolean.valueOf(hsVar.m20158d()));
        if (compareTo4 != 0) {
            return compareTo4;
        }
        if (m20158d() && (a10 = C17002gq.m20334a(this.f53921c, hsVar.f53921c)) != 0) {
            return a10;
        }
        int compareTo5 = Boolean.valueOf(m20155e()).compareTo(Boolean.valueOf(hsVar.m20155e()));
        if (compareTo5 != 0) {
            return compareTo5;
        }
        if (m20155e() && (a9 = C17002gq.m20334a(this.f53923d, hsVar.f53923d)) != 0) {
            return a9;
        }
        int compareTo6 = Boolean.valueOf(m20153f()).compareTo(Boolean.valueOf(hsVar.m20153f()));
        if (compareTo6 != 0) {
            return compareTo6;
        }
        if (m20153f() && (a8 = C17002gq.m20337a(this.f53911a, hsVar.f53911a)) != 0) {
            return a8;
        }
        int compareTo7 = Boolean.valueOf(m20152g()).compareTo(Boolean.valueOf(hsVar.m20152g()));
        if (compareTo7 != 0) {
            return compareTo7;
        }
        if (m20152g() && (a7 = C17002gq.m20334a(this.f53924e, hsVar.f53924e)) != 0) {
            return a7;
        }
        int compareTo8 = Boolean.valueOf(m20151h()).compareTo(Boolean.valueOf(hsVar.m20151h()));
        if (compareTo8 != 0) {
            return compareTo8;
        }
        if (m20151h() && (a6 = C17002gq.m20337a(this.f53917b, hsVar.f53917b)) != 0) {
            return a6;
        }
        int compareTo9 = Boolean.valueOf(m20150i()).compareTo(Boolean.valueOf(hsVar.m20150i()));
        if (compareTo9 != 0) {
            return compareTo9;
        }
        if (m20150i() && (a5 = C17002gq.m20337a(this.f53920c, hsVar.f53920c)) != 0) {
            return a5;
        }
        int compareTo10 = Boolean.valueOf(m20149j()).compareTo(Boolean.valueOf(hsVar.m20149j()));
        if (compareTo10 != 0) {
            return compareTo10;
        }
        if (m20149j() && (a4 = C17002gq.m20329a(this.f53915a, hsVar.f53915a)) != 0) {
            return a4;
        }
        int compareTo11 = Boolean.valueOf(m20148k()).compareTo(Boolean.valueOf(hsVar.m20148k()));
        if (compareTo11 != 0) {
            return compareTo11;
        }
        if (m20148k() && (a3 = C17002gq.m20329a(this.f53919b, hsVar.f53919b)) != 0) {
            return a3;
        }
        int compareTo12 = Boolean.valueOf(m20146m()).compareTo(Boolean.valueOf(hsVar.m20146m()));
        if (compareTo12 != 0) {
            return compareTo12;
        }
        if (m20146m() && (a2 = C17002gq.m20326a(this.f53916a, hsVar.f53916a)) != 0) {
            return a2;
        }
        int compareTo13 = Boolean.valueOf(m20145n()).compareTo(Boolean.valueOf(hsVar.m20145n()));
        if (compareTo13 != 0) {
            return compareTo13;
        }
        if (!m20145n() || (a = C17002gq.m20329a(this.f53922c, hsVar.f53922c)) == 0) {
            return 0;
        }
        return a;
    }

    /* renamed from: a */
    public long m20186a() {
        return this.f53912a;
    }

    /* renamed from: a */
    public C17035hs m20185a() {
        return new C17035hs(this);
    }

    /* renamed from: a */
    public C17035hs m20180a(int i) {
        this.f53911a = i;
        m20166b(true);
        return this;
    }

    /* renamed from: a */
    public C17035hs m20177a(String str) {
        this.f53913a = str;
        return this;
    }

    /* renamed from: a */
    public C17035hs m20175a(Map<String, String> map) {
        this.f53915a = map;
        return this;
    }

    /* renamed from: a */
    public String m20184a() {
        return this.f53913a;
    }

    /* renamed from: a */
    public Map<String, String> m20183a() {
        return this.f53915a;
    }

    /* renamed from: a */
    public void m20182a() {
        if (this.f53913a == null) {
            throw new C17074jc("Required field 'id' was not present! Struct: " + toString());
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: a */
    public void mo19720a(AbstractC17015gz gzVar) {
        gzVar.mo19672f();
        while (true) {
            C17008gv h = gzVar.mo19670h();
            if (h.f53527b == 0) {
                gzVar.mo19671g();
                if (m20170b()) {
                    m20182a();
                    return;
                }
                throw new C17074jc("Required field 'messageTs' was not found in serialized data! Struct: " + toString());
            }
            int i = 0;
            switch (h.f53528c) {
                case 1:
                    if (h.f53527b == 11) {
                        this.f53913a = gzVar.mo19631v();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 2:
                    if (h.f53527b == 10) {
                        this.f53912a = gzVar.mo19661t();
                        m20174a(true);
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 3:
                    if (h.f53527b == 11) {
                        this.f53918b = gzVar.mo19631v();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 4:
                    if (h.f53527b == 11) {
                        this.f53921c = gzVar.mo19631v();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 5:
                    if (h.f53527b == 11) {
                        this.f53923d = gzVar.mo19631v();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 6:
                    if (h.f53527b == 8) {
                        this.f53911a = gzVar.mo19662s();
                        m20166b(true);
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 7:
                    if (h.f53527b == 11) {
                        this.f53924e = gzVar.mo19631v();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 8:
                    if (h.f53527b == 8) {
                        this.f53917b = gzVar.mo19662s();
                        m20160c(true);
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 9:
                    if (h.f53527b == 8) {
                        this.f53920c = gzVar.mo19662s();
                        m20156d(true);
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 10:
                    if (h.f53527b == 13) {
                        C17014gy j = gzVar.mo19634j();
                        this.f53915a = new HashMap(j.f53538c * 2);
                        while (i < j.f53538c) {
                            this.f53915a.put(gzVar.mo19631v(), gzVar.mo19631v());
                            i++;
                        }
                        gzVar.mo19668k();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 11:
                    if (h.f53527b == 13) {
                        C17014gy j2 = gzVar.mo19634j();
                        this.f53919b = new HashMap(j2.f53538c * 2);
                        while (i < j2.f53538c) {
                            this.f53919b.put(gzVar.mo19631v(), gzVar.mo19631v());
                            i++;
                        }
                        gzVar.mo19668k();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 12:
                    if (h.f53527b == 2) {
                        this.f53916a = gzVar.mo19665p();
                        m20154e(true);
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                case 13:
                    if (h.f53527b == 13) {
                        C17014gy j3 = gzVar.mo19634j();
                        this.f53922c = new HashMap(j3.f53538c * 2);
                        while (i < j3.f53538c) {
                            this.f53922c.put(gzVar.mo19631v(), gzVar.mo19631v());
                            i++;
                        }
                        gzVar.mo19668k();
                        break;
                    }
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
                default:
                    C17017ha.m20312a(gzVar, h.f53527b);
                    break;
            }
            gzVar.mo19669i();
        }
    }

    /* renamed from: a */
    public void m20176a(String str, String str2) {
        if (this.f53915a == null) {
            this.f53915a = new HashMap();
        }
        this.f53915a.put(str, str2);
    }

    /* renamed from: a */
    public void m20174a(boolean z) {
        this.f53914a.set(0, z);
    }

    /* renamed from: a */
    public boolean m20181a() {
        return this.f53913a != null;
    }

    /* renamed from: a */
    public boolean m20178a(C17035hs hsVar) {
        if (hsVar == null) {
            return false;
        }
        boolean a = m20181a();
        boolean a2 = hsVar.m20181a();
        if (((a || a2) && (!a || !a2 || !this.f53913a.equals(hsVar.f53913a))) || this.f53912a != hsVar.f53912a) {
            return false;
        }
        boolean c = m20163c();
        boolean c2 = hsVar.m20163c();
        if ((c || c2) && (!c || !c2 || !this.f53918b.equals(hsVar.f53918b))) {
            return false;
        }
        boolean d = m20158d();
        boolean d2 = hsVar.m20158d();
        if ((d || d2) && (!d || !d2 || !this.f53921c.equals(hsVar.f53921c))) {
            return false;
        }
        boolean e = m20155e();
        boolean e2 = hsVar.m20155e();
        if ((e || e2) && (!e || !e2 || !this.f53923d.equals(hsVar.f53923d))) {
            return false;
        }
        boolean f = m20153f();
        boolean f2 = hsVar.m20153f();
        if ((f || f2) && (!f || !f2 || this.f53911a != hsVar.f53911a)) {
            return false;
        }
        boolean g = m20152g();
        boolean g2 = hsVar.m20152g();
        if ((g || g2) && (!g || !g2 || !this.f53924e.equals(hsVar.f53924e))) {
            return false;
        }
        boolean h = m20151h();
        boolean h2 = hsVar.m20151h();
        if ((h || h2) && (!h || !h2 || this.f53917b != hsVar.f53917b)) {
            return false;
        }
        boolean i = m20150i();
        boolean i2 = hsVar.m20150i();
        if ((i || i2) && (!i || !i2 || this.f53920c != hsVar.f53920c)) {
            return false;
        }
        boolean j = m20149j();
        boolean j2 = hsVar.m20149j();
        if ((j || j2) && (!j || !j2 || !this.f53915a.equals(hsVar.f53915a))) {
            return false;
        }
        boolean k = m20148k();
        boolean k2 = hsVar.m20148k();
        if ((k || k2) && (!k || !k2 || !this.f53919b.equals(hsVar.f53919b))) {
            return false;
        }
        boolean m = m20146m();
        boolean m2 = hsVar.m20146m();
        if ((m || m2) && (!m || !m2 || this.f53916a != hsVar.f53916a)) {
            return false;
        }
        boolean n = m20145n();
        boolean n2 = hsVar.m20145n();
        if (n || n2) {
            return n && n2 && this.f53922c.equals(hsVar.f53922c);
        }
        return true;
    }

    /* renamed from: b */
    public int m20173b() {
        return this.f53917b;
    }

    /* renamed from: b */
    public C17035hs m20169b(int i) {
        this.f53917b = i;
        m20160c(true);
        return this;
    }

    /* renamed from: b */
    public C17035hs m20168b(String str) {
        this.f53918b = str;
        return this;
    }

    /* renamed from: b */
    public String m20172b() {
        return this.f53918b;
    }

    /* renamed from: b */
    public Map<String, String> m20171b() {
        return this.f53919b;
    }

    @Override // com.xiaomi.push.AbstractC17060iq
    /* renamed from: b */
    public void mo19719b(AbstractC17015gz gzVar) {
        m20182a();
        gzVar.mo19685a(f53897f);
        if (this.f53913a != null) {
            gzVar.mo19688a(f53898g);
            gzVar.mo19684a(this.f53913a);
            gzVar.mo19679b();
        }
        gzVar.mo19688a(f53899h);
        gzVar.mo19689a(this.f53912a);
        gzVar.mo19679b();
        if (this.f53918b != null && m20163c()) {
            gzVar.mo19688a(f53900i);
            gzVar.mo19684a(this.f53918b);
            gzVar.mo19679b();
        }
        if (this.f53921c != null && m20158d()) {
            gzVar.mo19688a(f53901j);
            gzVar.mo19684a(this.f53921c);
            gzVar.mo19679b();
        }
        if (this.f53923d != null && m20155e()) {
            gzVar.mo19688a(f53902k);
            gzVar.mo19684a(this.f53923d);
            gzVar.mo19679b();
        }
        if (m20153f()) {
            gzVar.mo19688a(f53903l);
            gzVar.mo19690a(this.f53911a);
            gzVar.mo19679b();
        }
        if (this.f53924e != null && m20152g()) {
            gzVar.mo19688a(f53904m);
            gzVar.mo19684a(this.f53924e);
            gzVar.mo19679b();
        }
        if (m20151h()) {
            gzVar.mo19688a(f53905n);
            gzVar.mo19690a(this.f53917b);
            gzVar.mo19679b();
        }
        if (m20150i()) {
            gzVar.mo19688a(f53906o);
            gzVar.mo19690a(this.f53920c);
            gzVar.mo19679b();
        }
        if (this.f53915a != null && m20149j()) {
            gzVar.mo19688a(f53907p);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f53915a.size()));
            for (Map.Entry<String, String> entry : this.f53915a.entrySet()) {
                gzVar.mo19684a(entry.getKey());
                gzVar.mo19684a(entry.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (this.f53919b != null && m20148k()) {
            gzVar.mo19688a(f53908q);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f53919b.size()));
            for (Map.Entry<String, String> entry2 : this.f53919b.entrySet()) {
                gzVar.mo19684a(entry2.getKey());
                gzVar.mo19684a(entry2.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        if (m20146m()) {
            gzVar.mo19688a(f53909r);
            gzVar.mo19681a(this.f53916a);
            gzVar.mo19679b();
        }
        if (this.f53922c != null && m20145n()) {
            gzVar.mo19688a(f53910s);
            gzVar.mo19686a(new C17014gy((byte) 11, (byte) 11, this.f53922c.size()));
            for (Map.Entry<String, String> entry3 : this.f53922c.entrySet()) {
                gzVar.mo19684a(entry3.getKey());
                gzVar.mo19684a(entry3.getValue());
            }
            gzVar.mo19675d();
            gzVar.mo19679b();
        }
        gzVar.mo19677c();
        gzVar.mo19692a();
    }

    /* renamed from: b */
    public void m20167b(String str, String str2) {
        if (this.f53919b == null) {
            this.f53919b = new HashMap();
        }
        this.f53919b.put(str, str2);
    }

    /* renamed from: b */
    public void m20166b(boolean z) {
        this.f53914a.set(1, z);
    }

    /* renamed from: b */
    public boolean m20170b() {
        return this.f53914a.get(0);
    }

    /* renamed from: c */
    public int m20165c() {
        return this.f53920c;
    }

    /* renamed from: c */
    public C17035hs m20162c(int i) {
        this.f53920c = i;
        m20156d(true);
        return this;
    }

    /* renamed from: c */
    public C17035hs m20161c(String str) {
        this.f53921c = str;
        return this;
    }

    /* renamed from: c */
    public String m20164c() {
        return this.f53921c;
    }

    /* renamed from: c */
    public void m20160c(boolean z) {
        this.f53914a.set(2, z);
    }

    /* renamed from: c */
    public boolean m20163c() {
        return this.f53918b != null;
    }

    /* renamed from: d */
    public C17035hs m20157d(String str) {
        this.f53923d = str;
        return this;
    }

    /* renamed from: d */
    public String m20159d() {
        return this.f53923d;
    }

    /* renamed from: d */
    public void m20156d(boolean z) {
        this.f53914a.set(3, z);
    }

    /* renamed from: d */
    public boolean m20158d() {
        return this.f53921c != null;
    }

    /* renamed from: e */
    public void m20154e(boolean z) {
        this.f53914a.set(4, z);
    }

    /* renamed from: e */
    public boolean m20155e() {
        return this.f53923d != null;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C17035hs)) {
            return m20178a((C17035hs) obj);
        }
        return false;
    }

    /* renamed from: f */
    public boolean m20153f() {
        return this.f53914a.get(1);
    }

    /* renamed from: g */
    public boolean m20152g() {
        return this.f53924e != null;
    }

    /* renamed from: h */
    public boolean m20151h() {
        return this.f53914a.get(2);
    }

    public int hashCode() {
        return 0;
    }

    /* renamed from: i */
    public boolean m20150i() {
        return this.f53914a.get(3);
    }

    /* renamed from: j */
    public boolean m20149j() {
        return this.f53915a != null;
    }

    /* renamed from: k */
    public boolean m20148k() {
        return this.f53919b != null;
    }

    /* renamed from: l */
    public boolean m20147l() {
        return this.f53916a;
    }

    /* renamed from: m */
    public boolean m20146m() {
        return this.f53914a.get(4);
    }

    /* renamed from: n */
    public boolean m20145n() {
        return this.f53922c != null;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("PushMetaInfo(");
        sb.append("id:");
        String str = this.f53913a;
        if (str == null) {
            sb.append(Constants.f8361n);
        } else {
            sb.append(str);
        }
        sb.append(", ");
        sb.append("messageTs:");
        sb.append(this.f53912a);
        if (m20163c()) {
            sb.append(", ");
            sb.append("topic:");
            String str2 = this.f53918b;
            if (str2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str2);
            }
        }
        if (m20158d()) {
            sb.append(", ");
            sb.append("title:");
            String str3 = this.f53921c;
            if (str3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str3);
            }
        }
        if (m20155e()) {
            sb.append(", ");
            sb.append("description:");
            String str4 = this.f53923d;
            if (str4 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str4);
            }
        }
        if (m20153f()) {
            sb.append(", ");
            sb.append("notifyType:");
            sb.append(this.f53911a);
        }
        if (m20152g()) {
            sb.append(", ");
            sb.append("url:");
            String str5 = this.f53924e;
            if (str5 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(str5);
            }
        }
        if (m20151h()) {
            sb.append(", ");
            sb.append("passThrough:");
            sb.append(this.f53917b);
        }
        if (m20150i()) {
            sb.append(", ");
            sb.append("notifyId:");
            sb.append(this.f53920c);
        }
        if (m20149j()) {
            sb.append(", ");
            sb.append("extra:");
            Map<String, String> map = this.f53915a;
            if (map == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map);
            }
        }
        if (m20148k()) {
            sb.append(", ");
            sb.append("internal:");
            Map<String, String> map2 = this.f53919b;
            if (map2 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map2);
            }
        }
        if (m20146m()) {
            sb.append(", ");
            sb.append("ignoreRegInfo:");
            sb.append(this.f53916a);
        }
        if (m20145n()) {
            sb.append(", ");
            sb.append("apsProperFields:");
            Map<String, String> map3 = this.f53922c;
            if (map3 == null) {
                sb.append(Constants.f8361n);
            } else {
                sb.append(map3);
            }
        }
        sb.append(")");
        return sb.toString();
    }
}
