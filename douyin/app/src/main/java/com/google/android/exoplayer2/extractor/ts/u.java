package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.e0.g;
import com.google.android.exoplayer2.util.q;
import com.google.android.exoplayer2.util.y;
import java.util.Collections;
import java.util.List;

/* compiled from: TsPayloadReader.java */
/* loaded from: classes.dex */
public interface u {

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final String f4910a;

        /* renamed from: b  reason: collision with root package name */
        public final int f4911b;

        /* renamed from: c  reason: collision with root package name */
        public final byte[] f4912c;

        public a(String str, int i, byte[] bArr) {
            this.f4910a = str;
            this.f4911b = i;
            this.f4912c = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a  reason: collision with root package name */
        public final int f4913a;

        /* renamed from: b  reason: collision with root package name */
        public final String f4914b;

        /* renamed from: c  reason: collision with root package name */
        public final List<a> f4915c;

        /* renamed from: d  reason: collision with root package name */
        public final byte[] f4916d;

        public b(int i, String str, List<a> list, byte[] bArr) {
            List<a> list2;
            this.f4913a = i;
            this.f4914b = str;
            if (list == null) {
                list2 = Collections.emptyList();
            } else {
                list2 = Collections.unmodifiableList(list);
            }
            this.f4915c = list2;
            this.f4916d = bArr;
        }
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public interface c {
        SparseArray<u> a();

        u a(int i, b bVar);
    }

    /* compiled from: TsPayloadReader.java */
    /* loaded from: classes.dex */
    public static final class d {
        private static final int f = Integer.MIN_VALUE;

        /* renamed from: a  reason: collision with root package name */
        private final String f4917a;

        /* renamed from: b  reason: collision with root package name */
        private final int f4918b;

        /* renamed from: c  reason: collision with root package name */
        private final int f4919c;

        /* renamed from: d  reason: collision with root package name */
        private int f4920d;
        private String e;

        public d(int i, int i2) {
            this(Integer.MIN_VALUE, i, i2);
        }

        private void d() {
            if (this.f4920d == Integer.MIN_VALUE) {
                throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
            }
        }

        public void a() {
            int i = this.f4920d;
            this.f4920d = i == Integer.MIN_VALUE ? this.f4918b : i + this.f4919c;
            this.e = this.f4917a + this.f4920d;
        }

        public String b() {
            d();
            return this.e;
        }

        public int c() {
            d();
            return this.f4920d;
        }

        public d(int i, int i2, int i3) {
            String str;
            if (i != Integer.MIN_VALUE) {
                str = i + "/";
            } else {
                str = "";
            }
            this.f4917a = str;
            this.f4918b = i2;
            this.f4919c = i3;
            this.f4920d = Integer.MIN_VALUE;
        }
    }

    void a();

    void a(q qVar, boolean z) throws ParserException;

    void a(y yVar, g gVar, d dVar);
}
