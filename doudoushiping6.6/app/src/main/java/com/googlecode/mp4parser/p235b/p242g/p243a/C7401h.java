package com.googlecode.mp4parser.p235b.p242g.p243a;

import com.p117c.p118a.C3928g;
import com.p117c.p118a.C3930i;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

@AbstractC7400g(m45378a = {3})
/* renamed from: com.googlecode.mp4parser.b.g.a.h */
/* loaded from: classes4.dex */
public class C7401h extends AbstractC7395b {

    /* renamed from: n */
    private static Logger f24673n = Logger.getLogger(C7401h.class.getName());

    /* renamed from: a */
    int f24674a;

    /* renamed from: b */
    int f24675b;

    /* renamed from: c */
    int f24676c;

    /* renamed from: d */
    int f24677d;

    /* renamed from: e */
    int f24678e;

    /* renamed from: g */
    String f24680g;

    /* renamed from: h */
    int f24681h;

    /* renamed from: i */
    int f24682i;

    /* renamed from: j */
    int f24683j;

    /* renamed from: k */
    C7398e f24684k;

    /* renamed from: l */
    C7408o f24685l;

    /* renamed from: f */
    int f24679f = 0;

    /* renamed from: m */
    List<AbstractC7395b> f24686m = new ArrayList();

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    /* renamed from: a */
    public void mo45343a(ByteBuffer byteBuffer) throws IOException {
        this.f24674a = C3928g.m57278d(byteBuffer);
        int f = C3928g.m57276f(byteBuffer);
        this.f24675b = f >>> 7;
        this.f24676c = (f >>> 6) & 1;
        this.f24677d = (f >>> 5) & 1;
        this.f24678e = f & 31;
        if (this.f24675b == 1) {
            this.f24682i = C3928g.m57278d(byteBuffer);
        }
        if (this.f24676c == 1) {
            this.f24679f = C3928g.m57276f(byteBuffer);
            this.f24680g = C3928g.m57281a(byteBuffer, this.f24679f);
        }
        if (this.f24677d == 1) {
            this.f24683j = C3928g.m57278d(byteBuffer);
        }
        int i = 0;
        int k = m45405k() + 1 + 2 + 1 + (this.f24675b == 1 ? 2 : 0) + (this.f24676c == 1 ? this.f24679f + 1 : 0);
        if (this.f24677d == 1) {
            i = 2;
        }
        int i2 = k + i;
        int position = byteBuffer.position();
        if (m45407i() > i2 + 2) {
            AbstractC7395b a = C7406m.m45348a(-1, byteBuffer);
            long position2 = byteBuffer.position() - position;
            Logger logger = f24673n;
            StringBuilder sb = new StringBuilder();
            sb.append(a);
            sb.append(" - ESDescriptor1 read: ");
            sb.append(position2);
            sb.append(", size: ");
            sb.append(a != null ? Integer.valueOf(a.m45407i()) : null);
            logger.finer(sb.toString());
            if (a != null) {
                int i3 = a.m45407i();
                byteBuffer.position(position + i3);
                i2 += i3;
            } else {
                i2 = (int) (i2 + position2);
            }
            if (a instanceof C7398e) {
                this.f24684k = (C7398e) a;
            }
        }
        int position3 = byteBuffer.position();
        if (m45407i() > i2 + 2) {
            AbstractC7395b a2 = C7406m.m45348a(-1, byteBuffer);
            long position4 = byteBuffer.position() - position3;
            Logger logger2 = f24673n;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(a2);
            sb2.append(" - ESDescriptor2 read: ");
            sb2.append(position4);
            sb2.append(", size: ");
            sb2.append(a2 != null ? Integer.valueOf(a2.m45407i()) : null);
            logger2.finer(sb2.toString());
            if (a2 != null) {
                int i4 = a2.m45407i();
                byteBuffer.position(position3 + i4);
                i2 += i4;
            } else {
                i2 = (int) (i2 + position4);
            }
            if (a2 instanceof C7408o) {
                this.f24685l = (C7408o) a2;
            }
        } else {
            f24673n.warning("SLConfigDescriptor is missing!");
        }
        while (m45407i() - i2 > 2) {
            int position5 = byteBuffer.position();
            AbstractC7395b a3 = C7406m.m45348a(-1, byteBuffer);
            long position6 = byteBuffer.position() - position5;
            Logger logger3 = f24673n;
            StringBuilder sb3 = new StringBuilder();
            sb3.append(a3);
            sb3.append(" - ESDescriptor3 read: ");
            sb3.append(position6);
            sb3.append(", size: ");
            sb3.append(a3 != null ? Integer.valueOf(a3.m45407i()) : null);
            logger3.finer(sb3.toString());
            if (a3 != null) {
                int i5 = a3.m45407i();
                byteBuffer.position(position5 + i5);
                i2 += i5;
            } else {
                i2 = (int) (i2 + position6);
            }
            this.f24686m.add(a3);
        }
    }

    /* renamed from: a */
    public int m45376a() {
        int i = this.f24675b > 0 ? 7 : 5;
        if (this.f24676c > 0) {
            i += this.f24679f + 1;
        }
        if (this.f24677d > 0) {
            i += 2;
        }
        return i + this.f24684k.m45398a() + this.f24685l.m45345b();
    }

