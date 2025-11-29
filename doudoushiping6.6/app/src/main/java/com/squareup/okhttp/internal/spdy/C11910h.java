package com.squareup.okhttp.internal.spdy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import okio.AbstractC20178e;
import okio.AbstractC20181h;
import okio.ByteString;
import okio.C20173c;
import okio.C20187n;
import okio.C20188o;

/* renamed from: com.squareup.okhttp.internal.spdy.h */
/* loaded from: classes5.dex */
class C11910h {

    /* renamed from: a */
    private final C20187n f40485a;

    /* renamed from: b */
    private int f40486b;

    /* renamed from: c */
    private final AbstractC20178e f40487c;

    /* renamed from: a */
    static /* synthetic */ int m32279a(C11910h hVar, long j) {
        int i = (int) (hVar.f40486b - j);
        hVar.f40486b = i;
        return i;
    }

    public C11910h(AbstractC20178e eVar) {
        this.f40485a = new C20187n(new AbstractC20181h(eVar) { // from class: com.squareup.okhttp.internal.spdy.h.1
            @Override // okio.AbstractC20181h, okio.AbstractC20204w
            /* renamed from: b */
            public long mo345b(C20173c cVar, long j) throws IOException {
                if (C11910h.this.f40486b == 0) {
                    return -1L;
                }
                long b = super.mo345b(cVar, Math.min(j, C11910h.this.f40486b));
                if (b == -1) {
                    return -1L;
                }
                C11910h.m32279a(C11910h.this, b);
                return b;
            }
        }, new Inflater() { // from class: com.squareup.okhttp.internal.spdy.h.2
            @Override // java.util.zip.Inflater
            public int inflate(byte[] bArr, int i, int i2) throws DataFormatException {
                int inflate = super.inflate(bArr, i, i2);
                if (inflate != 0 || !needsDictionary()) {
                    return inflate;
                }
                setDictionary(C11917l.f40528m);
                return super.inflate(bArr, i, i2);
            }
        });
        this.f40487c = C20188o.m7401a(this.f40485a);
    }

    /* renamed from: a */
    public List<C11897c> m32281a(int i) throws IOException {
        this.f40486b += i;
        int k = this.f40487c.mo7336k();
        if (k < 0) {
            throw new IOException("numberOfPairs < 0: " + k);
        } else if (k <= 1024) {
            ArrayList arrayList = new ArrayList(k);
            for (int i2 = 0; i2 < k; i2++) {
                ByteString asciiLowercase = m32278b().toAsciiLowercase();
                ByteString b = m32278b();
                if (asciiLowercase.size() != 0) {
                    arrayList.add(new C11897c(asciiLowercase, b));
                } else {
                    throw new IOException("name.size == 0");
                }
            }
            m32277c();
            return arrayList;
        } else {
            throw new IOException("numberOfPairs > 1024: " + k);
        }
    }

    /* renamed from: b */
    private ByteString m32278b() throws IOException {
        return this.f40487c.mo7345d(this.f40487c.mo7336k());
    }

    /* renamed from: c */
    private void m32277c() throws IOException {
        if (this.f40486b > 0) {
            this.f40485a.m7413a();
            if (this.f40486b != 0) {
                throw new IOException("compressedLimit > 0: " + this.f40486b);
            }
        }
    }

    /* renamed from: a */
    public void m32282a() throws IOException {
        this.f40487c.close();
    }
}
