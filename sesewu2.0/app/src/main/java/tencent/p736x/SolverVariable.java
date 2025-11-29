package tencent.p736x;

import java.util.Arrays;
import tencent.p583s1.outline;

/* renamed from: tencent.x.g */
/* loaded from: classes.dex */
public class SolverVariable {

    /* renamed from: m */
    public static int f24056m = 1;

    /* renamed from: a */
    public boolean f24057a;

    /* renamed from: e */
    public float f24061e;

    /* renamed from: i */
    public EnumC6323a f24065i;

    /* renamed from: b */
    public int f24058b = -1;

    /* renamed from: c */
    public int f24059c = -1;

    /* renamed from: d */
    public int f24060d = 0;

    /* renamed from: f */
    public boolean f24062f = false;

    /* renamed from: g */
    public float[] f24063g = new float[9];

    /* renamed from: h */
    public float[] f24064h = new float[9];

    /* renamed from: j */
    public ArrayRow[] f24066j = new ArrayRow[16];

    /* renamed from: k */
    public int f24067k = 0;

    /* renamed from: l */
    public int f24068l = 0;

    /* compiled from: SolverVariable.java */
    /* renamed from: tencent.x.g$a */
    /* loaded from: classes.dex */
    public enum EnumC6323a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public SolverVariable(EnumC6323a aVar) {
        this.f24065i = aVar;
    }

    /* renamed from: a */
    public final void m1664a(ArrayRow bVar) {
        int i = 0;
        while (true) {
            int i2 = this.f24067k;
            if (i >= i2) {
                ArrayRow[] bVarArr = this.f24066j;
                if (i2 >= bVarArr.length) {
                    this.f24066j = (ArrayRow[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                ArrayRow[] bVarArr2 = this.f24066j;
                int i3 = this.f24067k;
                bVarArr2[i3] = bVar;
                this.f24067k = i3 + 1;
                return;
            } else if (this.f24066j[i] != bVar) {
                i++;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
        if (r1 >= (r0 - 1)) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x000f, code lost:
        r5 = r4.f24066j;
        r2 = r1 + 1;
        r5[r1] = r5[r2];
        r1 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
        r4.f24067k--;
     */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m1663b(tencent.p736x.ArrayRow r5) {
        /*
            r4 = this;
            int r0 = r4.f24067k
            r1 = 0
        L3:
            if (r1 >= r0) goto L23
            tencent.x.b[] r2 = r4.f24066j
            r2 = r2[r1]
            if (r2 != r5) goto L20
        Lb:
            int r5 = r0 + (-1)
            if (r1 >= r5) goto L19
            tencent.x.b[] r5 = r4.f24066j
            int r2 = r1 + 1
            r3 = r5[r2]
            r5[r1] = r3
            r1 = r2
            goto Lb
        L19:
            int r5 = r4.f24067k
            int r5 = r5 + (-1)
            r4.f24067k = r5
            return
        L20:
            int r1 = r1 + 1
            goto L3
        L23:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: tencent.p736x.SolverVariable.m1663b(tencent.x.b):void");
    }

    /* renamed from: c */
    public void m1662c() {
        this.f24065i = EnumC6323a.UNKNOWN;
        this.f24060d = 0;
        this.f24058b = -1;
        this.f24059c = -1;
        this.f24061e = 0.0f;
        this.f24062f = false;
        int i = this.f24067k;
        for (int i2 = 0; i2 < i; i2++) {
            this.f24066j[i2] = null;
        }
        this.f24067k = 0;
        this.f24068l = 0;
        this.f24057a = false;
        Arrays.fill(this.f24064h, 0.0f);
    }

    /* renamed from: d */
    public void m1661d(LinearSystem dVar, float f) {
        this.f24061e = f;
        this.f24062f = true;
        int i = this.f24067k;
        for (int i2 = 0; i2 < i; i2++) {
            this.f24066j[i2].m1692k(this, false);
        }
        this.f24067k = 0;
    }

    /* renamed from: e */
    public final void m1660e(ArrayRow bVar) {
        int i = this.f24067k;
        for (int i2 = 0; i2 < i; i2++) {
            this.f24066j[i2].mo1667l(bVar, false);
        }
        this.f24067k = 0;
    }

    public String toString() {
        StringBuilder T = outline.m3646T("");
        T.append(this.f24058b);
        return T.toString();
    }
}
