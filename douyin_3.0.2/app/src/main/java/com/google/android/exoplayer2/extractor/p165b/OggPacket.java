package com.google.android.exoplayer2.extractor.p165b;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.b.d */
/* loaded from: classes.dex */
final class OggPacket {

    /* renamed from: a */
    private final OggPageHeader f13891a = new OggPageHeader();

    /* renamed from: b */
    private final ParsableByteArray f13892b = new ParsableByteArray(new byte[OggPageHeader.f13898c], 0);

    /* renamed from: c */
    private int f13893c = -1;

    /* renamed from: d */
    private int f13894d;

    /* renamed from: e */
    private boolean f13895e;

    /* renamed from: a */
    public void m23209a() {
        this.f13891a.m23203a();
        this.f13892b.m20200a();
        this.f13893c = -1;
        this.f13895e = false;
    }

    /* renamed from: a */
    public boolean m23207a(ExtractorInput fVar) throws IOException, InterruptedException {
        int i;
        Assertions.m20400b(fVar != null);
        if (this.f13895e) {
            this.f13895e = false;
            this.f13892b.m20200a();
        }
        while (!this.f13895e) {
            if (this.f13893c < 0) {
                if (!this.f13891a.m23202a(fVar, true)) {
                    return false;
                }
                int i2 = this.f13891a.f13908l;
                if ((this.f13891a.f13902f & 1) == 1 && this.f13892b.m20191c() == 0) {
                    i2 += m23208a(0);
                    i = this.f13894d + 0;
                } else {
                    i = 0;
                }
                fVar.mo23132b(i2);
                this.f13893c = i;
            }
            int a = m23208a(this.f13893c);
            int i3 = this.f13893c + this.f13894d;
            if (a > 0) {
                if (this.f13892b.m20187e() < this.f13892b.m20191c() + a) {
                    ParsableByteArray qVar = this.f13892b;
                    qVar.f18482a = Arrays.copyOf(qVar.f18482a, this.f13892b.m20191c() + a);
                }
                fVar.mo23130b(this.f13892b.f18482a, this.f13892b.m20191c(), a);
                ParsableByteArray qVar2 = this.f13892b;
                qVar2.m20192b(qVar2.m20191c() + a);
                this.f13895e = this.f13891a.f13910n[i3 + (-1)] != 255;
            }
            if (i3 == this.f13891a.f13907k) {
                i3 = -1;
            }
            this.f13893c = i3;
        }
        return true;
    }

    /* renamed from: b */
    public OggPageHeader m23206b() {
        return this.f13891a;
    }

    /* renamed from: c */
    public ParsableByteArray m23205c() {
        return this.f13892b;
    }

    /* renamed from: d */
    public void m23204d() {
        if (this.f13892b.f18482a.length != 65025) {
            ParsableByteArray qVar = this.f13892b;
            qVar.f18482a = Arrays.copyOf(qVar.f18482a, Math.max((int) OggPageHeader.f13898c, this.f13892b.m20191c()));
        }
    }

    /* renamed from: a */
    private int m23208a(int i) {
        int i2 = 0;
        this.f13894d = 0;
        while (this.f13894d + i < this.f13891a.f13907k) {
            int[] iArr = this.f13891a.f13910n;
            int i3 = this.f13894d;
            this.f13894d = i3 + 1;
            int i4 = iArr[i3 + i];
            i2 += i4;
            if (i4 != 255) {
                break;
            }
        }
        return i2;
    }
}
