package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import android.util.Pair;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.source.AbstractC6539r;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.trackselection.AbstractC6690h;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.s */
/* loaded from: classes4.dex */
final class C6341s {

    /* renamed from: a */
    private static final int f19834a = 100;

    /* renamed from: b */
    private final AbstractC5959af.C5961a f19835b = new AbstractC5959af.C5961a();

    /* renamed from: c */
    private final AbstractC5959af.C5962b f19836c = new AbstractC5959af.C5962b();

    /* renamed from: d */
    private long f19837d;

    /* renamed from: e */
    private AbstractC5959af f19838e;

    /* renamed from: f */
    private int f19839f;

    /* renamed from: g */
    private boolean f19840g;

    /* renamed from: h */
    private C6339p f19841h;

    /* renamed from: i */
    private C6339p f19842i;

    /* renamed from: j */
    private C6339p f19843j;

    /* renamed from: k */
    private int f19844k;

    /* renamed from: l */
    private Object f19845l;

    /* renamed from: m */
    private long f19846m;

    /* renamed from: a */
    public void m49697a(AbstractC5959af afVar) {
        this.f19838e = afVar;
    }

    /* renamed from: a */
    public boolean m49703a(int i) {
        this.f19839f = i;
        return m49673i();
    }

    /* renamed from: a */
    public boolean m49686a(boolean z) {
        this.f19840g = z;
        return m49673i();
    }

    /* renamed from: a */
    public boolean m49691a(AbstractC6539r rVar) {
        C6339p pVar = this.f19843j;
        return pVar != null && pVar.f19812a == rVar;
    }

    /* renamed from: a */
    public void m49699a(long j) {
        C6339p pVar = this.f19843j;
        if (pVar != null) {
            pVar.m49711c(j);
        }
    }

    /* renamed from: a */
    public boolean m49704a() {
        C6339p pVar = this.f19843j;
        return pVar == null || (!pVar.f19819h.f19833g && this.f19843j.m49717b() && this.f19843j.f19819h.f19831e != C6011c.f17743b && this.f19844k < 100);
    }

    @AbstractC0209ag
    /* renamed from: a */
    public C6340q m49698a(long j, C6693u uVar) {
        C6339p pVar = this.f19843j;
        if (pVar == null) {
            return m49687a(uVar);
        }
        return m49695a(pVar, j);
    }

    /* renamed from: a */
    public AbstractC6539r m49685a(AbstractC5951aa[] aaVarArr, AbstractC6690h hVar, AbstractC6750b bVar, AbstractC6541s sVar, Object obj, C6340q qVar) {
        C6339p pVar = this.f19843j;
        C6339p pVar2 = new C6339p(aaVarArr, pVar == null ? qVar.f19828b : pVar.m49725a() + this.f19843j.f19819h.f19831e, hVar, bVar, sVar, obj, qVar);
        if (this.f19843j != null) {
            C6808a.m47822b(m49676f());
            this.f19843j.f19820i = pVar2;
        }
        this.f19845l = null;
        this.f19843j = pVar2;
        this.f19844k++;
        return pVar2.f19812a;
    }

    /* renamed from: b */
    public C6339p m49684b() {
        return this.f19843j;
    }

    /* renamed from: c */
    public C6339p m49679c() {
        return this.f19841h;
    }

    /* renamed from: d */
    public C6339p m49678d() {
        return this.f19842i;
    }

    /* renamed from: e */
    public C6339p m49677e() {
        return m49676f() ? this.f19841h : this.f19843j;
    }

    /* renamed from: f */
    public boolean m49676f() {
        return this.f19841h != null;
    }

    /* renamed from: g */
    public C6339p m49675g() {
        C6339p pVar = this.f19842i;
        C6808a.m47822b((pVar == null || pVar.f19820i == null) ? false : true);
        this.f19842i = this.f19842i.f19820i;
        return this.f19842i;
    }

