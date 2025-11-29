package com.fasterxml.jackson.core.format;

import com.fasterxml.jackson.core.JsonFactory;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: com.fasterxml.jackson.core.format.c */
/* loaded from: classes3.dex */
public interface AbstractC4809c {
    /* renamed from: a */
    boolean mo54134a() throws IOException;

    /* renamed from: b */
    byte mo54132b() throws IOException;

    /* renamed from: c */
    void mo54131c();

    /* renamed from: com.fasterxml.jackson.core.format.c$a */
    /* loaded from: classes4.dex */
    public static class C4810a implements AbstractC4809c {

        /* renamed from: a */
        protected final InputStream f14352a;

        /* renamed from: b */
        protected final byte[] f14353b;

        /* renamed from: c */
        protected final int f14354c;

        /* renamed from: d */
        protected int f14355d;

        /* renamed from: e */
        protected int f14356e;

        public C4810a(InputStream inputStream, byte[] bArr) {
            this.f14352a = inputStream;
            this.f14353b = bArr;
            this.f14354c = 0;
            this.f14356e = 0;
            this.f14355d = 0;
        }

        public C4810a(byte[] bArr) {
            this.f14352a = null;
            this.f14353b = bArr;
            this.f14354c = 0;
            this.f14355d = bArr.length;
        }

        public C4810a(byte[] bArr, int i, int i2) {
            this.f14352a = null;
            this.f14353b = bArr;
            this.f14356e = i;
            this.f14354c = i;
            this.f14355d = i + i2;
        }

        @Override // com.fasterxml.jackson.core.format.AbstractC4809c
        /* renamed from: a */
        public boolean mo54134a() throws IOException {
            int read;
            int i = this.f14356e;
            if (i < this.f14355d) {
                return true;
            }
            InputStream inputStream = this.f14352a;
            if (inputStream == null) {
                return false;
            }
            byte[] bArr = this.f14353b;
            int length = bArr.length - i;
            if (length < 1 || (read = inputStream.read(bArr, i, length)) <= 0) {
                return false;
            }
            this.f14355d += read;
            return true;
        }

        @Override // com.fasterxml.jackson.core.format.AbstractC4809c
        /* renamed from: b */
        public byte mo54132b() throws IOException {
            if (this.f14356e < this.f14355d || mo54134a()) {
                byte[] bArr = this.f14353b;
                int i = this.f14356e;
                this.f14356e = i + 1;
                return bArr[i];
            }
            throw new EOFException("Failed auto-detect: could not read more than " + this.f14356e + " bytes (max buffer size: " + this.f14353b.length + ")");
        }

        @Override // com.fasterxml.jackson.core.format.AbstractC4809c
        /* renamed from: c */
        public void mo54131c() {
            this.f14356e = this.f14354c;
        }

        /* renamed from: a */
        public C4808b m54133a(JsonFactory jsonFactory, MatchStrength matchStrength) {
            InputStream inputStream = this.f14352a;
            byte[] bArr = this.f14353b;
            int i = this.f14354c;
            return new C4808b(inputStream, bArr, i, this.f14355d - i, jsonFactory, matchStrength);
        }
    }
}
