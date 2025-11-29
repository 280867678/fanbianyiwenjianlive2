package tencent.p619t6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.regex.Pattern;
import tencent.p340k6.Cue;
import tencent.p340k6.SimpleSubtitleDecoder;
import tencent.p340k6.Subtitle;
import tencent.p340k6.SubtitleDecoderException;
import tencent.p619t6.WebvttCueParser;
import tencent.p774y6.C6958m0;
import tencent.p774y6.ParsableByteArray;

/* renamed from: tencent.t6.d */
/* loaded from: classes.dex */
public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: n */
    public final ParsableByteArray f20469n = new ParsableByteArray();

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
    }

    @Override // tencent.p340k6.SimpleSubtitleDecoder
    /* renamed from: j */
    public Subtitle mo3397j(byte[] bArr, int i, boolean z) {
        Cue bVar;
        ParsableByteArray b0Var = this.f20469n;
        b0Var.f26283a = bArr;
        b0Var.f26285c = i;
        b0Var.f26284b = 0;
        ArrayList arrayList = new ArrayList();
        while (this.f20469n.m730a() > 0) {
            if (this.f20469n.m730a() >= 8) {
                int f = this.f20469n.m725f();
                if (this.f20469n.m725f() == 1987343459) {
                    ParsableByteArray b0Var2 = this.f20469n;
                    int i2 = f - 8;
                    CharSequence charSequence = null;
                    Cue.C2844b bVar2 = null;
                    while (i2 > 0) {
                        if (i2 >= 8) {
                            int f2 = b0Var2.m725f();
                            int f3 = b0Var2.m725f();
                            int i3 = f2 - 8;
                            String p = C6958m0.m613p(b0Var2.f26283a, b0Var2.f26284b, i3);
                            b0Var2.m731F(i3);
                            i2 = (i2 - 8) - i3;
                            if (f3 == 1937011815) {
                                WebvttCueParser.C5402e eVar = new WebvttCueParser.C5402e();
                                WebvttCueParser.m3402e(p, eVar);
                                bVar2 = eVar.m3398a();
                            } else if (f3 == 1885436268) {
                                charSequence = WebvttCueParser.m3401f(null, p.trim(), Collections.emptyList());
                            }
                        } else {
                            throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
                        }
                    }
                    if (charSequence == null) {
                        charSequence = "";
                    }
                    if (bVar2 != null) {
                        bVar2.f12581a = charSequence;
                        bVar = bVar2.m7456a();
                    } else {
                        Pattern pattern = WebvttCueParser.f20490a;
                        WebvttCueParser.C5402e eVar2 = new WebvttCueParser.C5402e();
                        eVar2.f20505c = charSequence;
                        bVar = eVar2.m3398a().m7456a();
                    }
                    arrayList.add(bVar);
                } else {
                    this.f20469n.m731F(f - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new Mp4WebvttSubtitle(arrayList);
    }
}
