package org.aspectj.p543b.p546b;

import org.aspectj.lang.AbstractC20324c;
import org.aspectj.lang.AbstractC20327d;
import org.aspectj.lang.AbstractC20328e;
import org.aspectj.lang.reflect.AbstractC20357z;
import org.aspectj.p543b.p544a.AbstractC20267a;

/* renamed from: org.aspectj.b.b.h */
/* loaded from: classes.dex */
class C20292h implements AbstractC20327d {

    /* renamed from: n */
    Object f62606n;

    /* renamed from: o */
    Object f62607o;

    /* renamed from: p */
    Object[] f62608p;

    /* renamed from: q */
    AbstractC20324c.AbstractC20326b f62609q;

    /* renamed from: r */
    private AbstractC20267a f62610r;

    /* renamed from: org.aspectj.b.b.h$b */
    /* loaded from: classes.dex */
    static class C20294b implements AbstractC20324c.AbstractC20326b {

        /* renamed from: a */
        String f62611a;

        /* renamed from: b */
        AbstractC20328e f62612b;

        /* renamed from: c */
        AbstractC20357z f62613c;

        /* renamed from: d */
        private int f62614d;

        public C20294b(int i, String str, AbstractC20328e eVar, AbstractC20357z zVar) {
            this.f62611a = str;
            this.f62612b = eVar;
            this.f62613c = zVar;
            this.f62614d = i;
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        /* renamed from: d */
        public int mo7042d() {
            return this.f62614d;
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        /* renamed from: c */
        public String mo7043c() {
            return this.f62611a;
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        /* renamed from: a */
        public AbstractC20328e mo7045a() {
            return this.f62612b;
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        /* renamed from: b */
        public AbstractC20357z mo7044b() {
            return this.f62613c;
        }

        /* renamed from: a */
        String m7146a(C20302n nVar) {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(nVar.m7119a(mo7043c()));
            stringBuffer.append("(");
            stringBuffer.append(((AbstractC20298l) mo7045a()).m7134b(nVar));
            stringBuffer.append(")");
            return stringBuffer.toString();
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        public final String toString() {
            return m7146a(C20302n.f62635k);
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        /* renamed from: e */
        public final String mo7041e() {
            return m7146a(C20302n.f62634j);
        }

        @Override // org.aspectj.lang.AbstractC20324c.AbstractC20326b
        /* renamed from: f */
        public final String mo7040f() {
            return m7146a(C20302n.f62636l);
        }
    }

    /* renamed from: org.aspectj.b.b.h$a */
    /* loaded from: classes.dex */
    static class C20293a extends C20294b implements AbstractC20324c.AbstractC20325a {
        public C20293a(int i, String str, AbstractC20328e eVar, AbstractC20357z zVar) {
            super(i, str, eVar, zVar);
        }
    }

    public C20292h(AbstractC20324c.AbstractC20326b bVar, Object obj, Object obj2, Object[] objArr) {
        this.f62609q = bVar;
        this.f62606n = obj;
        this.f62607o = obj2;
        this.f62608p = objArr;
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: c */
    public Object mo7052c() {
        return this.f62606n;
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: d */
    public Object mo7051d() {
        return this.f62607o;
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: e */
    public Object[] mo7050e() {
        if (this.f62608p == null) {
            this.f62608p = new Object[0];
        }
        Object[] objArr = this.f62608p;
        Object[] objArr2 = new Object[objArr.length];
        System.arraycopy(objArr, 0, objArr2, 0, objArr.length);
        return objArr2;
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: i */
    public AbstractC20324c.AbstractC20326b mo7046i() {
        return this.f62609q;
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: h */
    public String mo7047h() {
        return this.f62609q.mo7043c();
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: f */
    public AbstractC20328e mo7049f() {
        return this.f62609q.mo7045a();
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: g */
    public AbstractC20357z mo7048g() {
        return this.f62609q.mo7044b();
    }

    @Override // org.aspectj.lang.AbstractC20324c
    public final String toString() {
        return this.f62609q.toString();
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: a */
    public final String mo7054a() {
        return this.f62609q.mo7041e();
    }

    @Override // org.aspectj.lang.AbstractC20324c
    /* renamed from: b */
    public final String mo7053b() {
        return this.f62609q.mo7040f();
    }

    @Override // org.aspectj.lang.AbstractC20327d
    /* renamed from: a */
    public void mo7039a(AbstractC20267a aVar) {
        this.f62610r = aVar;
    }

    @Override // org.aspectj.lang.AbstractC20327d
    /* renamed from: j */
    public Object mo7037j() throws Throwable {
        AbstractC20267a aVar = this.f62610r;
        if (aVar == null) {
            return null;
        }
        return aVar.m7244a(aVar.m7243b());
    }

    @Override // org.aspectj.lang.AbstractC20327d
    /* renamed from: a */
    public Object mo7038a(Object[] objArr) throws Throwable {
        AbstractC20267a aVar = this.f62610r;
        if (aVar == null) {
            return null;
        }
        int a = aVar.m7246a();
        int i = 1048576 & a;
        int i2 = 1;
        boolean z = (65536 & a) != 0;
        int i3 = (a & 4096) != 0 ? 1 : 0;
        int i4 = (a & 256) != 0 ? 1 : 0;
        boolean z2 = (a & 16) != 0;
        boolean z3 = (a & 1) != 0;
        Object[] b = this.f62610r.m7243b();
        int i5 = i3 + 0 + ((!z2 || z) ? 0 : 1);
        if (i3 == 0 || i4 == 0) {
            i2 = 0;
        } else {
            b[0] = objArr[0];
        }
        if (z2 && z3) {
            if (z) {
                i2 = i4 + 1;
                b[0] = objArr[i4];
            } else {
                i2 = i3 + 1;
                b[i3] = objArr[i3];
            }
        }
        for (int i6 = i2; i6 < objArr.length; i6++) {
            b[(i6 - i2) + i5] = objArr[i6];
        }
        return this.f62610r.m7244a(b);
    }
}
