package com.google.zxing.datamatrix.encoder;

import com.google.android.exoplayer2.extractor.p188ts.TsExtractor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.a */
/* loaded from: classes2.dex */
public final class ASCIIEncoder implements AbstractC4646g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public int mo15284a() {
        return 0;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4646g
    /* renamed from: a */
    public void mo15282a(EncoderContext hVar) {
        if (C4647j.m15316a(hVar.m15341a(), hVar.f26210a) >= 2) {
            hVar.m15340a(m15362a(hVar.m15341a().charAt(hVar.f26210a), hVar.m15341a().charAt(hVar.f26210a + 1)));
            hVar.f26210a += 2;
            return;
        }
        char b = hVar.m15335b();
        int a = C4647j.m15315a(hVar.m15341a(), hVar.f26210a, mo15284a());
        if (a != mo15284a()) {
            switch (a) {
                case 1:
                    hVar.m15340a((char) 230);
                    hVar.m15334b(1);
                    return;
                case 2:
                    hVar.m15340a((char) 239);
                    hVar.m15334b(2);
                    return;
                case 3:
                    hVar.m15340a((char) 238);
                    hVar.m15334b(3);
                    return;
                case 4:
                    hVar.m15340a((char) 240);
                    hVar.m15334b(4);
                    return;
                case 5:
                    hVar.m15340a((char) 231);
                    hVar.m15334b(5);
                    return;
                default:
                    throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(a)));
            }
        } else if (C4647j.m15310b(b)) {
            hVar.m15340a((char) 235);
            hVar.m15340a((char) ((b - 128) + 1));
            hVar.f26210a++;
        } else {
            hVar.m15340a((char) (b + 1));
            hVar.f26210a++;
        }
    }

    /* renamed from: a */
    private static char m15362a(char c, char c2) {
        if (C4647j.m15318a(c) && C4647j.m15318a(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + TsExtractor.f16806n);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }
}
