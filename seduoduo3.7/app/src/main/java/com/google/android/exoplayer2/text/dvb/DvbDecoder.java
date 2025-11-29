package com.google.android.exoplayer2.text.dvb;

import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* loaded from: classes.dex */
public final class DvbDecoder extends SimpleSubtitleDecoder {

    /* renamed from: o */
    public final DvbParser f18163o;

    public DvbDecoder(List<byte[]> list) {
        super("DvbDecoder");
        ParsableByteArray parsableByteArray = new ParsableByteArray(list.get(0));
        this.f18163o = new DvbParser(parsableByteArray.m25518C(), parsableByteArray.m25518C());
    }

    @Override // com.google.android.exoplayer2.text.SimpleSubtitleDecoder
    /* renamed from: a */
    public Subtitle mo26623a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f18163o.m26826d();
        }
        return new DvbSubtitle(this.f18163o.m26835a(bArr, i));
    }
}
