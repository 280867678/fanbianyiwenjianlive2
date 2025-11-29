package a.d.a;

import java.util.Arrays;

/* compiled from: SolverVariable.java */
/* loaded from: classes.dex */
public class h {
    public static int k = 1;

    /* renamed from: a  reason: collision with root package name */
    public String f801a;
    public float e;
    public a g;

    /* renamed from: b  reason: collision with root package name */
    public int f802b = -1;
    public int c = -1;
    public int d = 0;
    public float[] f = new float[7];
    public b[] h = new b[8];
    public int i = 0;
    public int j = 0;

    /* compiled from: SolverVariable.java */
    /* loaded from: classes.dex */
    public enum a {
        UNRESTRICTED,
        CONSTANT,
        SLACK,
        ERROR,
        UNKNOWN
    }

    public h(a aVar) {
        this.g = aVar;
    }

    public final void a(b bVar) {
        int i = 0;
        while (true) {
            int i2 = this.i;
            if (i < i2) {
                if (this.h[i] == bVar) {
                    return;
                }
                i++;
            } else {
                b[] bVarArr = this.h;
                if (i2 >= bVarArr.length) {
                    this.h = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.h;
                int i3 = this.i;
                bVarArr2[i3] = bVar;
                this.i = i3 + 1;
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r5.i--;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0025, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0010, code lost:
        if (r1 >= ((r0 - r2) - 1)) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0012, code lost:
        r6 = r5.h;
        r3 = r2 + r1;
        r6[r3] = r6[r3 + 1];
        r1 = r1 + 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(b bVar) {
        int i = this.i;
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            if (this.h[i3] == bVar) {
                break;
            }
            i3++;
        }
    }

    public final void c(b bVar) {
        int i = this.i;
        for (int i2 = 0; i2 < i; i2++) {
            b[] bVarArr = this.h;
            a.d.a.a aVar = bVarArr[i2].d;
            b bVar2 = bVarArr[i2];
            int i3 = aVar.i;
            while (true) {
                for (int i4 = 0; i3 != -1 && i4 < aVar.f791a; i4++) {
                    int i5 = aVar.f[i3];
                    h hVar = bVar.f793a;
                    if (i5 == hVar.f802b) {
                        float f = aVar.h[i3];
                        aVar.a(hVar, false);
                        a.d.a.a aVar2 = bVar.d;
                        int i6 = aVar2.i;
                        for (int i7 = 0; i6 != -1 && i7 < aVar2.f791a; i7++) {
                            aVar.a(aVar.c.c[aVar2.f[i6]], aVar2.h[i6] * f, false);
                            i6 = aVar2.g[i6];
                        }
                        bVar2.f794b = (bVar.f794b * f) + bVar2.f794b;
                        i3 = aVar.i;
                    } else {
                        i3 = aVar.g[i3];
                    }
                }
            }
        }
        this.i = 0;
    }

    public String toString() {
        StringBuilder a2 = b.a.a.a.a.a("");
        a2.append(this.f801a);
        return a2.toString();
    }

    public void a() {
        this.f801a = null;
        this.g = a.UNKNOWN;
        this.d = 0;
        this.f802b = -1;
        this.c = -1;
        this.e = 0.0f;
        this.i = 0;
        this.j = 0;
    }
}
