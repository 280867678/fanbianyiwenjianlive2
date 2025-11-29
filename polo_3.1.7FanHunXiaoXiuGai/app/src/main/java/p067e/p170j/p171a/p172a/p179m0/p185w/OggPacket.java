package p067e.p170j.p171a.p172a.p179m0.p185w;

import java.io.IOException;
import java.util.Arrays;
import p067e.p170j.p171a.p172a.p179m0.ExtractorInput;
import p067e.p170j.p171a.p172a.p219w0.Assertions;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;

/* renamed from: e.j.a.a.m0.w.e */
/* loaded from: classes.dex */
public final class OggPacket {

    /* renamed from: a */
    public final OggPageHeader f14408a = new OggPageHeader();

    /* renamed from: b */
    public final ParsableByteArray f14409b = new ParsableByteArray(new byte[65025], 0);

    /* renamed from: c */
    public int f14410c = -1;

    /* renamed from: d */
    public int f14411d;

    /* renamed from: e */
    public boolean f14412e;

    /* renamed from: a */
    public boolean m8023a(ExtractorInput hVar) throws IOException, InterruptedException {
        int i;
        Assertions.m6341b(hVar != null);
        if (this.f14412e) {
            this.f14412e = false;
            this.f14409b.m6130C();
        }
        while (!this.f14412e) {
            if (this.f14410c < 0) {
                if (!this.f14408a.m8018a(hVar, true)) {
                    return false;
                }
                OggPageHeader fVar = this.f14408a;
                int i2 = fVar.f14418e;
                if ((fVar.f14415b & 1) == 1 && this.f14409b.m6118d() == 0) {
                    i2 += m8024a(0);
                    i = this.f14411d + 0;
                } else {
                    i = 0;
                }
                hVar.mo8289c(i2);
                this.f14410c = i;
            }
            int a = m8024a(this.f14410c);
            int i3 = this.f14410c + this.f14411d;
            if (a > 0) {
                if (this.f14409b.m6122b() < this.f14409b.m6118d() + a) {
                    ParsableByteArray vVar = this.f14409b;
                    vVar.f16474a = Arrays.copyOf(vVar.f16474a, vVar.m6118d() + a);
                }
                ParsableByteArray vVar2 = this.f14409b;
                hVar.readFully(vVar2.f16474a, vVar2.m6118d(), a);
                ParsableByteArray vVar3 = this.f14409b;
                vVar3.m6117d(vVar3.m6118d() + a);
                this.f14412e = this.f14408a.f14420g[i3 + (-1)] != 255;
            }
            if (i3 == this.f14408a.f14417d) {
                i3 = -1;
            }
            this.f14410c = i3;
        }
        return true;
    }

    /* renamed from: b */
    public ParsableByteArray m8022b() {
        return this.f14409b;
    }

    /* renamed from: c */
    public void m8021c() {
        this.f14408a.m8019a();
        this.f14409b.m6130C();
        this.f14410c = -1;
        this.f14412e = false;
    }

    /* renamed from: d */
    public void m8020d() {
        ParsableByteArray vVar = this.f14409b;
        byte[] bArr = vVar.f16474a;
        if (bArr.length != 65025) {
            vVar.f16474a = Arrays.copyOf(bArr, Math.max(65025, vVar.m6118d()));
        }
    }

    /* renamed from: a */
    public OggPageHeader m8025a() {
        return this.f14408a;
    }

    /* renamed from: a */
    public final int m8024a(int i) {
        int i2;
        int i3 = 0;
        this.f14411d = 0;
        do {
            int i4 = this.f14411d;
            int i5 = i + i4;
            OggPageHeader fVar = this.f14408a;
            if (i5 >= fVar.f14417d) {
                break;
            }
            int[] iArr = fVar.f14420g;
            this.f14411d = i4 + 1;
            i2 = iArr[i4 + i];
            i3 += i2;
        } while (i2 == 255);
        return i3;
    }
}
