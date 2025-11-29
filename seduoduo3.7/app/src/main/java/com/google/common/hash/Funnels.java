package com.google.common.hash;

import com.google.common.annotations.Beta;
import java.io.OutputStream;
import java.io.Serializable;
import java.nio.charset.Charset;

@Beta
/* loaded from: classes2.dex */
public final class Funnels {

    /* loaded from: classes2.dex */
    private enum ByteArrayFunnel implements Funnel<byte[]> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.byteArrayFunnel()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17369a(byte[] bArr, PrimitiveSink primitiveSink) {
            primitiveSink.mo17311a(bArr);
        }
    }

    /* loaded from: classes2.dex */
    private enum IntegerFunnel implements Funnel<Integer> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.integerFunnel()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17369a(Integer num, PrimitiveSink primitiveSink) {
            primitiveSink.mo17315a(num.intValue());
        }
    }

    /* loaded from: classes2.dex */
    private enum LongFunnel implements Funnel<Long> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.longFunnel()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17369a(Long l, PrimitiveSink primitiveSink) {
            primitiveSink.mo17314a(l.longValue());
        }
    }

    /* loaded from: classes2.dex */
    private static class SequentialFunnel<E> implements Funnel<Iterable<? extends E>>, Serializable {

        /* renamed from: a */
        public final Funnel<E> f25854a;

        @Override // com.google.common.hash.Funnel
        /* renamed from: a */
        public /* bridge */ /* synthetic */ void mo17369a(Object obj, PrimitiveSink primitiveSink) {
            m17372a((Iterable) ((Iterable) obj), primitiveSink);
        }

        public boolean equals(Object obj) {
            if (obj instanceof SequentialFunnel) {
                return this.f25854a.equals(((SequentialFunnel) obj).f25854a);
            }
            return false;
        }

        public int hashCode() {
            return SequentialFunnel.class.hashCode() ^ this.f25854a.hashCode();
        }

        public String toString() {
            return "Funnels.sequentialFunnel(" + this.f25854a + ")";
        }

        /* renamed from: a */
        public void m17372a(Iterable<? extends E> iterable, PrimitiveSink primitiveSink) {
            for (E e : iterable) {
                this.f25854a.mo17369a(e, primitiveSink);
            }
        }
    }

    /* loaded from: classes2.dex */
    private static class SinkAsStream extends OutputStream {

        /* renamed from: a */
        public final PrimitiveSink f25855a;

        public String toString() {
            return "Funnels.asOutputStream(" + this.f25855a + ")";
        }

        @Override // java.io.OutputStream
        public void write(int i) {
            this.f25855a.mo17316a((byte) i);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr) {
            this.f25855a.mo17311a(bArr);
        }

        @Override // java.io.OutputStream
        public void write(byte[] bArr, int i, int i2) {
            this.f25855a.mo17310a(bArr, i, i2);
        }
    }

    /* loaded from: classes2.dex */
    private static class StringCharsetFunnel implements Funnel<CharSequence>, Serializable {

        /* renamed from: a */
        public final Charset f25856a;

        /* loaded from: classes2.dex */
        private static class SerializedForm implements Serializable {
        }

        public boolean equals(Object obj) {
            if (obj instanceof StringCharsetFunnel) {
                return this.f25856a.equals(((StringCharsetFunnel) obj).f25856a);
            }
            return false;
        }

        public int hashCode() {
            return StringCharsetFunnel.class.hashCode() ^ this.f25856a.hashCode();
        }

        public String toString() {
            return "Funnels.stringFunnel(" + this.f25856a.name() + ")";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17369a(CharSequence charSequence, PrimitiveSink primitiveSink) {
            primitiveSink.mo17312a(charSequence, this.f25856a);
        }
    }

    /* loaded from: classes2.dex */
    private enum UnencodedCharsFunnel implements Funnel<CharSequence> {
        INSTANCE;

        @Override // java.lang.Enum
        public String toString() {
            return "Funnels.unencodedCharsFunnel()";
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo17369a(CharSequence charSequence, PrimitiveSink primitiveSink) {
            primitiveSink.mo17313a(charSequence);
        }
    }
}
