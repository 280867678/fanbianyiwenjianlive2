package com.google.common.p339io;

import com.google.common.annotations.GwtIncompatible;
import com.google.common.base.Ascii;
import com.google.common.base.Preconditions;
import com.google.common.base.Splitter;
import com.google.common.collect.AbstractIterator;
import java.io.IOException;
import java.io.InputStream;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.Iterator;

@GwtIncompatible
/* renamed from: com.google.common.io.CharSource */
/* loaded from: classes2.dex */
public abstract class CharSource {

    /* renamed from: com.google.common.io.CharSource$AsByteSource */
    /* loaded from: classes2.dex */
    private final class AsByteSource extends ByteSource {

        /* renamed from: a */
        public final Charset f25994a;
        public final /* synthetic */ CharSource this$0;

        @Override // com.google.common.p339io.ByteSource
        /* renamed from: a */
        public InputStream mo17246a() throws IOException {
            return new ReaderInputStream(this.this$0.mo17274a(), this.f25994a, 8192);
        }

        public String toString() {
            return this.this$0.toString() + ".asByteSource(" + this.f25994a + ")";
        }
    }

    /* renamed from: com.google.common.io.CharSource$CharSequenceCharSource */
    /* loaded from: classes2.dex */
    private static class CharSequenceCharSource extends CharSource {

        /* renamed from: a */
        public static final Splitter f25995a = Splitter.m18978b("\r\n|\n|\r");

        /* renamed from: b */
        public final CharSequence f25996b;

        /* renamed from: com.google.common.io.CharSource$CharSequenceCharSource$1 */
        /* loaded from: classes2.dex */
        public class C38201 extends AbstractIterator<String> {

            /* renamed from: c */
            public Iterator<String> f25997c;

            @Override // com.google.common.collect.AbstractIterator
            /* renamed from: a  reason: avoid collision after fix types in other method */
            public String mo17275a() {
                if (this.f25997c.hasNext()) {
                    String next = this.f25997c.next();
                    if (this.f25997c.hasNext() || !next.isEmpty()) {
                        return next;
                    }
                }
                return m18746c();
            }
        }

        public CharSequenceCharSource(CharSequence charSequence) {
            Preconditions.m19035a(charSequence);
            this.f25996b = charSequence;
        }

        @Override // com.google.common.p339io.CharSource
        /* renamed from: a */
        public Reader mo17274a() {
            return new CharSequenceReader(this.f25996b);
        }

        public String toString() {
            return "CharSource.wrap(" + Ascii.m19142a(this.f25996b, 30, "...") + ")";
        }
    }

    /* renamed from: com.google.common.io.CharSource$ConcatenatedCharSource */
    /* loaded from: classes2.dex */
    private static final class ConcatenatedCharSource extends CharSource {

        /* renamed from: a */
        public final Iterable<? extends CharSource> f25998a;

        @Override // com.google.common.p339io.CharSource
        /* renamed from: a */
        public Reader mo17274a() throws IOException {
            return new MultiReader(this.f25998a.iterator());
        }

        public String toString() {
            return "CharSource.concat(" + this.f25998a + ")";
        }
    }

    /* renamed from: com.google.common.io.CharSource$EmptyCharSource */
    /* loaded from: classes2.dex */
    private static final class EmptyCharSource extends StringCharSource {

        /* renamed from: c */
        public static final EmptyCharSource f25999c = new EmptyCharSource();

        public EmptyCharSource() {
            super("");
        }

        @Override // com.google.common.p339io.CharSource.CharSequenceCharSource
        public String toString() {
            return "CharSource.empty()";
        }
    }

    /* renamed from: com.google.common.io.CharSource$StringCharSource */
    /* loaded from: classes2.dex */
    private static class StringCharSource extends CharSequenceCharSource {
        public StringCharSource(String str) {
            super(str);
        }

        @Override // com.google.common.p339io.CharSource.CharSequenceCharSource, com.google.common.p339io.CharSource
        /* renamed from: a */
        public Reader mo17274a() {
            return new StringReader((String) this.f25996b);
        }
    }

    /* renamed from: a */
    public abstract Reader mo17274a() throws IOException;
}
