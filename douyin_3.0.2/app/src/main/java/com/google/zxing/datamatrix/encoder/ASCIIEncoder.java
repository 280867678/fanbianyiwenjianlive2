package com.google.zxing.datamatrix.encoder;

import com.google.android.exoplayer2.extractor.p168ts.TsExtractor;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.zxing.datamatrix.encoder.a */
/* loaded from: classes.dex */
public final class ASCIIEncoder implements AbstractC4283g {
    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public int mo12699a() {
        return 0;
    }

    @Override // com.google.zxing.datamatrix.encoder.AbstractC4283g
    /* renamed from: a */
    public void mo12697a(EncoderContext hVar) {
        if (C4284j.m12731a(hVar.m12756a(), hVar.f24184a) >= 2) {
            hVar.m12755a(m12777a(hVar.m12756a().charAt(hVar.f24184a), hVar.m12756a().charAt(hVar.f24184a + 1)));
            hVar.f24184a += 2;
            return;
        }
        char b = hVar.m12750b();
        int a = C4284j.m12730a(hVar.m12756a(), hVar.f24184a, mo12699a());
        if (a != mo12699a()) {
            switch (a) {
                case 1:
                    hVar.m12755a((char) 230);
                    hVar.m12749b(1);
                    return;
                case 2:
                    hVar.m12755a((char) 239);
                    hVar.m12749b(2);
                    return;
                case 3:
                    hVar.m12755a((char) 238);
                    hVar.m12749b(3);
                    return;
                case 4:
                    hVar.m12755a((char) 240);
                    hVar.m12749b(4);
                    return;
                case 5:
                    hVar.m12755a((char) 231);
                    hVar.m12749b(5);
                    return;
                default:
                    throw new IllegalStateException("Illegal mode: ".concat(String.valueOf(a)));
            }
        } else if (C4284j.m12725b(b)) {
            hVar.m12755a((char) 235);
            hVar.m12755a((char) ((b - 128) + 1));
            hVar.f24184a++;
        } else {
            hVar.m12755a((char) (b + 1));
            hVar.f24184a++;
        }
    }

    /* renamed from: a */
    private static char m12777a(char c, char c2) {
        if (C4284j.m12733a(c) && C4284j.m12733a(c2)) {
            return (char) (((c - '0') * 10) + (c2 - '0') + TsExtractor.f14780n);
        }
        throw new IllegalArgumentException("not digits: " + c + c2);
    }
}