    /* renamed from: h */
    public C6339p m49674h() {
        C6339p pVar = this.f19841h;
        if (pVar != null) {
            if (pVar == this.f19842i) {
                this.f19842i = pVar.f19820i;
            }
            this.f19841h.m49707e();
            this.f19844k--;
            if (this.f19844k == 0) {
                this.f19843j = null;
                this.f19845l = this.f19841h.f19813b;
                this.f19846m = this.f19841h.f19819h.f19827a.f20815d;
            }
            this.f19841h = this.f19841h.f19820i;
        } else {
            C6339p pVar2 = this.f19843j;
            this.f19841h = pVar2;
            this.f19842i = pVar2;
        }
        return this.f19841h;
    }

    /* renamed from: a */
    public boolean m49696a(C6339p pVar) {
        boolean z = false;
        C6808a.m47822b(pVar != null);
        this.f19843j = pVar;
        while (pVar.f19820i != null) {
            pVar = pVar.f19820i;
            if (pVar == this.f19842i) {
                this.f19842i = this.f19841h;
                z = true;
            }
            pVar.m49707e();
            this.f19844k--;
        }
        this.f19843j.f19820i = null;
        return z;
    }

    /* renamed from: b */
    public void m49680b(boolean z) {
        C6339p e = m49677e();
        if (e != null) {
            this.f19845l = z ? e.f19813b : null;
            this.f19846m = e.f19819h.f19827a.f20815d;
            e.m49707e();
            m49696a(e);
        } else if (!z) {
            this.f19845l = null;
        }
        this.f19841h = null;
        this.f19843j = null;
        this.f19842i = null;
        this.f19844k = 0;
    }

    /* renamed from: a */
    public boolean m49690a(AbstractC6541s.C6542a aVar, long j) {
        int i = aVar.f20812a;
        C6339p pVar = null;
        int i2 = i;
        for (C6339p e = m49677e(); e != null; e = e.f19820i) {
            if (pVar == null) {
                e.f19819h = m49693a(e.f19819h, i2);
            } else if (i2 == -1 || !e.f19813b.equals(this.f19838e.mo48994a(i2, this.f19835b, true).f17297b)) {
                return !m49696a(pVar);
            } else {
                C6340q a = m49695a(pVar, j);
                if (a == null) {
                    return !m49696a(pVar);
                }
                e.f19819h = m49693a(e.f19819h, i2);
                if (!m49694a(e, a)) {
                    return !m49696a(pVar);
                }
            }
            if (e.f19819h.f19832f) {
                i2 = this.f19838e.m51029a(i2, this.f19835b, this.f19836c, this.f19839f, this.f19840g);
            }
            pVar = e;
        }
        return true;
    }

    /* renamed from: a */
    public C6340q m49693a(C6340q qVar, int i) {
        return m49692a(qVar, qVar.f19827a.m48971a(i));
    }

    /* renamed from: a */
    public AbstractC6541s.C6542a m49701a(int i, long j) {
        return m49700a(i, j, m49683b(i));
    }

    /* renamed from: a */
    private AbstractC6541s.C6542a m49700a(int i, long j, long j2) {
        this.f19838e.m51030a(i, this.f19835b);
        int a = this.f19835b.m51020a(j);
        if (a == -1) {
            return new AbstractC6541s.C6542a(i, j2);
        }
        return new AbstractC6541s.C6542a(i, a, this.f19835b.m51016b(a), j2);
    }

    /* renamed from: b */
    private long m49683b(int i) {
        int a;
        Object obj = this.f19838e.mo48994a(i, this.f19835b, true).f17297b;
        int i2 = this.f19835b.f17298c;
        Object obj2 = this.f19845l;
        if (!(obj2 == null || (a = this.f19838e.mo48992a(obj2)) == -1 || this.f19838e.m51030a(a, this.f19835b).f17298c != i2)) {
            return this.f19846m;
        }
        for (C6339p e = m49677e(); e != null; e = e.f19820i) {
            if (e.f19813b.equals(obj)) {
                return e.f19819h.f19827a.f20815d;
            }
        }
        for (C6339p e2 = m49677e(); e2 != null; e2 = e2.f19820i) {
            int a2 = this.f19838e.mo48992a(e2.f19813b);
            if (a2 != -1 && this.f19838e.m51030a(a2, this.f19835b).f17298c == i2) {
                return e2.f19819h.f19827a.f20815d;
            }
        }
        long j = this.f19837d;
        this.f19837d = 1 + j;
        return j;
    }

