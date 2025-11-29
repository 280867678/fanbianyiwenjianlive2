package tencent.p736x;

import androidx.recyclerview.widget.RecyclerView;
import java.util.Arrays;
import java.util.Comparator;
import tencent.p583s1.outline;
import tencent.p736x.ArrayRow;

/* renamed from: tencent.x.f */
/* loaded from: classes.dex */
public class PriorityGoalRow extends ArrayRow {

    /* renamed from: f */
    public int f24050f = RecyclerView.AbstractC0155d0.FLAG_IGNORE;

    /* renamed from: g */
    public SolverVariable[] f24051g = new SolverVariable[RecyclerView.AbstractC0155d0.FLAG_IGNORE];

    /* renamed from: h */
    public SolverVariable[] f24052h = new SolverVariable[RecyclerView.AbstractC0155d0.FLAG_IGNORE];

    /* renamed from: i */
    public int f24053i = 0;

    /* renamed from: j */
    public C6322b f24054j = new C6322b(this);

    /* compiled from: PriorityGoalRow.java */
    /* renamed from: tencent.x.f$a */
    /* loaded from: classes.dex */
    public class C6321a implements Comparator<SolverVariable> {
        public C6321a(PriorityGoalRow fVar) {
        }

        @Override // java.util.Comparator
        public int compare(SolverVariable gVar, SolverVariable gVar2) {
            return gVar.f24058b - gVar2.f24058b;
        }
    }

    /* compiled from: PriorityGoalRow.java */
    /* renamed from: tencent.x.f$b */
    /* loaded from: classes.dex */
    public class C6322b implements Comparable {

        /* renamed from: a */
        public SolverVariable f24055a;

        public C6322b(PriorityGoalRow fVar) {
        }

        @Override // java.lang.Comparable
        public int compareTo(Object obj) {
            return this.f24055a.f24058b - ((SolverVariable) obj).f24058b;
        }

        public String toString() {
            String str = "[ ";
            if (this.f24055a != null) {
                for (int i = 0; i < 9; i++) {
                    StringBuilder T = outline.m3646T(str);
                    T.append(this.f24055a.f24064h[i]);
                    T.append(" ");
                    str = T.toString();
                }
            }
            StringBuilder V = outline.m3644V(str, "] ");
            V.append(this.f24055a);
            return V.toString();
        }
    }

    public PriorityGoalRow(C6317c cVar) {
        super(cVar);
    }

