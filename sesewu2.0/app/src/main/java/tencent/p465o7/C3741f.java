package tencent.p465o7;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedMap;
import java.util.TreeMap;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;
import tencent.p583s1.outline;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.o7.f */
/* loaded from: classes.dex */
public final class C3741f implements Iterable, AbstractC3891p, AbstractC3831l {

    /* renamed from: a */
    public final SortedMap f15643a;

    /* renamed from: b */
    public final Map f15644b;

    public C3741f() {
        this.f15643a = new TreeMap();
        this.f15644b = new TreeMap();
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: b */
    public final Double mo5679b() {
        if (this.f15643a.size() == 1) {
            return m6246q(0).mo5679b();
        }
        if (this.f15643a.size() <= 0) {
            return Double.valueOf(0.0d);
        }
        return Double.valueOf(Double.NaN);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C3741f)) {
            return false;
        }
        C3741f fVar = (C3741f) obj;
        if (m6247p() != fVar.m6247p()) {
            return false;
        }
        if (this.f15643a.isEmpty()) {
            return fVar.f15643a.isEmpty();
        }
        for (int intValue = ((Integer) this.f15643a.firstKey()).intValue(); intValue <= ((Integer) this.f15643a.lastKey()).intValue(); intValue++) {
            if (!m6246q(intValue).equals(fVar.m6246q(intValue))) {
                return false;
            }
        }
        return true;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: f */
    public final AbstractC3891p mo5678f() {
        C3741f fVar = new C3741f();
        for (Map.Entry entry : this.f15643a.entrySet()) {
            if (entry.getValue() instanceof AbstractC3831l) {
                fVar.f15643a.put((Integer) entry.getKey(), (AbstractC3891p) entry.getValue());
            } else {
                fVar.f15643a.put((Integer) entry.getKey(), ((AbstractC3891p) entry.getValue()).mo5678f());
            }
        }
        return fVar;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: g */
    public final Boolean mo5677g() {
        return Boolean.TRUE;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: h */
    public final String mo5676h() {
        return m6245r(",");
    }

    public final int hashCode() {
        return this.f15643a.hashCode() * 31;
    }

    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: i */
    public final Iterator mo5675i() {
        return new C3711d(this.f15643a.keySet().iterator(), this.f15644b.keySet().iterator());
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new C3726e(this);
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: j */
    public final boolean mo5985j(String str) {
        return "length".equals(str) || this.f15644b.containsKey(str);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x019c A[PHI: r19 
      PHI: (r19v3 char) = (r19v0 char), (r19v0 char), (r19v4 char), (r19v0 char), (r19v5 char), (r19v6 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v7 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char), (r19v0 char) binds: [B:50:0x00e2, B:107:0x0198, B:108:0x019a, B:104:0x018d, B:105:0x018f, B:102:0x0186, B:100:0x0182, B:97:0x0179, B:94:0x0171, B:91:0x0169, B:88:0x0160, B:85:0x0156, B:82:0x014d, B:79:0x0145, B:76:0x013c, B:73:0x0131, B:70:0x0128, B:67:0x011e, B:68:0x0120, B:64:0x0114, B:61:0x010a, B:58:0x0100, B:55:0x00f4, B:52:0x00eb] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0250  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0265  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0373  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x03d2  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x044b  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x04d7  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x04f3  */
    /* JADX WARN: Removed duplicated region for block: B:246:0x052c  */
    /* JADX WARN: Removed duplicated region for block: B:247:0x0539  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x0546  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x057e  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x059c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x05d0  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:327:0x0753  */
    /* JADX WARN: Removed duplicated region for block: B:336:0x078b  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x07ec  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x0831  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x017e  */
    @Override // tencent.p465o7.AbstractC3891p
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final tencent.p465o7.AbstractC3891p mo5674l(java.lang.String r22, tencent.p465o7.C3806j4 r23, java.util.List r24) {
        /*
            Method dump skipped, instructions count: 2322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p465o7.C3741f.mo5674l(java.lang.String, tencent.o7.j4, java.util.List):tencent.o7.p");
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: m */
    public final AbstractC3891p mo5984m(String str) {
        AbstractC3891p pVar;
        if ("length".equals(str)) {
            return new C3786i(Double.valueOf(m6247p()));
        }
        return (!mo5985j(str) || (pVar = (AbstractC3891p) this.f15644b.get(str)) == null) ? AbstractC3891p.f15993G : pVar;
    }

    @Override // tencent.p465o7.AbstractC3831l
    /* renamed from: o */
    public final void mo5983o(String str, AbstractC3891p pVar) {
        if (pVar == null) {
            this.f15644b.remove(str);
        } else {
            this.f15644b.put(str, pVar);
        }
    }

    /* renamed from: p */
    public final int m6247p() {
        if (this.f15643a.isEmpty()) {
            return 0;
        }
        return ((Integer) this.f15643a.lastKey()).intValue() + 1;
    }

    /* renamed from: q */
    public final AbstractC3891p m6246q(int i) {
        AbstractC3891p pVar;
        if (i < m6247p()) {
            return (!m6240x(i) || (pVar = (AbstractC3891p) this.f15643a.get(Integer.valueOf(i))) == null) ? AbstractC3891p.f15993G : pVar;
        }
        throw new IndexOutOfBoundsException("Attempting to get element outside of current array");
    }

    /* renamed from: r */
    public final String m6245r(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.f15643a.isEmpty()) {
            for (int i = 0; i < m6247p(); i++) {
                AbstractC3891p q = m6246q(i);
                sb.append(str);
                if (!(q instanceof C3966u) && !(q instanceof C3861n)) {
                    sb.append(q.mo5676h());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    /* renamed from: s */
    public final Iterator m6244s() {
        return this.f15643a.keySet().iterator();
    }

    public final String toString() {
        return m6245r(",");
    }

    /* renamed from: u */
    public final List m6243u() {
        ArrayList arrayList = new ArrayList(m6247p());
        for (int i = 0; i < m6247p(); i++) {
            arrayList.add(m6246q(i));
        }
        return arrayList;
    }

    /* renamed from: v */
    public final void m6242v(int i) {
        int intValue = ((Integer) this.f15643a.lastKey()).intValue();
        if (i <= intValue && i >= 0) {
            this.f15643a.remove(Integer.valueOf(i));
            if (i == intValue) {
                SortedMap sortedMap = this.f15643a;
                int i2 = i - 1;
                Integer valueOf = Integer.valueOf(i2);
                if (!sortedMap.containsKey(valueOf) && i2 >= 0) {
                    this.f15643a.put(valueOf, AbstractC3891p.f15993G);
                    return;
                }
                return;
            }
            while (true) {
                i++;
                if (i <= ((Integer) this.f15643a.lastKey()).intValue()) {
                    SortedMap sortedMap2 = this.f15643a;
                    Integer valueOf2 = Integer.valueOf(i);
                    AbstractC3891p pVar = (AbstractC3891p) sortedMap2.get(valueOf2);
                    if (pVar != null) {
                        this.f15643a.put(Integer.valueOf(i - 1), pVar);
                        this.f15643a.remove(valueOf2);
                    }
                } else {
                    return;
                }
            }
        }
    }

    @RequiresNonNull({"elements"})
    /* renamed from: w */
    public final void m6241w(int i, AbstractC3891p pVar) {
        if (i > 32468) {
            throw new IllegalStateException("Array too large");
        } else if (i < 0) {
            throw new IndexOutOfBoundsException(outline.m3595w("Out of bounds index: ", i));
        } else if (pVar == null) {
            this.f15643a.remove(Integer.valueOf(i));
        } else {
            this.f15643a.put(Integer.valueOf(i), pVar);
        }
    }

    /* renamed from: x */
    public final boolean m6240x(int i) {
        if (i >= 0 && i <= ((Integer) this.f15643a.lastKey()).intValue()) {
            return this.f15643a.containsKey(Integer.valueOf(i));
        }
        throw new IndexOutOfBoundsException(outline.m3595w("Out of bounds index: ", i));
    }

    public C3741f(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                m6241w(i, (AbstractC3891p) list.get(i));
            }
        }
    }
}
