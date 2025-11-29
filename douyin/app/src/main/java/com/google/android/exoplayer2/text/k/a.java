package com.google.android.exoplayer2.text.k;

import com.google.android.exoplayer2.util.q;
import java.util.List;

/* compiled from: DvbDecoder.java */
/* loaded from: classes.dex */
public final class a extends com.google.android.exoplayer2.text.a {
    private final b o;

    public a(List<byte[]> list) {
        super("DvbDecoder");
        q qVar = new q(list.get(0));
        this.o = new b(qVar.D(), qVar.D());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.text.a
    public c a(byte[] bArr, int i, boolean z) {
        if (z) {
            this.o.a();
        }
        return new c(this.o.a(bArr, i));
    }
}
