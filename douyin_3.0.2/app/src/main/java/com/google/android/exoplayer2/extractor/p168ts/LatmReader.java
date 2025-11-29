package com.google.android.exoplayer2.extractor.p168ts;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p168ts.TsPayloadReader;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.l */
/* loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f15030a = 0;

    /* renamed from: b */
    private static final int f15031b = 1;

    /* renamed from: c */
    private static final int f15032c = 2;

    /* renamed from: d */
    private static final int f15033d = 3;

    /* renamed from: e */
    private static final int f15034e = 1024;

    /* renamed from: f */
    private static final int f15035f = 86;

    /* renamed from: g */
    private static final int f15036g = 224;

    /* renamed from: A */
    private int f15037A;

    /* renamed from: h */
    private final String f15038h;

    /* renamed from: i */
    private final ParsableByteArray f15039i = new ParsableByteArray(1024);

    /* renamed from: j */
    private final ParsableBitArray f15040j = new ParsableBitArray(this.f15039i.f18482a);

    /* renamed from: k */
    private TrackOutput f15041k;

    /* renamed from: l */
    private Format f15042l;

    /* renamed from: m */
    private String f15043m;

    /* renamed from: n */
    private int f15044n;

    /* renamed from: o */
    private int f15045o;

    /* renamed from: p */
    private int f15046p;

    /* renamed from: q */
    private int f15047q;

    /* renamed from: r */
    private long f15048r;

    /* renamed from: s */
    private boolean f15049s;

    /* renamed from: t */
    private int f15050t;

    /* renamed from: u */
    private int f15051u;

    /* renamed from: v */
    private int f15052v;

    /* renamed from: w */
    private boolean f15053w;

    /* renamed from: x */
    private long f15054x;

    /* renamed from: y */
    private int f15055y;

    /* renamed from: z */
    private long f15056z;

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo22816b() {
    }

    public LatmReader(@Nullable String str) {
        this.f15038h = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22820a() {
        this.f15044n = 0;
        this.f15049s = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22818a(ExtractorOutput gVar, TsPayloadReader.C2201d dVar) {
        dVar.m22789a();
        this.f15041k = gVar.mo21615a(dVar.m22788b(), 1);
        this.f15043m = dVar.m22787c();
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22819a(long j, boolean z) {
        this.f15048r = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p168ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo22817a(ParsableByteArray qVar) throws ParserException {
        while (qVar.m20193b() > 0) {
            switch (this.f15044n) {
                case 0:
                    if (qVar.m20182h() != 86) {
                        break;
                    } else {
                        this.f15044n = 1;
                        break;
                    }
                case 1:
                    int h = qVar.m20182h();
                    if ((h & 224) != 224) {
                        if (h == 86) {
                            break;
                        } else {
                            this.f15044n = 0;
                            break;
                        }
                    } else {
                        this.f15047q = h;
                        this.f15044n = 2;
                        break;
                    }
                case 2:
                    this.f15046p = ((this.f15047q & (-225)) << 8) | qVar.m20182h();
                    if (this.f15046p > this.f15039i.f18482a.length) {
                        m22828a(this.f15046p);
                    }
                    this.f15045o = 0;
                    this.f15044n = 3;
                    break;
                case 3:
                    int min = Math.min(qVar.m20193b(), this.f15046p - this.f15045o);
                    qVar.m20194a(this.f15040j.f18478a, this.f15045o, min);
                    this.f15045o += min;
                    if (this.f15045o != this.f15046p) {
                        break;
                    } else {
                        this.f15040j.m20222a(0);
                        m22827a(this.f15040j);
                        this.f15044n = 0;
                        break;
                    }
            }
        }
    }

    /* renamed from: a */
    private void m22827a(ParsableBitArray pVar) throws ParserException {
        if (!pVar.m20209e()) {
            this.f15049s = true;
            m22825b(pVar);
        } else if (!this.f15049s) {
            return;
        }
        if (this.f15050t != 0) {
            throw new ParserException();
        } else if (this.f15051u == 0) {
            m22826a(pVar, m22822e(pVar));
            if (this.f15053w) {
                pVar.m20215b((int) this.f15054x);
            }
        } else {
            throw new ParserException();
        }
    }

    /* renamed from: b */
    private void m22825b(ParsableBitArray pVar) throws ParserException {
        boolean e;
        int c = pVar.m20212c(1);
        this.f15050t = c == 1 ? pVar.m20212c(1) : 0;
        if (this.f15050t == 0) {
            if (c == 1) {
                m22821f(pVar);
            }
            if (pVar.m20209e()) {
                this.f15051u = pVar.m20212c(6);
                int c2 = pVar.m20212c(4);
                int c3 = pVar.m20212c(3);
                if (c2 == 0 && c3 == 0) {
                    if (c == 0) {
                        int b = pVar.m20216b();
                        int d = m22823d(pVar);
                        pVar.m20222a(b);
                        byte[] bArr = new byte[(d + 7) / 8];
                        pVar.m20217a(bArr, 0, d);
                        Format a = Format.m23780a(this.f15043m, MimeTypes.f18444r, null, -1, -1, this.f15037A, this.f15055y, Collections.singletonList(bArr), null, 0, this.f15038h);
                        if (!a.equals(this.f15042l)) {
                            this.f15042l = a;
                            this.f15056z = 1024000000 / a.f13201v;
                            this.f15041k.mo21383a(a);
                        }
                    } else {
                        pVar.m20215b(((int) m22821f(pVar)) - m22823d(pVar));
                    }
                    m22824c(pVar);
                    this.f15053w = pVar.m20209e();
                    this.f15054x = 0L;
                    if (this.f15053w) {
                        if (c == 1) {
                            this.f15054x = m22821f(pVar);
                        } else {
                            do {
                                e = pVar.m20209e();
                                this.f15054x = (this.f15054x << 8) + pVar.m20212c(8);
                            } while (e);
                        }
                    }
                    if (pVar.m20209e()) {
                        pVar.m20215b(8);
                        return;
                    }
                    return;
                }
                throw new ParserException();
            }
            throw new ParserException();
        }
        throw new ParserException();
    }

    /* renamed from: c */
    private void m22824c(ParsableBitArray pVar) {
        this.f15052v = pVar.m20212c(3);
        switch (this.f15052v) {
            case 0:
                pVar.m20215b(8);
                return;
            case 1:
                pVar.m20215b(9);
                return;
            case 2:
            default:
                return;
            case 3:
            case 4:
            case 5:
                pVar.m20215b(6);
                return;
            case 6:
            case 7:
                pVar.m20215b(1);
                return;
        }
    }

    /* renamed from: d */
    private int m22823d(ParsableBitArray pVar) throws ParserException {
        int a = pVar.m20223a();
        Pair<Integer, Integer> a2 = CodecSpecificDataUtil.m20298a(pVar, true);
        this.f15055y = ((Integer) a2.first).intValue();
        this.f15037A = ((Integer) a2.second).intValue();
        return a - pVar.m20223a();
    }

    /* renamed from: e */
    private int m22822e(ParsableBitArray pVar) throws ParserException {
        int c;
        if (this.f15052v == 0) {
            int i = 0;
            do {
                c = pVar.m20212c(8);
                i += c;
            } while (c == 255);
            return i;
        }
        throw new ParserException();
    }

    /* renamed from: a */
    private void m22826a(ParsableBitArray pVar, int i) {
        int b = pVar.m20216b();
        if ((b & 7) == 0) {
            this.f15039i.m20190c(b >> 3);
        } else {
            pVar.m20217a(this.f15039i.f18482a, 0, i * 8);
            this.f15039i.m20190c(0);
        }
        this.f15041k.mo21376a(this.f15039i, i);
        this.f15041k.mo21387a(this.f15048r, 1, i, 0, null);
        this.f15048r += this.f15056z;
    }

    /* renamed from: a */
    private void m22828a(int i) {
        this.f15039i.m20199a(i);
        this.f15040j.m20219a(this.f15039i.f18482a);
    }

    /* renamed from: f */
    private static long m22821f(ParsableBitArray pVar) {
        return pVar.m20212c((pVar.m20212c(2) + 1) * 8);
    }
}
