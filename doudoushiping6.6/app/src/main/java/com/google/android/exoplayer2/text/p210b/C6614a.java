package com.google.android.exoplayer2.text.p210b;

import com.google.android.exoplayer2.text.AbstractC6625c;
import com.google.android.exoplayer2.util.C6836r;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.text.b.a */
/* loaded from: classes4.dex */
public final class C6614a extends AbstractC6625c {

    /* renamed from: a */
    private final C6615b f21356a;

    public C6614a(List<byte[]> list) {
        super("DvbDecoder");
        C6836r rVar = new C6836r(list.get(0));
        this.f21356a = new C6615b(rVar.m47587i(), rVar.m47587i());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: b */
    public C6624c mo48463a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.f21356a.m48658a();
        }
        return new C6624c(this.f21356a.m48650a(bArr, i));
    }
}
