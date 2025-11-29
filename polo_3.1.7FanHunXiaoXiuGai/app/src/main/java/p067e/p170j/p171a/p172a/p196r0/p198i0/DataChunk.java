package p067e.p170j.p171a.p172a.p196r0.p198i0;

import com.google.android.exoplayer2.Format;
import java.io.IOException;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p217v0.AbstractC4625j;
import p067e.p170j.p171a.p172a.p217v0.DataSpec;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;

/* renamed from: e.j.a.a.r0.i0.j */
/* loaded from: classes.dex */
public abstract class DataChunk extends Chunk {

    /* renamed from: i */
    public byte[] f15040i;

    /* renamed from: j */
    public volatile boolean f15041j;

    public DataChunk(AbstractC4625j jVar, DataSpec lVar, int i, Format format, int i2, Object obj, byte[] bArr) {
        super(jVar, lVar, i, format, i2, obj, -9223372036854775807L, -9223372036854775807L);
        this.f15040i = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: a */
    public final void mo6411a() throws IOException, InterruptedException {
        try {
            this.f14987h.mo6398a(this.f14980a);
            int i = 0;
            int i2 = 0;
            while (i != -1 && !this.f15041j) {
                m7529a(i2);
                i = this.f14987h.read(this.f15040i, i2, 16384);
                if (i != -1) {
                    i2 += i;
                }
            }
            if (!this.f15041j) {
                mo7305a(this.f15040i, i2);
            }
        } finally {
            C4643i0.m6268a((AbstractC4625j) this.f14987h);
        }
    }

    /* renamed from: a */
    public abstract void mo7305a(byte[] bArr, int i) throws IOException;

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC1513e
    /* renamed from: b */
    public final void mo6410b() {
        this.f15041j = true;
    }

    /* renamed from: g */
    public byte[] m7528g() {
        return this.f15040i;
    }

    /* renamed from: a */
    public final void m7529a(int i) {
        byte[] bArr = this.f15040i;
        if (bArr == null) {
            this.f15040i = new byte[16384];
        } else if (bArr.length < i + 16384) {
            this.f15040i = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }
}
