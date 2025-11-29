package com.google.android.exoplayer2.extractor.p188ts;

import android.util.Pair;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.extractor.p188ts.TsPayloadReader;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.extractor.ts.l */
/* loaded from: classes.dex */
public final class LatmReader implements ElementaryStreamReader {

    /* renamed from: a */
    private static final int f17056a = 0;

    /* renamed from: b */
    private static final int f17057b = 1;

    /* renamed from: c */
    private static final int f17058c = 2;

    /* renamed from: d */
    private static final int f17059d = 3;

    /* renamed from: e */
    private static final int f17060e = 1024;

    /* renamed from: f */
    private static final int f17061f = 86;

    /* renamed from: g */
    private static final int f17062g = 224;

    /* renamed from: A */
    private int f17063A;

    /* renamed from: h */
    private final String f17064h;

    /* renamed from: i */
    private final ParsableByteArray f17065i = new ParsableByteArray(1024);

    /* renamed from: j */
    private final ParsableBitArray f17066j = new ParsableBitArray(this.f17065i.f20508a);

    /* renamed from: k */
    private TrackOutput f17067k;

    /* renamed from: l */
    private Format f17068l;

    /* renamed from: m */
    private String f17069m;

    /* renamed from: n */
    private int f17070n;

    /* renamed from: o */
    private int f17071o;

    /* renamed from: p */
    private int f17072p;

    /* renamed from: q */
    private int f17073q;

    /* renamed from: r */
    private long f17074r;

    /* renamed from: s */
    private boolean f17075s;

    /* renamed from: t */
    private int f17076t;

    /* renamed from: u */
    private int f17077u;

    /* renamed from: v */
    private int f17078v;

    /* renamed from: w */
    private boolean f17079w;

    /* renamed from: x */
    private long f17080x;

    /* renamed from: y */
    private int f17081y;

    /* renamed from: z */
    private long f17082z;

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: b */
    public void mo25401b() {
    }

