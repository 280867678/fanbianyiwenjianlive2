package com.google.android.exoplayer2.extractor.p185b;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b.d */
/* loaded from: classes.dex */
final class OggPacket {

    /* renamed from: a */
    private final OggPageHeader f15917a = new OggPageHeader();

    /* renamed from: b */
    private final ParsableByteArray f15918b = new ParsableByteArray(new byte[OggPageHeader.f15924c], 0);

    /* renamed from: c */
    private int f15919c = -1;

    /* renamed from: d */
    private int f15920d;

    /* renamed from: e */
    private boolean f15921e;

    /* renamed from: a */
    public void m25794a() {
        this.f15917a.m25788a();
        this.f15918b.m22785a();
        this.f15919c = -1;
        this.f15921e = false;
    }

    /* renamed from: a */
    public boolean m25792a(ExtractorInput fVar) throws IOException, InterruptedException {
        int i;
        Assertions.m22985b(fVar != null);
        if (this.f15921e) {
            this.f15921e = false;
            this.f15918b.m22785a();
        }
        while (!this.f15921e) {
            if (this.f15919c < 0) {
                if (!this.f15917a.m25787a(fVar, true)) {
                    return false;
                }
                int i2 = this.f15917a.f15934l;
                if ((this.f15917a.f15928f & 1) == 1 && this.f15918b.m22776c() == 0) {
                    i2 += m25793a(0);
                    i = this.f15920d + 0;
                } else {
                    i = 0;
                }
                fVar.mo25717b(i2);
                this.f15919c = i;
            }
            int a = m25793a(this.f15919c);
            int i3 = this.f15919c + this.f15920d;
            if (a > 0) {
                if (this.f15918b.m22772e() < this.f15918b.m22776c() + a) {
                    ParsableByteArray qVar = this.f15918b;
                    qVar.f20508a = Arrays.copyOf(qVar.f20508a, this.f15918b.m22776c() + a);
                }
                fVar.mo25715b(this.f15918b.f20508a, this.f15918b.m22776c(), a);
                ParsableByteArray qVar2 = this.f15918b;
                qVar2.m22777b(qVar2.m22776c() + a);
                this.f15921e = this.f15917a.f15936n[i3 + (-1)] != 255;
            }
            if (i3 == this.f15917a.f15933k) {
                i3 = -1;
            }
            this.f15919c = i3;
        }
        return true;
    }

    /* renamed from: b */
    public OggPageHeader m25791b() {
        return this.f15917a;
    }

    /* renamed from: c */
    public ParsableByteArray m25790c() {
        return this.f15918b;
    }

    /* renamed from: d */
    public void m25789d() {
        if (this.f15918b.f20508a.length != 65025) {
            ParsableByteArray qVar = this.f15918b;
            qVar.f20508a = Arrays.copyOf(qVar.f20508a, Math.max((int) OggPageHeader.f15924c, this.f15918b.m22776c()));
        }
    }

    /* renamed from: a */
    private int m25793a(int i) {
        int i2 = 0;
        this.f15920d = 0;
        while (this.f15920d + i < this.f15917a.f15933k) {
            int[] iArr = this.f15917a.f15936n;
            int i3 = this.f15920d;
            this.f15920d = i3 + 1;
            int i4 = iArr[i3 + i];
            i2 += i4;
            if (i4 != 255) {
                break;
            }
        }
        return i2;
    }
}