    /* renamed from: a */
    private boolean m49694a(C6339p pVar, C6340q qVar) {
        C6340q qVar2 = pVar.f19819h;
        return qVar2.f19828b == qVar.f19828b && qVar2.f19829c == qVar.f19829c && qVar2.f19827a.equals(qVar.f19827a);
    }

    /* renamed from: i */
    private boolean m49673i() {
        C6339p e = m49677e();
        if (e == null) {
            return true;
        }
        while (true) {
            int a = this.f19838e.m51029a(e.f19819h.f19827a.f20812a, this.f19835b, this.f19836c, this.f19839f, this.f19840g);
            while (e.f19820i != null && !e.f19819h.f19832f) {
                e = e.f19820i;
            }
            if (a == -1 || e.f19820i == null || e.f19820i.f19819h.f19827a.f20812a != a) {
                break;
            }
            e = e.f19820i;
        }
        boolean a2 = m49696a(e);
        e.f19819h = m49692a(e.f19819h, e.f19819h.f19827a);
        return !a2 || !m49676f();
    }

    /* renamed from: a */
    private C6340q m49687a(C6693u uVar) {
        return m49689a(uVar.f21849c, uVar.f21851e, uVar.f21850d);
    }

    @AbstractC0209ag
    /* renamed from: a */
    private C6340q m49695a(C6339p pVar, long j) {
        int i;
        long j2;
        C6340q qVar = pVar.f19819h;
        if (qVar.f19832f) {
            int a = this.f19838e.m51029a(qVar.f19827a.f20812a, this.f19835b, this.f19836c, this.f19839f, this.f19840g);
            if (a == -1) {
                return null;
            }
            int i2 = this.f19838e.mo48994a(a, this.f19835b, true).f17298c;
            Object obj = this.f19835b.f17297b;
            long j3 = qVar.f19827a.f20815d;
            long j4 = 0;
            if (this.f19838e.m51028a(i2, this.f19836c).f17307f == a) {
                Pair<Integer, Long> a2 = this.f19838e.m51025a(this.f19836c, this.f19835b, i2, C6011c.f17743b, Math.max(0L, (pVar.m49725a() + qVar.f19831e) - j));
                if (a2 == null) {
                    return null;
                }
                i = ((Integer) a2.first).intValue();
                j4 = ((Long) a2.second).longValue();
                if (pVar.f19820i == null || !pVar.f19820i.f19813b.equals(obj)) {
                    j2 = this.f19837d;
                    this.f19837d = 1 + j2;
                } else {
                    j2 = pVar.f19820i.f19819h.f19827a.f20815d;
                }
                j3 = j2;
            } else {
                i = a;
            }
            long j5 = j4;
            return m49689a(m49700a(i, j5, j3), j5, j4);
        }
        AbstractC6541s.C6542a aVar = qVar.f19827a;
        this.f19838e.m51030a(aVar.f20812a, this.f19835b);
        if (aVar.m48972a()) {
            int i3 = aVar.f20813b;
            int d = this.f19835b.m51009d(i3);
            if (d == -1) {
                return null;
            }
            int a3 = this.f19835b.m51021a(i3, aVar.f20814c);
            if (a3 >= d) {
                return m49682b(aVar.f20812a, qVar.f19830d, aVar.f20815d);
            }
            if (!this.f19835b.m51015b(i3, a3)) {
                return null;
            }
            return m49702a(aVar.f20812a, i3, a3, qVar.f19830d, aVar.f20815d);
        } else if (qVar.f19829c != Long.MIN_VALUE) {
            int a4 = this.f19835b.m51020a(qVar.f19829c);
            if (a4 == -1) {
                return m49682b(aVar.f20812a, qVar.f19829c, aVar.f20815d);
            }
            int b = this.f19835b.m51016b(a4);
            if (!this.f19835b.m51015b(a4, b)) {
                return null;
            }
            return m49702a(aVar.f20812a, a4, b, qVar.f19829c, aVar.f20815d);
        } else {
            int e = this.f19835b.m51008e();
            if (e == 0) {
                return null;
            }
            int i4 = e - 1;
            if (this.f19835b.m51022a(i4) != Long.MIN_VALUE || this.f19835b.m51012c(i4)) {
                return null;
            }
            int b2 = this.f19835b.m51016b(i4);
            if (!this.f19835b.m51015b(i4, b2)) {
                return null;
            }
            return m49702a(aVar.f20812a, i4, b2, this.f19835b.m51017b(), aVar.f20815d);
        }
    }

