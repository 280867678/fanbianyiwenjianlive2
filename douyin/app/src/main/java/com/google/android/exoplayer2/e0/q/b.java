package com.google.android.exoplayer2.e0.q;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.e0.f;
import com.google.android.exoplayer2.e0.m;
import com.google.android.exoplayer2.e0.n;
import com.google.android.exoplayer2.e0.q.h;
import com.google.android.exoplayer2.extractor.ts.p;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.i;
import com.google.android.exoplayer2.util.q;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.ByteCompanionObject;

/* compiled from: FlacReader.java */
/* loaded from: classes.dex */
final class b extends h {
    private static final byte t = -1;
    private static final byte u = 3;
    private static final int v = 4;
    private i r;
    private a s;

    private int b(q qVar) {
        int i;
        int i2;
        int i3 = (qVar.f5683a[2] & 255) >> 4;
        switch (i3) {
            case 1:
                return p.u;
            case 2:
            case 3:
            case 4:
            case 5:
                i = 576;
                i2 = i3 - 2;
                break;
            case 6:
            case 7:
                qVar.f(4);
                qVar.E();
                int x = i3 == 6 ? qVar.x() : qVar.D();
                qVar.e(0);
                return x + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i = 256;
                i2 = i3 - 8;
                break;
            default:
                return -1;
        }
        return i << i2;
    }

    public static boolean c(q qVar) {
        return qVar.a() >= 5 && qVar.x() == 127 && qVar.z() == 1179402563;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.e0.q.h
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.r = null;
            this.s = null;
        }
    }

    private static boolean a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.exoplayer2.e0.q.h
    protected long a(q qVar) {
        if (!a(qVar.f5683a)) {
            return -1L;
        }
        return b(qVar);
    }

    /* compiled from: FlacReader.java */
    /* loaded from: classes.dex */
    private class a implements f, m {
        private static final int i = 1;
        private static final int j = 18;

        /* renamed from: d  reason: collision with root package name */
        private long[] f4654d;
        private long[] e;
        private long f = -1;
        private long g = -1;

        public a() {
        }

        public void a(q qVar) {
            qVar.f(1);
            int A = qVar.A() / 18;
            this.f4654d = new long[A];
            this.e = new long[A];
            for (int i2 = 0; i2 < A; i2++) {
                this.f4654d[i2] = qVar.t();
                this.e[i2] = qVar.t();
                qVar.f(2);
            }
        }

        @Override // com.google.android.exoplayer2.e0.m
        public boolean a() {
            return true;
        }

        @Override // com.google.android.exoplayer2.e0.m
        public m.a b(long j2) {
            int b2 = b0.b(this.f4654d, b.this.b(j2), true, true);
            long a2 = b.this.a(this.f4654d[b2]);
            n nVar = new n(a2, this.f + this.e[b2]);
            if (a2 < j2) {
                long[] jArr = this.f4654d;
                if (b2 != jArr.length - 1) {
                    int i2 = b2 + 1;
                    return new m.a(nVar, new n(b.this.a(jArr[i2]), this.f + this.e[i2]));
                }
            }
            return new m.a(nVar);
        }

        @Override // com.google.android.exoplayer2.e0.q.f
        public long c(long j2) {
            long b2 = b.this.b(j2);
            this.g = this.f4654d[b0.b(this.f4654d, b2, true, true)];
            return b2;
        }

        @Override // com.google.android.exoplayer2.e0.q.f
        public m c() {
            return this;
        }

        public void d(long j2) {
            this.f = j2;
        }

        @Override // com.google.android.exoplayer2.e0.q.f
        public long a(f fVar) throws IOException, InterruptedException {
            long j2 = this.g;
            if (j2 < 0) {
                return -1L;
            }
            long j3 = -(j2 + 2);
            this.g = -1L;
            return j3;
        }

        @Override // com.google.android.exoplayer2.e0.m
        public long b() {
            return b.this.r.b();
        }
    }

    @Override // com.google.android.exoplayer2.e0.q.h
    protected boolean a(q qVar, long j, h.b bVar) throws IOException, InterruptedException {
        byte[] bArr = qVar.f5683a;
        if (this.r == null) {
            this.r = new i(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, qVar.d());
            copyOfRange[4] = ByteCompanionObject.MIN_VALUE;
            List singletonList = Collections.singletonList(copyOfRange);
            int a2 = this.r.a();
            i iVar = this.r;
            bVar.f4668a = Format.a(null, com.google.android.exoplayer2.util.n.K, null, -1, a2, iVar.f, iVar.e, singletonList, null, 0, null);
            return true;
        } else if ((bArr[0] & ByteCompanionObject.MAX_VALUE) == 3) {
            this.s = new a();
            this.s.a(qVar);
            return true;
        } else if (!a(bArr)) {
            return true;
        } else {
            a aVar = this.s;
            if (aVar != null) {
                aVar.d(j);
                bVar.f4669b = this.s;
            }
            return false;
        }
    }
}
