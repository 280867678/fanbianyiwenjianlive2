package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.upstream.q */
/* loaded from: classes4.dex */
public final class C6795q implements AbstractC6782h {

    /* renamed from: a */
    public static final C6795q f22436a = new C6795q();

    /* renamed from: b */
    public static final AbstractC6782h.AbstractC6783a f22437b = new AbstractC6782h.AbstractC6783a() { // from class: com.google.android.exoplayer2.upstream.q.1
        @Override // com.google.android.exoplayer2.upstream.AbstractC6782h.AbstractC6783a
        /* renamed from: a */
        public AbstractC6782h mo47852a() {
            return new C6795q();
        }
    };

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public void mo47850a() throws IOException {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: b */
    public Uri mo47847b() {
        return null;
    }

    private C6795q() {
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public long mo47849a(C6785j jVar) throws IOException {
        throw new IOException("Dummy source");
    }

    @Override // com.google.android.exoplayer2.upstream.AbstractC6782h
    /* renamed from: a */
    public int mo47848a(byte[] bArr, int i, int i2) throws IOException {
        throw new UnsupportedOperationException();
    }
}
