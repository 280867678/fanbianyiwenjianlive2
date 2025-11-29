package defpackage;

import com.google.android.exoplayer2.util.a0;
import defpackage.sb;
import java.util.Arrays;

/* compiled from: ChunkIndex.java */
/* renamed from: gb  reason: default package */
/* loaded from: classes.dex */
public final class gb implements sb {
    public final int a;
    public final int[] b;
    public final long[] c;
    public final long[] d;
    public final long[] e;
    private final long f;

    public gb(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.b = iArr;
        this.c = jArr;
        this.d = jArr2;
        this.e = jArr3;
        this.a = iArr.length;
        int i = this.a;
        if (i > 0) {
            this.f = jArr2[i - 1] + jArr3[i - 1];
        } else {
            this.f = 0L;
        }
    }

    @Override // defpackage.sb
    public boolean a() {
        return true;
    }

    @Override // defpackage.sb
    public long b() {
        return this.f;
    }

    public int c(long j) {
        return a0.b(this.e, j, true, true);
    }

    public String toString() {
        return "ChunkIndex(length=" + this.a + ", sizes=" + Arrays.toString(this.b) + ", offsets=" + Arrays.toString(this.c) + ", timeUs=" + Arrays.toString(this.e) + ", durationsUs=" + Arrays.toString(this.d) + ")";
    }

    @Override // defpackage.sb
    public sb.a b(long j) {
        int c = c(j);
        tb tbVar = new tb(this.e[c], this.c[c]);
        if (tbVar.a >= j || c == this.a - 1) {
            return new sb.a(tbVar);
        }
        int i = c + 1;
        return new sb.a(tbVar, new tb(this.e[i], this.c[i]));
    }
}
