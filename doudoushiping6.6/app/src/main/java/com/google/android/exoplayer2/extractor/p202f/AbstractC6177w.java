package com.google.android.exoplayer2.extractor.p202f;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.AbstractC6187g;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6836r;
import java.util.Collections;
import java.util.List;

/* renamed from: com.google.android.exoplayer2.extractor.f.w */
/* loaded from: classes4.dex */
public interface AbstractC6177w {

    /* renamed from: com.google.android.exoplayer2.extractor.f.w$c */
    /* loaded from: classes4.dex */
    public interface AbstractC6180c {
        /* renamed from: a */
        SparseArray<AbstractC6177w> mo50328a();

        /* renamed from: a */
        AbstractC6177w mo50327a(int i, C6179b bVar);
    }

    /* renamed from: a */
    void mo50331a();

    /* renamed from: a */
    void mo50330a(C6809aa aaVar, AbstractC6187g gVar, C6181d dVar);

    /* renamed from: a */
    void mo50329a(C6836r rVar, boolean z) throws ParserException;

    /* renamed from: com.google.android.exoplayer2.extractor.f.w$b */
    /* loaded from: classes4.dex */
    public static final class C6179b {

        /* renamed from: a */
        public final int f18852a;

        /* renamed from: b */
        public final String f18853b;

        /* renamed from: c */
        public final List<C6178a> f18854c;

        /* renamed from: d */
        public final byte[] f18855d;

        public C6179b(int i, String str, List<C6178a> list, byte[] bArr) {
            List<C6178a> list2;
            this.f18852a = i;
            this.f18853b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f18854c = list2;
            this.f18855d = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.f.w$a */
    /* loaded from: classes4.dex */
    public static final class C6178a {

        /* renamed from: a */
        public final String f18849a;

        /* renamed from: b */
        public final int f18850b;

        /* renamed from: c */
        public final byte[] f18851c;

        public C6178a(String str, int i, byte[] bArr) {
            this.f18849a = str;
            this.f18850b = i;
            this.f18851c = bArr;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.f.w$d */
    /* loaded from: classes4.dex */
    public static final class C6181d {

        /* renamed from: a */
        private static final int f18856a = Integer.MIN_VALUE;

        /* renamed from: b */
        private final String f18857b;

        /* renamed from: c */
        private final int f18858c;

        /* renamed from: d */
        private final int f18859d;

        /* renamed from: e */
        private int f18860e;

        /* renamed from: f */
        private String f18861f;

        public C6181d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        public C6181d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + "/";
            } else {
                str = "";
            }
            this.f18857b = str;
            this.f18858c = i2;
            this.f18859d = i3;
            this.f18860e = Integer.MIN_VALUE;
        }

        /* renamed from: a */
        public void m50326a() {
            int i = this.f18860e;
            this.f18860e = i == Integer.MIN_VALUE ? this.f18858c : i + this.f18859d;
            this.f18861f = this.f18857b + this.f18860e;
        }

        /* renamed from: b */
        public int m50325b() {
            m50323d();
            return this.f18860e;
        }

        /* renamed from: c */
        public String m50324c() {
            m50323d();
            return this.f18861f;
        }

        /* renamed from: d */
        private void m50323d() {
            if (this.f18860e == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }
    }
}
