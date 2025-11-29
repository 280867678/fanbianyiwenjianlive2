package com.google.android.exoplayer2.text.p175b;

import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.a */
/* loaded from: classes.dex */
public final class DvbDecoder extends SimpleSubtitleDecoder {

    /* renamed from: a */
    private final DvbParser f17215a;

    public DvbDecoder(List<byte[]> list) {
        super("DvbDecoder");
        ParsableByteArray qVar = new ParsableByteArray(list.get(0));
        this.f17215a = new DvbParser(qVar.m20181i(), qVar.m20181i());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public DvbSubtitle mo21028a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f17215a.m21224a();
        }
        return new DvbSubtitle(this.f17215a.m21216a(bArr, i));
    }
}
