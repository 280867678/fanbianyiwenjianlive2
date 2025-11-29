package com.google.android.exoplayer2.text.webvtt;

import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class Mp4WebvttDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public final ParsableByteArray f18366o = new ParsableByteArray();

    public Mp4WebvttDecoder() {
        super("Mp4WebvttDecoder");
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) throws SubtitleDecoderException {
        this.f18366o.m25510a(bArr, i);
        ArrayList arrayList = new ArrayList();
        while (this.f18366o.m25516a() > 0) {
            if (this.f18366o.m25516a() >= 8) {
                int j = this.f18366o.m25494j();
                if (this.f18366o.m25494j() == 1987343459) {
                    arrayList.add(m26688a(this.f18366o, j - 8));
                } else {
                    this.f18366o.m25497g(j - 8);
                }
            } else {
                throw new SubtitleDecoderException("Incomplete Mp4Webvtt Top Level box header found.");
            }
        }
        return new Mp4WebvttSubtitle(arrayList);
    }

    /* renamed from: a */
    public static Cue m26688a(ParsableByteArray parsableByteArray, int i) throws SubtitleDecoderException {
        CharSequence charSequence = null;
        Cue.Builder builder = null;
        while (i > 0) {
            if (i >= 8) {
                int j = parsableByteArray.m25494j();
                int j2 = parsableByteArray.m25494j();
                int i2 = j - 8;
                String a = Util.m25319a(parsableByteArray.m25506c(), parsableByteArray.m25504d(), i2);
                parsableByteArray.m25497g(i2);
                i = (i - 8) - i2;
                if (j2 == 1937011815) {
                    builder = WebvttCueParser.m26644c(a);
                } else if (j2 == 1885436268) {
                    charSequence = WebvttCueParser.m26650a((String) null, a.trim(), Collections.emptyList());
                }
            } else {
                throw new SubtitleDecoderException("Incomplete vtt cue box header found.");
            }
        }
        if (charSequence == null) {
            charSequence = "";
        }
        if (builder != null) {
            return builder.m26970a(charSequence).m26976a();
        }
        return WebvttCueParser.m26656a(charSequence);
    }
}
