package com.google.android.exoplayer2.extractor.flv;

import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.e0.o;
import com.google.android.exoplayer2.extractor.flv.TagPayloadReader;
import com.google.android.exoplayer2.util.d;
import com.google.android.exoplayer2.util.n;
import com.google.android.exoplayer2.util.q;
import java.util.Collections;
import java.util.List;

/* compiled from: AudioTagPayloadReader.java */
/* loaded from: classes.dex */
final class a extends TagPayloadReader {
    private static final int e = 2;
    private static final int f = 7;
    private static final int g = 8;
    private static final int h = 10;
    private static final int i = 0;
    private static final int j = 1;
    private static final int[] k = {5512, 11025, 22050, 44100};

    /* renamed from: b  reason: collision with root package name */
    private boolean f4705b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f4706c;

    /* renamed from: d  reason: collision with root package name */
    private int f4707d;

    public a(o oVar) {
        super(oVar);
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    public void a() {
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected boolean a(q qVar) throws TagPayloadReader.UnsupportedFormatException {
        if (!this.f4705b) {
            int x = qVar.x();
            this.f4707d = (x >> 4) & 15;
            int i2 = this.f4707d;
            if (i2 == 2) {
                this.f4704a.a(Format.a(null, n.t, null, -1, -1, 1, k[(x >> 2) & 3], null, null, 0, null));
                this.f4706c = true;
            } else if (i2 == 7 || i2 == 8) {
                this.f4704a.a(Format.a((String) null, this.f4707d == 7 ? n.x : n.y, (String) null, -1, -1, 1, 8000, (x & 1) == 1 ? 2 : 3, (List<byte[]>) null, (DrmInitData) null, 0, (String) null));
                this.f4706c = true;
            } else if (i2 != 10) {
                throw new TagPayloadReader.UnsupportedFormatException("Audio format not supported: " + this.f4707d);
            }
            this.f4705b = true;
        } else {
            qVar.f(1);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.extractor.flv.TagPayloadReader
    protected void b(q qVar, long j2) throws ParserException {
        if (this.f4707d == 2) {
            int a2 = qVar.a();
            this.f4704a.a(qVar, a2);
            this.f4704a.a(j2, 1, a2, 0, null);
            return;
        }
        int x = qVar.x();
        if (x == 0 && !this.f4706c) {
            byte[] bArr = new byte[qVar.a()];
            qVar.a(bArr, 0, bArr.length);
            Pair<Integer, Integer> a3 = d.a(bArr);
            this.f4704a.a(Format.a(null, n.r, null, -1, -1, ((Integer) a3.second).intValue(), ((Integer) a3.first).intValue(), Collections.singletonList(bArr), null, 0, null));
            this.f4706c = true;
        } else if (this.f4707d != 10 || x == 1) {
            int a4 = qVar.a();
            this.f4704a.a(qVar, a4);
            this.f4704a.a(j2, 1, a4, 0, null);
        }
    }
}
