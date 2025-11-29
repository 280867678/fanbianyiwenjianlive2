package com.google.android.exoplayer2.extractor;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6234o;
import com.google.android.exoplayer2.util.C6836r;
import java.io.EOFException;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.extractor.d */
/* loaded from: classes4.dex */
public final class C6114d implements AbstractC6234o {
    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public void mo48812a(long j, int i, int i2, int i3, AbstractC6234o.C6235a aVar) {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public void mo48808a(Format format) {
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public int mo48805a(AbstractC6140f fVar, int i, boolean z) throws IOException, InterruptedException {
        int a = fVar.mo50446a(i);
        if (a != -1) {
            return a;
        }
        if (z) {
            return -1;
        }
        throw new EOFException();
    }

    @Override // com.google.android.exoplayer2.extractor.AbstractC6234o
    /* renamed from: a */
    public void mo48801a(C6836r rVar, int i) {
        rVar.m47594d(i);
    }
}
