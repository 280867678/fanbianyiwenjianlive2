package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.webvtt.WebvttCue;
import com.google.android.exoplayer2.util.C2493ab;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.Collections;

/* renamed from: com.google.android.exoplayer2.text.webvtt.b */
/* loaded from: classes.dex */
public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private static final int f17522a = 8;

    /* renamed from: b */
    private static final int f17523b = C2493ab.m20321h("payl");

    /* renamed from: c */
    private static final int f17524c = C2493ab.m20321h("sttg");

    /* renamed from: d */
    private static final int f17525d = C2493ab.m20321h("vttc");

    /* renamed from: e */
    private final ParsableByteArray f17526e = new ParsableByteArray();

    /* renamed from: f */
    private final WebvttCue.C2423a f17527f = new WebvttCue.C2423a();

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public Mp4WebvttSubtitle mo21028a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f17526e.m20195a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f17526e.m20193b() > 0) {
            if (this.f17526e.m20193b() >= 8) {
                int s = this.f17526e.m20171s();
                if (this.f17526e.m20171s() == f17525d) {
                    arrayList.add(m21063a(this.f17526e, this.f17527f, s - 8));
                } else {
                    this.f17526e.m20188d(s - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new Mp4WebvttSubtitle(arrayList);
    }

    /* renamed from: a */
    private static Cue m21063a(ParsableByteArray qVar, WebvttCue.C2423a aVar, int i) throws SubtitleDecoderException {
        aVar.m21060a();
        while (i > 0) {
            if (i >= 8) {
                int s = qVar.m20171s();
                int s2 = qVar.m20171s();
                int i2 = s - 8;
                String a = C2493ab.m20358a(qVar.f18482a, qVar.m20189d(), i2);
                qVar.m20188d(i2);
                i = (i - 8) - i2;
                if (s2 == f17524c) {
                    WebvttCueParser.m21042a(a, aVar);
                } else if (s2 == f17523b) {
                    WebvttCueParser.m21040a((String) null, a.trim(), aVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return aVar.m21054b();
    }
}
