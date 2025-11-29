package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Ascii;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.nio.charset.Charset;

@GwtIncompatible
/* renamed from: com.google.common.io.ByteSource */
/* loaded from: classes2.dex */
public abstract class ByteSource {

    /* renamed from: com.google.common.io.ByteSource$AsCharSource */
    /* loaded from: classes2.dex */
    class AsCharSource extends CharSource {

        /* renamed from: a */
        public final Charset f25978a;
        public final /* synthetic */ ByteSource this$0;

        @Override // com.google.common.p339io.CharSource
        /* renamed from: a */
        public Reader mo17274a() throws IOException {
            return new InputStreamReader(this.this$0.mo17246a(), this.f25978a);
        }

        public String toString() {
            return this.this$0.toString() + ".asCharSource(" + this.f25978a + ")";
        }
    }

    /* renamed from: com.google.common.io.ByteSource$ByteArrayByteSource */
    /* loaded from: classes2.dex */
    private static class ByteArrayByteSource extends ByteSource {

        /* renamed from: a */
        public final byte[] f25979a;

        /* renamed from: b */
        public final int f25980b;

        /* renamed from: c */
        public final int f25981c;

        public ByteArrayByteSource(byte[] bArr) {
            this(bArr, 0, bArr.length);
        }

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() {
            return new ByteArrayInputStream(this.f25979a, this.f25980b, this.f25981c);
        }

        public String toString() {
            return "ByteSource.wrap(" + Ascii.m19142a(BaseEncoding.m17299a().m17296a(this.f25979a, this.f25980b, this.f25981c), 30, "...") + ")";
        }

        public ByteArrayByteSource(byte[] bArr, int i, int i2) {
            this.f25979a = bArr;
            this.f25980b = i;
            this.f25981c = i2;
        }
    }

    /* renamed from: com.google.common.io.ByteSource$ConcatenatedByteSource */
    /* loaded from: classes2.dex */
    private static final class ConcatenatedByteSource extends ByteSource {

        /* renamed from: a */
        public final Iterable<? extends ByteSource> f25982a;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return new MultiInputStream(this.f25982a.iterator());
        }

        public String toString() {
            return "ByteSource.concat(" + this.f25982a + ")";
        }
    }

    /* renamed from: com.google.common.io.ByteSource$EmptyByteSource */
    /* loaded from: classes2.dex */
    private static final class EmptyByteSource extends ByteArrayByteSource {

        /* renamed from: d */
        public static final EmptyByteSource f25983d = new EmptyByteSource();

        public EmptyByteSource() {
            super(new byte[0]);
        }

        @Override // com.google.common.p339io.ByteSource.ByteArrayByteSource
        public String toString() {
            return "ByteSource.empty()";
        }
    }

    /* renamed from: com.google.common.io.ByteSource$SlicedByteSource */
    /* loaded from: classes2.dex */
    private final class SlicedByteSource extends ByteSource {

        /* renamed from: a */
        public final long f25984a;

        /* renamed from: b */
        public final long f25985b;
        public final /* synthetic */ ByteSource this$0;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return m17286a(this.this$0.mo17246a());
        }

        public String toString() {
            return this.this$0.toString() + ".slice(" + this.f25984a + ", " + this.f25985b + ")";
        }

        /* renamed from: a */
        public final InputStream m17286a(InputStream inputStream) throws IOException {
            Closer a;
            long j = this.f25984a;
            if (j > 0) {
                try {
                    if (ByteStreams.m17279c(inputStream, j) < this.f25984a) {
                        inputStream.close();
                        return new ByteArrayInputStream(new byte[0]);
                    }
                } finally {
                    try {
                        throw a.m17271a(th);
                    } catch (Throwable th) {
                    }
                }
            }
            return ByteStreams.m17284a(inputStream, this.f25985b);
        }
    }

    /* renamed from: a */
    public abstract InputStream mo17246a() throws IOException;
}
