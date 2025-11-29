package tencent.p215g5;

import tencent.p120d5.TrackOutput;
import tencent.p215g5.TagPayloadReader;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p774y6.NalUnitUtil;
import tencent.p774y6.ParsableByteArray;
import tencent.p805z6.AvcConfig;

/* renamed from: tencent.g5.f */
/* loaded from: classes.dex */
public final class VideoTagPayloadReader extends TagPayloadReader {

    /* renamed from: b */
    public final ParsableByteArray f9641b = new ParsableByteArray(NalUnitUtil.f26397a);

    /* renamed from: c */
    public final ParsableByteArray f9642c = new ParsableByteArray(4);

    /* renamed from: d */
    public int f9643d;

    /* renamed from: e */
    public boolean f9644e;

    /* renamed from: f */
    public boolean f9645f;

    /* renamed from: g */
    public int f9646g;

    public VideoTagPayloadReader(TrackOutput tVar) {
        super(tVar);
    }

    @Override // tencent.p215g5.TagPayloadReader
    /* renamed from: b */
    public boolean mo8484b(ParsableByteArray b0Var) {
        int t = b0Var.m711t();
        int i = (t >> 4) & 15;
        int i2 = t & 15;
        if (i2 == 7) {
            this.f9646g = i;
            return i != 5;
        }
        throw new TagPayloadReader.C2098a(outline.m3609p(39, "Video format not supported: ", i2));
    }

    @Override // tencent.p215g5.TagPayloadReader
    /* renamed from: c */
    public boolean mo8483c(ParsableByteArray b0Var, long j) {
        int t = b0Var.m711t();
        byte[] bArr = b0Var.f26283a;
        int i = b0Var.f26284b;
        int i2 = i + 1;
        b0Var.f26284b = i2;
        int i3 = i2 + 1;
        b0Var.f26284b = i3;
        int i4 = (((bArr[i] & 255) << 24) >> 8) | ((bArr[i2] & 255) << 8);
        b0Var.f26284b = i3 + 1;
        long j2 = (((bArr[i3] & 255) | i4) * 1000) + j;
        if (t == 0 && !this.f9644e) {
            ParsableByteArray b0Var2 = new ParsableByteArray(new byte[b0Var.m730a()]);
            b0Var.m726e(b0Var2.f26283a, 0, b0Var.m730a());
            AvcConfig b = AvcConfig.m188b(b0Var2);
            this.f9643d = b.f27272b;
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22234k = "video/avc";
            bVar.f22231h = b.f27276f;
            bVar.f22239p = b.f27273c;
            bVar.f22240q = b.f27274d;
            bVar.f22243t = b.f27275e;
            bVar.f22236m = b.f27271a;
            this.f9640a.mo297d(bVar.m2579a());
            this.f9644e = true;
            return false;
        } else if (t != 1 || !this.f9644e) {
            return false;
        } else {
            int i5 = this.f9646g == 1 ? 1 : 0;
            if (!this.f9645f && i5 == 0) {
                return false;
            }
            byte[] bArr2 = this.f9642c.f26283a;
            bArr2[0] = 0;
            bArr2[1] = 0;
            bArr2[2] = 0;
            int i6 = 4 - this.f9643d;
            int i7 = 0;
            while (b0Var.m730a() > 0) {
                b0Var.m726e(this.f9642c.f26283a, i6, this.f9643d);
                this.f9642c.m732E(0);
                int w = this.f9642c.m708w();
                this.f9641b.m732E(0);
                this.f9640a.m9212a(this.f9641b, 4);
                this.f9640a.m9212a(b0Var, w);
                i7 = i7 + 4 + w;
            }
            this.f9640a.mo298c(j2, i5, i7, 0, null);
            this.f9645f = true;
            return true;
        }
    }
}
