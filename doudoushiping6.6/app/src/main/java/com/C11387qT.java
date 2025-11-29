package com;

import arm.cm;
import arm.rl;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* compiled from: ۖۖۖۖۢۢۖۖۖۢۖۖۖۢۢۖۖۖۖۖۢۢۢۖۢۢۢۖۖۢ */
/* renamed from: com.qT */
/* loaded from: classes6.dex */
public class C11387qT extends AbstractRunnableC2415ai implements AbstractC3490be {

    /* renamed from: b */
    public final C3491bf f38968b;

    /* renamed from: c */
    public final /* synthetic */ C11388qU f38969c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C11387qT(C11388qU qUVar, C3491bf bfVar) {
        super("OkHttp %s", qUVar.f38974d);
        this.f38969c = qUVar;
        this.f38968b = bfVar;
    }

    @Override // com.AbstractRunnableC2415ai
    /* renamed from: a */
    public void mo31154a() {
        Throwable th;
        EnumC8090mG mGVar;
        C11388qU qUVar;
        EnumC8090mG mGVar2 = EnumC8090mG.INTERNAL_ERROR;
        try {
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            try {
                this.f38968b.m60322a(this);
                while (this.f38968b.m60320a(false, (AbstractC3490be) this)) {
                }
                mGVar = EnumC8090mG.NO_ERROR;
            } catch (IOException unused) {
            }
            try {
                mGVar2 = EnumC8090mG.CANCEL;
                qUVar = this.f38969c;
            } catch (IOException unused2) {
                mGVar = EnumC8090mG.PROTOCOL_ERROR;
                mGVar2 = EnumC8090mG.PROTOCOL_ERROR;
                qUVar = this.f38969c;
                qUVar.m33695a(mGVar, mGVar2);
                C8600oh.m42080a(this.f38968b);
            }
        } catch (IOException unused3) {
        } catch (Throwable th3) {
            th = th3;
            mGVar = mGVar2;
            try {
                this.f38969c.m33695a(mGVar, mGVar2);
            } catch (IOException unused4) {
            }
            C8600oh.m42080a(this.f38968b);
            throw th;
        }
        qUVar.m33695a(mGVar, mGVar2);
        C8600oh.m42080a(this.f38968b);
    }

    /* renamed from: a */
    public void m33705a(int i, EnumC8090mG mGVar, C3492bg bgVar) {
        C3994co[] coVarArr;
        bgVar.size();
        synchronized (this.f38969c) {
            coVarArr = (C3994co[]) this.f38969c.f38973c.values().toArray(new C3994co[this.f38969c.f38973c.size()]);
            this.f38969c.f38977g = true;
        }
        for (C3994co coVar : coVarArr) {
            if (coVar.f11684c > i && coVar.m57163d()) {
                coVar.m57164c(EnumC8090mG.REFUSED_STREAM);
                this.f38969c.m33691d(coVar.f11684c);
            }
        }
    }

    /* renamed from: a */
    public void m33704a(boolean z, int i, int i2, List<rl> list) {
        if (this.f38969c.m33693b(i)) {
            C11388qU qUVar = this.f38969c;
            qUVar.f38978h.execute(new C11481sH(qUVar, "OkHttp %s Push Headers[%s]", new Object[]{qUVar.f38974d, Integer.valueOf(i)}, i, list, z));
            return;
        }
        synchronized (this.f38969c) {
            if (!this.f38969c.f38977g) {
                C3994co a = this.f38969c.m33702a(i);
                if (a != null) {
                    a.m57168a(list);
                    if (z) {
                        a.m57161f();
                    }
                } else if (i > this.f38969c.f38975e) {
                    if (i % 2 != this.f38969c.f38976f % 2) {
                        cm coVar = new C3994co(i, this.f38969c, false, z, list);
                        this.f38969c.f38975e = i;
                        this.f38969c.f38973c.put(Integer.valueOf(i), coVar);
                        C11388qU.f38970t.execute(new C11385qR(this, "OkHttp %s stream %d", new Object[]{this.f38969c.f38974d, Integer.valueOf(i)}, coVar));
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m33703a(boolean z, C5198gc gcVar) {
        int i;
        C3994co[] coVarArr;
        long j;
        synchronized (this.f38969c) {
            int a = this.f38969c.f38984n.m52361a();
            if (z) {
                C5198gc gcVar2 = this.f38969c.f38984n;
                gcVar2.f15456a = 0;
                Arrays.fill(gcVar2.f15457b, 0);
            }
            C5198gc gcVar3 = this.f38969c.f38984n;
            coVarArr = null;
            if (gcVar3 != null) {
                int i2 = 0;
                while (true) {
                    boolean z2 = true;
                    if (i2 >= 10) {
                        break;
                    }
                    if (((1 << i2) & gcVar.f15456a) == 0) {
                        z2 = false;
                    }
                    if (z2) {
                        gcVar3.m52360a(i2, gcVar.f15457b[i2]);
                    }
                    i2++;
                }
                C11388qU.f38970t.execute(new C2607aj(this, "OkHttp %s ACK Settings", new Object[]{this.f38969c.f38974d}, gcVar));
                int a2 = this.f38969c.f38984n.m52361a();
                if (a2 == -1 || a2 == a) {
                    j = 0;
                } else {
                    j = a2 - a;
                    if (!this.f38969c.f38985o) {
                        C11388qU qUVar = this.f38969c;
                        qUVar.f38982l += j;
                        if (j > 0) {
                            qUVar.notifyAll();
                        }
                        this.f38969c.f38985o = true;
                    }
                    if (!this.f38969c.f38973c.isEmpty()) {
                        coVarArr = (C3994co[]) this.f38969c.f38973c.values().toArray(new C3994co[this.f38969c.f38973c.size()]);
                    }
                }
                C11388qU.f38970t.execute(new C11386qS(this, "OkHttp %s settings", this.f38969c.f38974d));
            } else {
                throw null;
            }
        }
        if (!(coVarArr == null || j == 0)) {
            for (C3994co coVar : coVarArr) {
                synchronized (coVar) {
                    coVar.f11683b += j;
                    if (j > 0) {
                        coVar.notifyAll();
                    }
                }
            }
        }
    }

    /* renamed from: a */
    public void m33706a(int i, long j) {
        C11388qU qUVar = this.f38969c;
        if (i == 0) {
            synchronized (qUVar) {
                this.f38969c.f38982l += j;
                this.f38969c.notifyAll();
            }
            return;
        }
        C3994co a = qUVar.m33702a(i);
        if (a != null) {
            synchronized (a) {
                a.f11683b += j;
                if (j > 0) {
                    a.notifyAll();
                }
            }
        }
    }
}