    public LatmReader(@Nullable String str) {
        this.f17064h = str;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25405a() {
        this.f17070n = 0;
        this.f17075s = false;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25403a(ExtractorOutput gVar, TsPayloadReader.C2563d dVar) {
        dVar.m25374a();
        this.f17067k = gVar.mo24200a(dVar.m25373b(), 1);
        this.f17069m = dVar.m25372c();
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25404a(long j, boolean z) {
        this.f17074r = j;
    }

    @Override // com.google.android.exoplayer2.extractor.p188ts.ElementaryStreamReader
    /* renamed from: a */
    public void mo25402a(ParsableByteArray qVar) throws ParserException {
        while (qVar.m22778b() > 0) {
            switch (this.f17070n) {
                case 0:
                    if (qVar.m22767h() != 86) {
                        break;
                    } else {
                        this.f17070n = 1;
                        break;
                    }
                case 1:
                    int h = qVar.m22767h();
                    if ((h & 224) != 224) {
                        if (h == 86) {
                            break;
                        } else {
                            this.f17070n = 0;
                            break;
                        }
                    } else {
                        this.f17073q = h;
                        this.f17070n = 2;
                        break;
                    }
                case 2:
                    this.f17072p = ((this.f17073q & (-225)) << 8) | qVar.m22767h();
                    if (this.f17072p > this.f17065i.f20508a.length) {
                        m25413a(this.f17072p);
                    }
                    this.f17071o = 0;
                    this.f17070n = 3;
                    break;
                case 3:
                    int min = Math.min(qVar.m22778b(), this.f17072p - this.f17071o);
                    qVar.m22779a(this.f17066j.f20504a, this.f17071o, min);
                    this.f17071o += min;
                    if (this.f17071o != this.f17072p) {
                        break;
                    } else {
                        this.f17066j.m22807a(0);
                        m25412a(this.f17066j);
                        this.f17070n = 0;
                        break;
                    }
            }
        }
    }

    /* renamed from: a */
    private void m25412a(ParsableBitArray pVar) throws ParserException {
        if (!pVar.m22794e()) {
            this.f17075s = true;
            m25410b(pVar);
        } else if (!this.f17075s) {
            return;
        }
        if (this.f17076t != 0) {
            throw new ParserException();
        } else if (this.f17077u == 0) {
            m25411a(pVar, m25407e(pVar));
            if (this.f17079w) {
                pVar.m22800b((int) this.f17080x);
            }
        } else {
            throw new ParserException();
        }
    }

    /* renamed from: b */
    private void m25410b(ParsableBitArray pVar) throws ParserException {
        boolean e;
        int c = pVar.m22797c(1);
        this.f17076t = c == 1 ? pVar.m22797c(1) : 0;
        if (this.f17076t == 0) {
            if (c == 1) {
                m25406f(pVar);
            }
            if (pVar.m22794e()) {
                this.f17077u = pVar.m22797c(6);
                int c2 = pVar.m22797c(4);
                int c3 = pVar.m22797c(3);
                if (c2 == 0 && c3 == 0) {
                    if (c == 0) {
                        int b = pVar.m22801b();
                        int d = m25408d(pVar);
                        pVar.m22807a(b);
                        byte[] bArr = new byte[(d + 7) / 8];
                        pVar.m22802a(bArr, 0, d);
                        Format a = Format.m26365a(this.f17069m, MimeTypes.f20470r, null, -1, -1, this.f17063A, this.f17081y, Collections.singletonList(bArr), null, 0, this.f17064h);
                        if (!a.equals(this.f17068l)) {
                            this.f17068l = a;
                            this.f17082z = 1024000000 / a.f15227v;
                            this.f17067k.mo23968a(a);
                        }
                    } else {
                        pVar.m22800b(((int) m25406f(pVar)) - m25408d(pVar));
                    }
                    m25409c(pVar);
                    this.f17079w = pVar.m22794e();
                    this.f17080x = 0L;
                    if (this.f17079w) {
                        if (c == 1) {
                            this.f17080x = m25406f(pVar);
                        } else {
                            do {
                                e = pVar.m22794e();
                                this.f17080x = (this.f17080x << 8) + pVar.m22797c(8);
                            } while (e);
                        }
                    }
                    if (pVar.m22794e()) {
                        pVar.m22800b(8);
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
    private void m25409c(ParsableBitArray pVar) {
        this.f17078v = pVar.m22797c(3);
        switch (this.f17078v) {
            case 0:
                pVar.m22800b(8);
                return;
            case 1:
                pVar.m22800b(9);
                return;
            case 2:
            default:
                return;
            case 3:
            case 4:
            case 5:
                pVar.m22800b(6);
                return;
            case 6:
            case 7:
                pVar.m22800b(1);
                return;
        }
    }

    /* renamed from: d */
    private int m25408d(ParsableBitArray pVar) throws ParserException {
        int a = pVar.m22808a();
        Pair<Integer, Integer> a2 = CodecSpecificDataUtil.m22883a(pVar, true);
        this.f17081y = ((Integer) a2.first).intValue();
        this.f17063A = ((Integer) a2.second).intValue();
        return a - pVar.m22808a();
    }

    /* renamed from: e */
    private int m25407e(ParsableBitArray pVar) throws ParserException {
        int c;
        if (this.f17078v == 0) {
            int i = 0;
            do {
                c = pVar.m22797c(8);
                i += c;
            } while (c == 255);
            return i;
        }
        throw new ParserException();
    }

    /* renamed from: a */
    private void m25411a(ParsableBitArray pVar, int i) {
        int b = pVar.m22801b();
        if ((b & 7) == 0) {
            this.f17065i.m22775c(b >> 3);
        } else {
            pVar.m22802a(this.f17065i.f20508a, 0, i * 8);
            this.f17065i.m22775c(0);
        }
        this.f17067k.mo23961a(this.f17065i, i);
        this.f17067k.mo23972a(this.f17074r, 1, i, 0, null);
        this.f17074r += this.f17082z;
    }

    /* renamed from: a */
    private void m25413a(int i) {
        this.f17065i.m22784a(i);
        this.f17066j.m22804a(this.f17065i.f20508a);
    }

    /* renamed from: f */
    private static long m25406f(ParsableBitArray pVar) {
        return pVar.m22797c((pVar.m22797c(2) + 1) * 8);
    }
}