    @Override // tencent.p736x.ArrayRow, tencent.p736x.LinearSystem.AbstractC6318a
    /* renamed from: a */
    public void mo1669a(SolverVariable gVar) {
        this.f24054j.f24055a = gVar;
        Arrays.fill(gVar.f24064h, 0.0f);
        gVar.f24064h[gVar.f24060d] = 1.0f;
        m1666m(gVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0053, code lost:
        if (r8 < r7) goto L26;
     */
    @Override // tencent.p736x.ArrayRow, tencent.p736x.LinearSystem.AbstractC6318a
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public tencent.p736x.SolverVariable mo1668b(tencent.p736x.LinearSystem r11, boolean[] r12) {
        /*
            r10 = this;
            r11 = 0
            r0 = -1
            r1 = r11
            r2 = r0
        L4:
            int r3 = r10.f24053i
            if (r1 >= r3) goto L5d
            tencent.x.g[] r3 = r10.f24051g
            r4 = r3[r1]
            int r5 = r4.f24058b
            boolean r5 = r12[r5]
            if (r5 == 0) goto L13
            goto L5a
        L13:
            tencent.x.f$b r5 = r10.f24054j
            r5.f24055a = r4
            r4 = 8
            r6 = 1
            if (r2 != r0) goto L39
            java.util.Objects.requireNonNull(r5)
        L1f:
            if (r4 < 0) goto L35
            tencent.x.g r3 = r5.f24055a
            float[] r3 = r3.f24064h
            r3 = r3[r4]
            r7 = 0
            int r8 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r8 <= 0) goto L2d
            goto L35
        L2d:
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 >= 0) goto L32
            goto L36
        L32:
            int r4 = r4 + (-1)
            goto L1f
        L35:
            r6 = r11
        L36:
            if (r6 == 0) goto L5a
            goto L59
        L39:
            r3 = r3[r2]
            java.util.Objects.requireNonNull(r5)
        L3e:
            if (r4 < 0) goto L56
            float[] r7 = r3.f24064h
            r7 = r7[r4]
            tencent.x.g r8 = r5.f24055a
            float[] r8 = r8.f24064h
            r8 = r8[r4]
            int r9 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r9 != 0) goto L51
            int r4 = r4 + (-1)
            goto L3e
        L51:
            int r3 = (r8 > r7 ? 1 : (r8 == r7 ? 0 : -1))
            if (r3 >= 0) goto L56
            goto L57
        L56:
            r6 = r11
        L57:
            if (r6 == 0) goto L5a
        L59:
            r2 = r1
        L5a:
            int r1 = r1 + 1
            goto L4
        L5d:
            if (r2 != r0) goto L61
            r11 = 0
            return r11
        L61:
            tencent.x.g[] r11 = r10.f24051g
            r11 = r11[r2]
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p736x.PriorityGoalRow.mo1668b(tencent.x.d, boolean[]):tencent.x.g");
    }

    @Override // tencent.p736x.ArrayRow, tencent.p736x.LinearSystem.AbstractC6318a
    public void clear() {
        this.f24053i = 0;
        this.f24022b = 0.0f;
    }

    @Override // tencent.p736x.ArrayRow
    /* renamed from: l */
    public void mo1667l(ArrayRow bVar, boolean z) {
        SolverVariable gVar = bVar.f24021a;
        if (gVar != null) {
            ArrayRow.AbstractC6316a aVar = bVar.f24024d;
            int e = aVar.mo1655e();
            for (int i = 0; i < e; i++) {
                SolverVariable i2 = aVar.mo1651i(i);
                float a = aVar.mo1659a(i);
                C6322b bVar2 = this.f24054j;
                bVar2.f24055a = i2;
                boolean z2 = true;
                if (i2.f24057a) {
                    for (int i3 = 0; i3 < 9; i3++) {
                        float[] fArr = bVar2.f24055a.f24064h;
                        fArr[i3] = (gVar.f24064h[i3] * a) + fArr[i3];
                        if (Math.abs(fArr[i3]) < 1.0E-4f) {
                            bVar2.f24055a.f24064h[i3] = 0.0f;
                        } else {
                            z2 = false;
                        }
                    }
                    if (z2) {
                        PriorityGoalRow.this.m1665n(bVar2.f24055a);
                    }
                    z2 = false;
                } else {
                    for (int i4 = 0; i4 < 9; i4++) {
                        float f = gVar.f24064h[i4];
                        if (f != 0.0f) {
                            float f2 = f * a;
                            if (Math.abs(f2) < 1.0E-4f) {
                                f2 = 0.0f;
                            }
                            bVar2.f24055a.f24064h[i4] = f2;
                        } else {
                            bVar2.f24055a.f24064h[i4] = 0.0f;
                        }
                    }
                }
                if (z2) {
                    m1666m(i2);
                }
                this.f24022b = (bVar.f24022b * a) + this.f24022b;
            }
            m1665n(gVar);
        }
    }

    /* renamed from: m */
    public final void m1666m(SolverVariable gVar) {
        int i;
        int i2 = this.f24053i + 1;
        SolverVariable[] gVarArr = this.f24051g;
        if (i2 > gVarArr.length) {
            SolverVariable[] gVarArr2 = (SolverVariable[]) Arrays.copyOf(gVarArr, gVarArr.length * 2);
            this.f24051g = gVarArr2;
            this.f24052h = (SolverVariable[]) Arrays.copyOf(gVarArr2, gVarArr2.length * 2);
        }
        SolverVariable[] gVarArr3 = this.f24051g;
        int i3 = this.f24053i;
        gVarArr3[i3] = gVar;
        int i4 = i3 + 1;
        this.f24053i = i4;
        if (i4 > 1 && gVarArr3[i4 - 1].f24058b > gVar.f24058b) {
            int i5 = 0;
            while (true) {
                i = this.f24053i;
                if (i5 >= i) {
                    break;
                }
                this.f24052h[i5] = this.f24051g[i5];
                i5++;
            }
            Arrays.sort(this.f24052h, 0, i, new C6321a(this));
            for (int i6 = 0; i6 < this.f24053i; i6++) {
                this.f24051g[i6] = this.f24052h[i6];
            }
        }
        gVar.f24057a = true;
        gVar.m1664a(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r5.f24053i = r2 - 1;
        r6.f24057a = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0022, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000c, code lost:
        r2 = r5.f24053i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r1 >= (r2 - 1)) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r2 = r5.f24051g;
        r3 = r1 + 1;
        r2[r1] = r2[r3];
        r1 = r3;
     */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1665n(tencent.p736x.SolverVariable r6) {
        /*
            r5 = this;
            r0 = 0
            r1 = r0
        L2:
            int r2 = r5.f24053i
            if (r1 >= r2) goto L26
            tencent.x.g[] r2 = r5.f24051g
            r2 = r2[r1]
            if (r2 != r6) goto L23
        Lc:
            int r2 = r5.f24053i
            int r3 = r2 + (-1)
            if (r1 >= r3) goto L1c
            tencent.x.g[] r2 = r5.f24051g
            int r3 = r1 + 1
            r4 = r2[r3]
            r2[r1] = r4
            r1 = r3
            goto Lc
        L1c:
            int r2 = r2 + (-1)
            r5.f24053i = r2
            r6.f24057a = r0
            return
        L23:
            int r1 = r1 + 1
            goto L2
        L26:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p736x.PriorityGoalRow.m1665n(tencent.x.g):void");
    }

    @Override // tencent.p736x.ArrayRow
    public String toString() {
        StringBuilder V = outline.m3644V("", " goal -> (");
        V.append(this.f24022b);
        V.append(") : ");
        String sb = V.toString();
        for (int i = 0; i < this.f24053i; i++) {
            this.f24054j.f24055a = this.f24051g[i];
            StringBuilder T = outline.m3646T(sb);
            T.append(this.f24054j);
            T.append(" ");
            sb = T.toString();
        }
        return sb;
    }
}
