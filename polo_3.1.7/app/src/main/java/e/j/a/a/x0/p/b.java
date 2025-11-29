package e.j.a.a.x0.p;

import android.support.annotation.Nullable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import e.j.a.a.c;
import e.j.a.a.j0.e;
import e.j.a.a.o;
import e.j.a.a.w0.i0;
import e.j.a.a.w0.v;
import java.nio.ByteBuffer;

/* compiled from: CameraMotionRenderer.java */
/* loaded from: classes.dex */
public class b extends c {
    public final o k = new o();
    public final e l = new e(1);
    public final v m = new v();
    public long n;
    @Nullable
    public a o;
    public long p;

    public b() {
        super(5);
    }

    @Override // e.j.a.a.b0
    public int a(Format format) {
        return "application/x-camera-motion".equals(format.f2379h) ? 4 : 0;
    }

    @Override // e.j.a.a.a0
    public boolean isReady() {
        return true;
    }

    @Override // e.j.a.a.c
    public void q() {
        t();
    }

    public final void t() {
        this.p = 0L;
        a aVar = this.o;
        if (aVar != null) {
            aVar.a();
        }
    }

    @Override // e.j.a.a.c, e.j.a.a.y.b
    public void a(int i2, @Nullable Object obj) throws ExoPlaybackException {
        if (i2 == 7) {
            this.o = (a) obj;
        } else {
            super.a(i2, obj);
        }
    }

    @Override // e.j.a.a.c
    public void a(Format[] formatArr, long j) throws ExoPlaybackException {
        this.n = j;
    }

    @Override // e.j.a.a.c
    public void a(long j, boolean z) throws ExoPlaybackException {
        t();
    }

    @Override // e.j.a.a.a0
    public void a(long j, long j2) throws ExoPlaybackException {
        float[] a2;
        while (!e() && this.p < 100000 + j) {
            this.l.b();
            if (a(this.k, this.l, false) == -4 && !this.l.d()) {
                this.l.f();
                e eVar = this.l;
                this.p = eVar.f9097e;
                if (!(this.o == null || (a2 = a(eVar.f9096d)) == null)) {
                    a aVar = this.o;
                    i0.a(aVar);
                    aVar.a(this.p - this.n, a2);
                }
            } else {
                return;
            }
        }
    }

    @Override // e.j.a.a.a0
    public boolean a() {
        return e();
    }

    @Nullable
    public final float[] a(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() != 16) {
            return null;
        }
        this.m.a(byteBuffer.array(), byteBuffer.limit());
        this.m.e(byteBuffer.arrayOffset() + 4);
        float[] fArr = new float[3];
        for (int i2 = 0; i2 < 3; i2++) {
            fArr[i2] = Float.intBitsToFloat(this.m.l());
        }
        return fArr;
    }
}
