package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.extractor.m */
/* loaded from: classes.dex */
public interface SeekMap {
    /* renamed from: a */
    boolean mo22955a();

    /* renamed from: b */
    long mo22946b();

    /* renamed from: b */
    C2158a mo22944b(long j);

    /* compiled from: SeekMap.java */
    /* renamed from: com.google.android.exoplayer2.extractor.m$b */
    /* loaded from: classes.dex */
    public static final class C2159b implements SeekMap {

        /* renamed from: a */
        private final long f14104a;

        /* renamed from: b */
        private final C2158a f14105b;

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: a */
        public boolean mo22955a() {
            return false;
        }

        public C2159b(long j) {
            this(j, 0L);
        }

        public C2159b(long j, long j2) {
            this.f14104a = j;
            this.f14105b = new C2158a(j2 == 0 ? SeekPoint.f14750a : new SeekPoint(0L, j2));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public long mo22946b() {
            return this.f14104a;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public C2158a mo22944b(long j) {
            return this.f14105b;
        }
    }

    /* compiled from: SeekMap.java */
    /* renamed from: com.google.android.exoplayer2.extractor.m$a */
    /* loaded from: classes.dex */
    public static final class C2158a {

        /* renamed from: a */
        public final SeekPoint f14102a;

        /* renamed from: b */
        public final SeekPoint f14103b;

        public C2158a(SeekPoint nVar) {
            this(nVar, nVar);
        }

        public C2158a(SeekPoint nVar, SeekPoint nVar2) {
            this.f14102a = (SeekPoint) Assertions.m20406a(nVar);
            this.f14103b = (SeekPoint) Assertions.m20406a(nVar2);
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f14102a);
            if (this.f14102a.equals(this.f14103b)) {
                str = "";
            } else {
                str = ", " + this.f14103b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C2158a aVar = (C2158a) obj;
            return this.f14102a.equals(aVar.f14102a) && this.f14103b.equals(aVar.f14103b);
        }

        public int hashCode() {
            return (this.f14102a.hashCode() * 31) + this.f14103b.hashCode();
        }
    }
}
