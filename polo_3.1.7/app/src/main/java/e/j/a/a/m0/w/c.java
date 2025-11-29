package e.j.a.a.m0.w;

import com.alibaba.fastjson.asm.Opcodes;
import com.flurry.android.Constants;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import e.j.a.a.m0.h;
import e.j.a.a.m0.o;
import e.j.a.a.m0.p;
import e.j.a.a.m0.w.i;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.m;
import e.j.a.a.w0.v;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: FlacReader.java */
/* loaded from: classes.dex */
public final class c extends i {
    public m n;
    public a o;

    public static boolean c(v vVar) {
        return vVar.a() >= 5 && vVar.u() == 127 && vVar.w() == 1179402563;
    }

    public final int b(v vVar) {
        int i2;
        int i3;
        int i4 = (vVar.f10906a[2] & Constants.UNKNOWN) >> 4;
        switch (i4) {
            case 1:
                return Opcodes.CHECKCAST;
            case 2:
            case 3:
            case 4:
            case 5:
                i2 = 576;
                i3 = i4 - 2;
                break;
            case 6:
            case 7:
                vVar.f(4);
                vVar.B();
                int u = i4 == 6 ? vVar.u() : vVar.A();
                vVar.e(0);
                return u + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i2 = 256;
                i3 = i4 - 8;
                break;
            default:
                return -1;
        }
        return i2 << i3;
    }

    @Override // e.j.a.a.m0.w.i
    public void a(boolean z) {
        super.a(z);
        if (z) {
            this.n = null;
            this.o = null;
        }
    }

    /* compiled from: FlacReader.java */
    /* loaded from: classes.dex */
    public class a implements g, o {

        /* renamed from: a  reason: collision with root package name */
        public long[] f9485a;

        /* renamed from: b  reason: collision with root package name */
        public long[] f9486b;

        /* renamed from: c  reason: collision with root package name */
        public long f9487c = -1;

        /* renamed from: d  reason: collision with root package name */
        public long f9488d = -1;

        public a() {
        }

        public void a(v vVar) {
            vVar.f(1);
            int x = vVar.x() / 18;
            this.f9485a = new long[x];
            this.f9486b = new long[x];
            for (int i2 = 0; i2 < x; i2++) {
                this.f9485a[i2] = vVar.q();
                this.f9486b[i2] = vVar.q();
                vVar.f(2);
            }
        }

        @Override // e.j.a.a.m0.o
        public o.a b(long j) {
            int b2 = i0.b(this.f9485a, c.this.b(j), true, true);
            long a2 = c.this.a(this.f9485a[b2]);
            p pVar = new p(a2, this.f9487c + this.f9486b[b2]);
            if (a2 < j) {
                long[] jArr = this.f9485a;
                if (b2 != jArr.length - 1) {
                    int i2 = b2 + 1;
                    return new o.a(pVar, new p(c.this.a(jArr[i2]), this.f9487c + this.f9486b[i2]));
                }
            }
            return new o.a(pVar);
        }

        @Override // e.j.a.a.m0.o
        public boolean b() {
            return true;
        }

        @Override // e.j.a.a.m0.w.g
        public long c(long j) {
            long b2 = c.this.b(j);
            this.f9488d = this.f9485a[i0.b(this.f9485a, b2, true, true)];
            return b2;
        }

        @Override // e.j.a.a.m0.w.g
        public o d() {
            return this;
        }

        public void d(long j) {
            this.f9487c = j;
        }

        @Override // e.j.a.a.m0.o
        public long c() {
            return c.this.n.b();
        }

        @Override // e.j.a.a.m0.w.g
        public long a(h hVar) throws IOException, InterruptedException {
            long j = this.f9488d;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f9488d = -1L;
            return j2;
        }
    }

    public static boolean a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // e.j.a.a.m0.w.i
    public long a(v vVar) {
        if (!a(vVar.f10906a)) {
            return -1L;
        }
        return b(vVar);
    }

    @Override // e.j.a.a.m0.w.i
    public boolean a(v vVar, long j, i.b bVar) throws IOException, InterruptedException {
        byte[] bArr = vVar.f10906a;
        if (this.n == null) {
            this.n = new m(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, vVar.d());
            copyOfRange[4] = Byte.MIN_VALUE;
            List singletonList = Collections.singletonList(copyOfRange);
            int a2 = this.n.a();
            m mVar = this.n;
            bVar.f9516a = Format.a((String) null, "audio/flac", (String) null, -1, a2, mVar.f10875b, mVar.f10874a, singletonList, (DrmInitData) null, 0, (String) null);
            return true;
        } else if ((bArr[0] & Byte.MAX_VALUE) == 3) {
            this.o = new a();
            this.o.a(vVar);
            return true;
        } else if (!a(bArr)) {
            return true;
        } else {
            a aVar = this.o;
            if (aVar != null) {
                aVar.d(j);
                bVar.f9517b = this.o;
            }
            return false;
        }
    }
}