    /* renamed from: b */
    public ByteBuffer m45371b() {
        ByteBuffer allocate = ByteBuffer.allocate(m45376a());
        C3930i.m57254d(allocate, 3);
        C3930i.m57254d(allocate, m45376a() - 2);
        C3930i.m57261b(allocate, this.f24674a);
        C3930i.m57254d(allocate, (this.f24675b << 7) | (this.f24676c << 6) | (this.f24677d << 5) | (this.f24678e & 31));
        if (this.f24675b > 0) {
            C3930i.m57261b(allocate, this.f24682i);
        }
        if (this.f24676c > 0) {
            C3930i.m57254d(allocate, this.f24679f);
            C3930i.m57252d(allocate, this.f24680g);
        }
        if (this.f24677d > 0) {
            C3930i.m57261b(allocate, this.f24683j);
        }
        ByteBuffer b = this.f24684k.m45394b();
        ByteBuffer c = this.f24685l.m45344c();
        allocate.put(b.array());
        allocate.put(c.array());
        return allocate;
    }

    /* renamed from: c */
    public C7398e m45369c() {
        return this.f24684k;
    }

    /* renamed from: d */
    public C7408o m45367d() {
        return this.f24685l;
    }

    /* renamed from: a */
    public void m45374a(C7398e eVar) {
        this.f24684k = eVar;
    }

    /* renamed from: a */
    public void m45373a(C7408o oVar) {
        this.f24685l = oVar;
    }

    /* renamed from: e */
    public List<AbstractC7395b> m45365e() {
        return this.f24686m;
    }

    /* renamed from: f */
    public int m45363f() {
        return this.f24683j;
    }

    /* renamed from: a */
    public void m45375a(int i) {
        this.f24683j = i;
    }

    /* renamed from: g */
    public int m45361g() {
        return this.f24674a;
    }

    /* renamed from: b */
    public void m45370b(int i) {
        this.f24674a = i;
    }

    /* renamed from: l */
    public int m45357l() {
        return this.f24675b;
    }

    /* renamed from: c */
    public void m45368c(int i) {
        this.f24675b = i;
    }

    /* renamed from: m */
    public int m45356m() {
        return this.f24676c;
    }

    /* renamed from: d */
    public void m45366d(int i) {
        this.f24676c = i;
    }

    /* renamed from: n */
    public int m45355n() {
        return this.f24677d;
    }

    /* renamed from: e */
    public void m45364e(int i) {
        this.f24677d = i;
    }

    /* renamed from: o */
    public int m45354o() {
        return this.f24678e;
    }

    /* renamed from: f */
    public void m45362f(int i) {
        this.f24678e = i;
    }

    /* renamed from: p */
    public int m45353p() {
        return this.f24679f;
    }

    /* renamed from: g */
    public void m45360g(int i) {
        this.f24679f = i;
    }

    /* renamed from: q */
    public String m45352q() {
        return this.f24680g;
    }

    /* renamed from: a */
    public void m45372a(String str) {
        this.f24680g = str;
    }

    /* renamed from: r */
    public int m45351r() {
        return this.f24681h;
    }

    /* renamed from: h */
    public void m45359h(int i) {
        this.f24681h = i;
    }

    /* renamed from: s */
    public int m45350s() {
        return this.f24682i;
    }

    /* renamed from: i */
    public void m45358i(int i) {
        this.f24682i = i;
    }

    @Override // com.googlecode.mp4parser.p235b.p242g.p243a.AbstractC7395b
    public String toString() {
        return "ESDescriptor{esId=" + this.f24674a + ", streamDependenceFlag=" + this.f24675b + ", URLFlag=" + this.f24676c + ", oCRstreamFlag=" + this.f24677d + ", streamPriority=" + this.f24678e + ", URLLength=" + this.f24679f + ", URLString='" + this.f24680g + "', remoteODFlag=" + this.f24681h + ", dependsOnEsId=" + this.f24682i + ", oCREsId=" + this.f24683j + ", decoderConfigDescriptor=" + this.f24684k + ", slConfigDescriptor=" + this.f24685l + '}';
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        C7401h hVar = (C7401h) obj;
        if (this.f24676c != hVar.f24676c || this.f24679f != hVar.f24679f || this.f24682i != hVar.f24682i || this.f24674a != hVar.f24674a || this.f24683j != hVar.f24683j || this.f24677d != hVar.f24677d || this.f24681h != hVar.f24681h || this.f24675b != hVar.f24675b || this.f24678e != hVar.f24678e) {
            return false;
        }
        String str = this.f24680g;
        if (str == null ? hVar.f24680g != null : !str.equals(hVar.f24680g)) {
            return false;
        }
        C7398e eVar = this.f24684k;
        if (eVar == null ? hVar.f24684k != null : !eVar.equals(hVar.f24684k)) {
            return false;
        }
        List<AbstractC7395b> list = this.f24686m;
        if (list == null ? hVar.f24686m != null : !list.equals(hVar.f24686m)) {
            return false;
        }
        C7408o oVar = this.f24685l;
        return oVar == null ? hVar.f24685l == null : oVar.equals(hVar.f24685l);
    }

    public int hashCode() {
        int i = ((((((((((this.f24674a * 31) + this.f24675b) * 31) + this.f24676c) * 31) + this.f24677d) * 31) + this.f24678e) * 31) + this.f24679f) * 31;
        String str = this.f24680g;
        int i2 = 0;
        int hashCode = (((((((i + (str != null ? str.hashCode() : 0)) * 31) + this.f24681h) * 31) + this.f24682i) * 31) + this.f24683j) * 31;
        C7398e eVar = this.f24684k;
        int hashCode2 = (hashCode + (eVar != null ? eVar.hashCode() : 0)) * 31;
        C7408o oVar = this.f24685l;
        int hashCode3 = (hashCode2 + (oVar != null ? oVar.hashCode() : 0)) * 31;
        List<AbstractC7395b> list = this.f24686m;
        if (list != null) {
            i2 = list.hashCode();
        }
        return hashCode3 + i2;
    }
}
