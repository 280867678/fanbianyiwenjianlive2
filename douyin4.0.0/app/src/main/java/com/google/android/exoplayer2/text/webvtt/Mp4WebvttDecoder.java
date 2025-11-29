package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import com.google.android.exoplayer2.util.C2855ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.text.webvtt.b */
/* loaded from: classes.dex */
public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final int f19548a = 8;

    /* renamed from: b */
    private static final int f19549b = C2855ab.m22906h("payl");

    /* renamed from: c */
    private static final int f19550c = C2855ab.m22906h("sttg");

    /* renamed from: d */
    private static final int f19551d = C2855ab.m22906h("vttc");

    /* renamed from: e */
    private final ParsableByteArray f19552e = new ParsableByteArray();

    /* renamed from: f */
    private final WebvttCue.C2785a f19553f = new WebvttCue.C2785a();

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public Mp4WebvttSubtitle mo23613a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f19552e.m22780a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f19552e.m22778b() > 0) {
            if (this.f19552e.m22778b() >= 8) {
                int s = this.f19552e.m22756s();
                if (this.f19552e.m22756s() == f19551d) {
                    arrayList.add(m23648a(this.f19552e, this.f19553f, s - 8));
                } else {
                    this.f19552e.m22773d(s - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new Mp4WebvttSubtitle(arrayList);
    }

    /* renamed from: a */
    private static Cue m23648a(ParsableByteArray qVar, WebvttCue.C2785a aVar, int i) throws SubtitleDecoderException {
        aVar.m23645a();
        while (i > 0) {
            if (i >= 8) {
                int s = qVar.m22756s();
                int s2 = qVar.m22756s();
                int i2 = s - 8;
                String a = C2855ab.m22943a(qVar.f20508a, qVar.m22774d(), i2);
                qVar.m22773d(i2);
                i = (i - 8) - i2;
                if (s2 == f19550c) {
                    WebvttCueParser.m23627a(a, aVar);
                } else if (s2 == f19549b) {
                    WebvttCueParser.m23625a((String) null, a.trim(), aVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return aVar.m23639b();
    }
}
