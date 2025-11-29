package com.google.android.exoplayer2.extractor.p168ts;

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
    public interface AbstractC2200c {
        /* renamed from: a */
        SparseArray<TsPayloadReader> mo22791a();

        /* renamed from: a */
        TsPayloadReader mo22790a(int i, C2199b bVar);
    }

    /* renamed from: a */
    void mo22794a();

    /* renamed from: a */
    void mo22793a(ParsableByteArray qVar, boolean z) throws ParserException;

    /* renamed from: a */
    void mo22792a(TimestampAdjuster yVar, ExtractorOutput gVar, C2201d dVar);

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$b */
    /* loaded from: classes.dex */
    public static final class C2199b {

        /* renamed from: a */
        public final int f15145a;

        /* renamed from: b */
        public final String f15146b;

        /* renamed from: c */
        public final List<C2198a> f15147c;

        /* renamed from: d */
        public final byte[] f15148d;

        public C2199b(int i, String str, List<C2198a> list, byte[] bArr) {
            List<C2198a> list2;
            this.f15145a = i;
            this.f15146b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f15147c = list2;
            this.f15148d = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$a */
    /* loaded from: classes.dex */
    public static final class C2198a {

        /* renamed from: a */
        public final String f15142a;

        /* renamed from: b */
        public final int f15143b;

        /* renamed from: c */
        public final byte[] f15144c;

        public C2198a(String str, int i, byte[] bArr) {
            this.f15142a = str;
            this.f15143b = i;
            this.f15144c = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* renamed from: com.google.android.exoplayer2.extractor.ts.u$d */
    /* loaded from: classes.dex */
    public static final class C2201d {

        /* renamed from: a */
        private static final int f15149a = Integer.MIN_VALUE;

        /* renamed from: b */
        private final String f15150b;

        /* renamed from: c */
        private final int f15151c;

        /* renamed from: d */
        private final int f15152d;

        /* renamed from: e */
        private int f15153e;

        /* renamed from: f */
        private String f15154f;

        public C2201d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public C2201d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + "/";
            } else {
                str = "";
            }
            this.f15150b = str;
            this.f15151c = i2;
            this.f15152d = i3;
            this.f15153e = Integer.MIN_VALUE;
        }

        /* renamed from: a */
        public void m22789a() {
            int i = this.f15153e;
            this.f15153e = i == Integer.MIN_VALUE ? this.f15151c : i + this.f15152d;
            this.f15154f = this.f15150b + this.f15153e;
        }

        /* renamed from: b */
        public int m22788b() {
            m22786d();
            return this.f15153e;
        }

        /* renamed from: c */
        public String m22787c() {
            m22786d();
            return this.f15154f;
        }

        /* renamed from: d */
        private void m22786d() {
            if (this.f15153e == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }
}
