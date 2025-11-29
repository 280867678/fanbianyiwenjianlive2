package com.google.android.exoplayer2.extractor.p188ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.ts.u */
/* loaded from: classes.dex */
public interface TsPayloadReader {

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$c */
    /* loaded from: classes.dex */
    public interface AbstractC2562c {
        /* renamed from: a */
        SparseArray<TsPayloadReader> mo25376a();

        /* renamed from: a */
        TsPayloadReader mo25375a(int i, C2561b bVar);
    }

    /* renamed from: a */
    void mo25379a();

    /* renamed from: a */
    void mo25378a(ParsableByteArray qVar, boolean z) throws ParserException;

    /* renamed from: a */
    void mo25377a(TimestampAdjuster yVar, ExtractorOutput gVar, C2563d dVar);

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$b */
    /* loaded from: classes.dex */
    public static final class C2561b {

        /* renamed from: a */
        public final int f17171a;

        /* renamed from: b */
        public final String f17172b;

        /* renamed from: c */
        public final List<C2560a> f17173c;

        /* renamed from: d */
        public final byte[] f17174d;

        public C2561b(int i, String str, List<C2560a> list, byte[] bArr) {
            List<C2560a> list2;
            this.f17171a = i;
            this.f17172b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f17173c = list2;
            this.f17174d = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$a */
    /* loaded from: classes.dex */
    public static final class C2560a {

        /* renamed from: a */
        public final String f17168a;

        /* renamed from: b */
        public final int f17169b;

        /* renamed from: c */
        public final byte[] f17170c;

        public C2560a(String str, int i, byte[] bArr) {
            this.f17168a = str;
            this.f17169b = i;
            this.f17170c = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$d */
    /* loaded from: classes.dex */
    public static final class C2563d {

        /* renamed from: a */
        private static final int f17175a = Integer.MIN_VALUE;

        /* renamed from: b */
        private final String f17176b;

        /* renamed from: c */
        private final int f17177c;

        /* renamed from: d */
        private final int f17178d;

        /* renamed from: e */
        private int f17179e;

        /* renamed from: f */
        private String f17180f;

        public C2563d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public C2563d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + "/";
            } else {
                str = "";
            }
            this.f17176b = str;
            this.f17177c = i2;
            this.f17178d = i3;
            this.f17179e = Integer.MIN_VALUE;
        }

        /* renamed from: a */
        public void m25374a() {
            int i = this.f17179e;
            this.f17179e = i == Integer.MIN_VALUE ? this.f17177c : i + this.f17178d;
            this.f17180f = this.f17176b + this.f17179e;
        }

        /* renamed from: b */
        public int m25373b() {
            m25371d();
            return this.f17179e;
        }

        /* renamed from: c */
        public String m25372c() {
            m25371d();
            return this.f17180f;
        }

        /* renamed from: d */
        private void m25371d() {
            if (this.f17179e == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }
}
