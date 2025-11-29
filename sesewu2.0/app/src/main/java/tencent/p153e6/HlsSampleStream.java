package tencent.p153e6;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Objects;
import tencent.p153e6.HlsSampleStreamWrapper;
import tencent.p679v4.Format;
import tencent.p679v4.FormatHolder;
import tencent.p681v6.C5817h0;
import tencent.p774y6.C6958m0;
import tencent.p803z4.DecoderInputBuffer;
import tencent.p804z5.SampleStream;
import tencent.p804z5.TrackGroupArray;

/* renamed from: tencent.e6.p */
/* loaded from: classes.dex */
public final class HlsSampleStream implements SampleStream {

    /* renamed from: a */
    public final int f8352a;

    /* renamed from: b */
    public final HlsSampleStreamWrapper f8353b;

    /* renamed from: c */
    public int f8354c = -1;

    public HlsSampleStream(HlsSampleStreamWrapper qVar, int i) {
        this.f8353b = qVar;
        this.f8352a = i;
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: a */
    public void mo234a() {
        int i = this.f8354c;
        if (i == -2) {
            HlsSampleStreamWrapper qVar = this.f8353b;
            qVar.m8909v();
            TrackGroupArray r0Var = qVar.f8363R;
            throw new SampleQueueMappingException(r0Var.f27211b[this.f8352a].f27206b[0].f22205l);
        } else if (i == -1) {
            this.f8353b.m8914E();
        } else if (i != -3) {
            HlsSampleStreamWrapper qVar2 = this.f8353b;
            qVar2.m8914E();
            qVar2.f8399u[i].m277y();
        }
    }

    /* renamed from: b */
    public void m8920b() {
        C5817h0.m2460f(this.f8354c == -1);
        HlsSampleStreamWrapper qVar = this.f8353b;
        int i = this.f8352a;
        qVar.m8909v();
        Objects.requireNonNull(qVar.f8365T);
        int i2 = qVar.f8365T[i];
        i2 = -2;
        if (i2 != -1) {
            boolean[] zArr = qVar.f8368W;
            if (!zArr[i2]) {
                zArr[i2] = true;
            }
        } else if (qVar.f8364S.contains(qVar.f8363R.f27211b[i])) {
            i2 = -3;
        }
        this.f8354c = i2;
    }

    /* renamed from: c */
    public final boolean m8919c() {
        int i = this.f8354c;
        return (i == -1 || i == -3 || i == -2) ? false : true;
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: g */
    public boolean mo233g() {
        if (this.f8354c != -3) {
            if (!m8919c()) {
                return false;
            }
            HlsSampleStreamWrapper qVar = this.f8353b;
            if (!(!qVar.m8916C() && qVar.f8399u[this.f8354c].m279w(qVar.f8377c0))) {
                return false;
            }
        }
        return true;
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: i */
    public int mo232i(FormatHolder z0Var, DecoderInputBuffer fVar, int i) {
        Format y0Var;
        if (this.f8354c == -3) {
            fVar.m381h(4);
            return -4;
        } else if (!m8919c()) {
            return -3;
        } else {
            HlsSampleStreamWrapper qVar = this.f8353b;
            int i2 = this.f8354c;
            if (qVar.m8916C()) {
                return -3;
            }
            int i3 = 0;
            if (!qVar.f8391m.isEmpty()) {
                int i4 = 0;
                while (true) {
                    boolean z = true;
                    if (i4 >= qVar.f8391m.size() - 1) {
                        break;
                    }
                    int i5 = qVar.f8391m.get(i4).f8314k;
                    int length = qVar.f8399u.length;
                    int i6 = 0;
                    while (true) {
                        if (i6 < length) {
                            if (qVar.f8368W[i6] && qVar.f8399u[i6].m308A() == i5) {
                                z = false;
                                break;
                            }
                            i6++;
                        } else {
                            break;
                        }
                    }
                    if (!z) {
                        break;
                    }
                    i4++;
                }
                C6958m0.m638O(qVar.f8391m, 0, i4);
                HlsMediaChunk mVar = qVar.f8391m.get(0);
                Format y0Var2 = mVar.f5887d;
                if (!y0Var2.equals(qVar.f8361P)) {
                    qVar.f8388j.m355b(qVar.f8372a, y0Var2, mVar.f5888e, mVar.f5889f, mVar.f5890g);
                }
                qVar.f8361P = y0Var2;
            }
            if (!qVar.f8391m.isEmpty() && !qVar.f8391m.get(0).f8313K) {
                return -3;
            }
            int C = qVar.f8399u[i2].m306C(z0Var, fVar, i, qVar.f8377c0);
            if (C == -5) {
                Format y0Var3 = z0Var.f22260b;
                Objects.requireNonNull(y0Var3);
                if (i2 == qVar.f8356A) {
                    int A = qVar.f8399u[i2].m308A();
                    while (i3 < qVar.f8391m.size() && qVar.f8391m.get(i3).f8314k != A) {
                        i3++;
                    }
                    if (i3 < qVar.f8391m.size()) {
                        y0Var = qVar.f8391m.get(i3).f5887d;
                    } else {
                        y0Var = qVar.f8360O;
                        Objects.requireNonNull(y0Var);
                    }
                    y0Var3 = y0Var3.m2580e(y0Var);
                }
                z0Var.f22260b = y0Var3;
            }
            return C;
        }
    }

    @Override // tencent.p804z5.SampleStream
    /* renamed from: q */
    public int mo231q(long j) {
        if (!m8919c()) {
            return 0;
        }
        HlsSampleStreamWrapper qVar = this.f8353b;
        int i = this.f8354c;
        if (qVar.m8916C()) {
            return 0;
        }
        HlsSampleStreamWrapper.C1721d dVar = qVar.f8399u[i];
        int s = dVar.m283s(j, qVar.f8377c0);
        ArrayList<HlsMediaChunk> arrayList = qVar.f8391m;
        Object obj = null;
        if (!(arrayList instanceof Collection)) {
            Iterator<T> it = arrayList.iterator();
            if (it.hasNext()) {
                do {
                    obj = it.next();
                } while (it.hasNext());
            }
        } else if (!arrayList.isEmpty()) {
            obj = arrayList.get(arrayList.size() - 1);
        }
        HlsMediaChunk mVar = (HlsMediaChunk) obj;
        if (mVar != null && !mVar.f8313K) {
            s = Math.min(s, mVar.m8926g(i) - dVar.m285q());
        }
        dVar.m300I(s);
        return s;
    }
}
