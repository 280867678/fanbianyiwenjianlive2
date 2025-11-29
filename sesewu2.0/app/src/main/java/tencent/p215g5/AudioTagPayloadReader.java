package tencent.p215g5;

import java.util.Collections;
import tencent.p120d5.TrackOutput;
import tencent.p215g5.TagPayloadReader;
import tencent.p583s1.outline;
import tencent.p679v4.Format;
import tencent.p741x4.AacUtil;
import tencent.p774y6.ParsableBitArray;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.g5.b */
/* loaded from: classes.dex */
public final class AudioTagPayloadReader extends TagPayloadReader {

    /* renamed from: e */
    public static final int[] f9617e = {5512, 11025, 22050, 44100};

    /* renamed from: b */
    public boolean f9618b;

    /* renamed from: c */
    public boolean f9619c;

    /* renamed from: d */
    public int f9620d;

    public AudioTagPayloadReader(TrackOutput tVar) {
        super(tVar);
    }

    @Override // tencent.p215g5.TagPayloadReader
    /* renamed from: b */
    public boolean mo8484b(ParsableByteArray b0Var) {
        if (!this.f9618b) {
            int t = b0Var.m711t();
            int i = (t >> 4) & 15;
            this.f9620d = i;
            if (i == 2) {
                int i2 = f9617e[(t >> 2) & 3];
                Format.C5784b bVar = new Format.C5784b();
                bVar.f22234k = "audio/mpeg";
                bVar.f22247x = 1;
                bVar.f22248y = i2;
                this.f9640a.mo297d(bVar.m2579a());
                this.f9619c = true;
            } else if (i == 7 || i == 8) {
                String str = i == 7 ? "audio/g711-alaw" : "audio/g711-mlaw";
                Format.C5784b bVar2 = new Format.C5784b();
                bVar2.f22234k = str;
                bVar2.f22247x = 1;
                bVar2.f22248y = 8000;
                this.f9640a.mo297d(bVar2.m2579a());
                this.f9619c = true;
            } else if (i != 10) {
                throw new TagPayloadReader.C2098a(outline.m3609p(39, "Audio format not supported: ", this.f9620d));
            }
            this.f9618b = true;
        } else {
            b0Var.m731F(1);
        }
        return true;
    }

    @Override // tencent.p215g5.TagPayloadReader
    /* renamed from: c */
    public boolean mo8483c(ParsableByteArray b0Var, long j) {
        if (this.f9620d == 2) {
            int a = b0Var.m730a();
            this.f9640a.m9212a(b0Var, a);
            this.f9640a.mo298c(j, 1, a, 0, null);
            return true;
        }
        int t = b0Var.m711t();
        if (t == 0 && !this.f9619c) {
            int a2 = b0Var.m730a();
            byte[] bArr = new byte[a2];
            System.arraycopy(b0Var.f26283a, b0Var.f26284b, bArr, 0, a2);
            b0Var.f26284b += a2;
            AacUtil.C6698b e = AacUtil.m1434e(new ParsableBitArray(bArr), false);
            Format.C5784b bVar = new Format.C5784b();
            bVar.f22234k = "audio/mp4a-latm";
            bVar.f22231h = e.f25022c;
            bVar.f22247x = e.f25021b;
            bVar.f22248y = e.f25020a;
            bVar.f22236m = Collections.singletonList(bArr);
            this.f9640a.mo297d(bVar.m2579a());
            this.f9619c = true;
            return false;
        } else if (this.f9620d == 10 && t != 1) {
            return false;
        } else {
            int a3 = b0Var.m730a();
            this.f9640a.m9212a(b0Var, a3);
            this.f9640a.mo298c(j, 1, a3, 0, null);
            return true;
        }
    }
}
