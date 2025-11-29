package com.google.android.exoplayer2.text.p195b;

import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.a */
/* loaded from: classes.dex */
public final class DvbDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private final DvbParser f19241a;

    public DvbDecoder(List<byte[]> list) {
        super("DvbDecoder");
        ParsableByteArray qVar = new ParsableByteArray(list.get(0));
        this.f19241a = new DvbParser(qVar.m22766i(), qVar.m22766i());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public DvbSubtitle mo23613a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f19241a.m23809a();
        }
        return new DvbSubtitle(this.f19241a.m23801a(bArr, i));
    }
}
