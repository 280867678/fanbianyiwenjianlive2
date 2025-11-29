package com.google.android.exoplayer2.extractor.flv;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.o;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.video.a;

/* compiled from: VideoTagPayloadReader.java */
/* loaded from: classes.dex */
final class d extends TagPayloadReader {
    private static final int g = 7;
    private static final int h = 1;
    private static final int i = 5;
    private static final int j = 0;
    private static final int k = 1;

    /* renamed from: b  reason: collision with root package name */
    private final q f4712b = new q(o.f5669b);

    /* renamed from: c  reason: collision with root package name */
    private final q f4713c = new q(4);

    /* renamed from: d  reason: collision with root package name */
    private int f4714d;
    private boolean e;
    private int f;

    public d(com.google.android.exoplayer2.e0.o oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void a() {
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean a(q qVar) throws TagPayloadReader.UnsupportedFormatException {
        int x = qVar.x();
        int i2 = (x >> 4) & 15;
        int i3 = x & 15;
        if (i3 == 7) {
            this.f = i2;
            return i2 != 5;
        }
        throw new TagPayloadReader.UnsupportedFormatException("Video format not supported: " + i3);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected void b(q qVar, long j2) throws ParserException {
        int x = qVar.x();
        long j3 = j2 + (qVar.j() * 1000);
        if (x == 0 && !this.e) {
            q qVar2 = new q(new byte[qVar.a()]);
            qVar.a(qVar2.f5683a, 0, qVar.a());
            a b2 = a.b(qVar2);
            this.f4714d = b2.f5703b;
            this.f4704a.a(Format.a((String) null, n.h, (String) null, -1, -1, b2.f5704c, b2.f5705d, -1.0f, b2.f5702a, -1, b2.e, (DrmInitData) null));
            this.e = true;
        } else if (x == 1 && this.e) {
            byte[] bArr = this.f4713c.f5683a;
            bArr[0] = 0;
            bArr[1] = 0;
            bArr[2] = 0;
            int i2 = 4 - this.f4714d;
            int i3 = 0;
            while (qVar.a() > 0) {
                qVar.a(this.f4713c.f5683a, i2, this.f4714d);
                this.f4713c.e(0);
                int B = this.f4713c.B();
                this.f4712b.e(0);
                this.f4704a.a(this.f4712b, 4);
                this.f4704a.a(qVar, B);
                i3 = i3 + 4 + B;
            }
            this.f4704a.a(j3, this.f == 1 ? 1 : 0, i3, 0, null);
        }
    }
}
