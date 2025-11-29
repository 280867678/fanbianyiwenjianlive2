package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.text.a;
import com.google.android.exoplayer2.text.webvtt.d;
import com.google.android.exoplayer2.util.b0;
import com.google.android.exoplayer2.util.q;
import java.util.ArrayList;
import java.util.Collections;

/* compiled from: Mp4WebvttDecoder.java */
/* loaded from: classes.dex */
public final class b extends a {
    private static final int q = 8;
    private static final int r = b0.d("payl");
    private static final int s = b0.d("sttg");
    private static final int t = b0.d("vttc");
    private final q o = new q();
    private final d.b p = new d.b();

    public b() {
        super("Mp4WebvttDecoder");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.text.a
    public c a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.o.a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.o.a() > 0) {
            if (this.o.a() >= 8) {
                int i2 = this.o.i();
                if (this.o.i() == t) {
                    arrayList.add(a(this.o, this.p, i2 - 8));
                } else {
                    this.o.f(i2 - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new c(arrayList);
    }

    private static Cue a(q qVar, d.b bVar, int i) throws SubtitleDecoderException {
        bVar.b();
        while (i > 0) {
            if (i >= 8) {
                int i2 = qVar.i();
                int i3 = qVar.i();
                int i4 = i2 - 8;
                String a2 = b0.a(qVar.f5683a, qVar.c(), i4);
                qVar.f(i4);
                i = (i - 8) - i4;
                if (i3 == s) {
                    e.a(a2, bVar);
                } else if (i3 == r) {
                    e.a((String) null, a2.trim(), bVar, Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        return bVar.a();
    }
}
