package e.j.a.a.r0.i0;

import com.google.android.exoplayer2.Format;
import e.j.a.a.v0.l;
import e.j.a.a.w0.i0;
import java.io.IOException;
import java.util.Arrays;

/* compiled from: DataChunk.java */
/* loaded from: classes.dex */
public abstract class j extends d {

    /* renamed from: i  reason: collision with root package name */
    public byte[] f9960i;
    public volatile boolean j;

    public j(e.j.a.a.v0.j jVar, l lVar, int i2, Format format, int i3, Object obj, byte[] bArr) {
        super(jVar, lVar, i2, format, i3, obj, -9223372036854775807L, -9223372036854775807L);
        this.f9960i = bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void a() throws IOException, InterruptedException {
        try {
            this.f9929h.a(this.f9922a);
            int i2 = 0;
            int i3 = 0;
            while (i2 != -1 && !this.j) {
                a(i3);
                i2 = this.f9929h.read(this.f9960i, i3, 16384);
                if (i2 != -1) {
                    i3 += i2;
                }
            }
            if (!this.j) {
                a(this.f9960i, i3);
            }
        } finally {
            i0.a((e.j.a.a.v0.j) this.f9929h);
        }
    }

    public abstract void a(byte[] bArr, int i2) throws IOException;

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public final void b() {
        this.j = true;
    }

    public byte[] g() {
        return this.f9960i;
    }

    public final void a(int i2) {
        byte[] bArr = this.f9960i;
        if (bArr == null) {
            this.f9960i = new byte[16384];
        } else if (bArr.length < i2 + 16384) {
            this.f9960i = Arrays.copyOf(bArr, bArr.length + 16384);
        }
    }
}