    /* renamed from: a */
    private C6340q m49692a(C6340q qVar, AbstractC6541s.C6542a aVar) {
        long j;
        long b;
        long j2 = qVar.f19828b;
        long j3 = qVar.f19829c;
        boolean b2 = m49681b(aVar, j3);
        boolean a = m49688a(aVar, b2);
        this.f19838e.m51030a(aVar.f20812a, this.f19835b);
        if (aVar.m48972a()) {
            b = this.f19835b.m51011c(aVar.f20813b, aVar.f20814c);
        } else if (j3 == Long.MIN_VALUE) {
            b = this.f19835b.m51017b();
        } else {
            j = j3;
            return new C6340q(aVar, j2, j3, qVar.f19830d, j, b2, a);
        }
        j = b;
        return new C6340q(aVar, j2, j3, qVar.f19830d, j, b2, a);
    }

    /* renamed from: a */
    private C6340q m49689a(AbstractC6541s.C6542a aVar, long j, long j2) {
        this.f19838e.m51030a(aVar.f20812a, this.f19835b);
        if (!aVar.m48972a()) {
            return m49682b(aVar.f20812a, j2, aVar.f20815d);
        }
        if (!this.f19835b.m51015b(aVar.f20813b, aVar.f20814c)) {
            return null;
        }
        return m49702a(aVar.f20812a, aVar.f20813b, aVar.f20814c, j, aVar.f20815d);
    }

    /* renamed from: a */
    private C6340q m49702a(int i, int i2, int i3, long j, long j2) {
        AbstractC6541s.C6542a aVar = new AbstractC6541s.C6542a(i, i2, i3, j2);
        boolean b = m49681b(aVar, Long.MIN_VALUE);
        boolean a = m49688a(aVar, b);
        return new C6340q(aVar, i3 == this.f19835b.m51016b(i2) ? this.f19835b.m51007f() : 0L, Long.MIN_VALUE, j, this.f19838e.m51030a(aVar.f20812a, this.f19835b).m51011c(aVar.f20813b, aVar.f20814c), b, a);
    }

    /* renamed from: b */
    private C6340q m49682b(int i, long j, long j2) {
        AbstractC6541s.C6542a aVar = new AbstractC6541s.C6542a(i, j2);
        this.f19838e.m51030a(aVar.f20812a, this.f19835b);
        int b = this.f19835b.m51014b(j);
        long a = b == -1 ? Long.MIN_VALUE : this.f19835b.m51022a(b);
        boolean b2 = m49681b(aVar, a);
        return new C6340q(aVar, j, a, C6011c.f17743b, a == Long.MIN_VALUE ? this.f19835b.m51017b() : a, b2, m49688a(aVar, b2));
    }

    /* renamed from: b */
    private boolean m49681b(AbstractC6541s.C6542a aVar, long j) {
        int e = this.f19838e.m51030a(aVar.f20812a, this.f19835b).m51008e();
        if (e == 0) {
            return true;
        }
        int i = e - 1;
        boolean a = aVar.m48972a();
        if (this.f19835b.m51022a(i) != Long.MIN_VALUE) {
            return !a && j == Long.MIN_VALUE;
        }
        int d = this.f19835b.m51009d(i);
        if (d == -1) {
            return false;
        }
        if (!(a && aVar.f20813b == i && aVar.f20814c == d + (-1))) {
            return !a && this.f19835b.m51016b(i) == d;
        }
        return true;
    }

    /* renamed from: a */
    private boolean m49688a(AbstractC6541s.C6542a aVar, boolean z) {
        return !this.f19838e.m51028a(this.f19838e.m51030a(aVar.f20812a, this.f19835b).f17298c, this.f19836c).f17306e && this.f19838e.m51024b(aVar.f20812a, this.f19835b, this.f19836c, this.f19839f, this.f19840g) && z;
    }
}
