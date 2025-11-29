package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* renamed from: com.google.android.exoplayer2.extractor.m */
/* loaded from: classes.dex */
public interface SeekMap {
    /* renamed from: a */
    boolean mo25540a();

    /* renamed from: b */
    long mo25531b();

    /* renamed from: b */
    C2520a mo25529b(long j);

    /* compiled from: SeekMap.java */
    /* renamed from: com.google.android.exoplayer2.extractor.m$b */
    /* loaded from: classes.dex */
    public static final class C2521b implements SeekMap {

        /* renamed from: a */
        private final long f16130a;

        /* renamed from: b */
        private final C2520a f16131b;

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: a */
        public boolean mo25540a() {
            return false;
        }

        public C2521b(long j) {
            this(j, 0L);
        }

        public C2521b(long j, long j2) {
            this.f16130a = j;
            this.f16131b = new C2520a(j2 == 0 ? SeekPoint.f16776a : new SeekPoint(0L, j2));
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public long mo25531b() {
            return this.f16130a;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public C2520a mo25529b(long j) {
            return this.f16131b;
        }
    }

    /* compiled from: SeekMap.java */
    /* renamed from: com.google.android.exoplayer2.extractor.m$a */
    /* loaded from: classes.dex */
    public static final class C2520a {

        /* renamed from: a */
        public final SeekPoint f16128a;

        /* renamed from: b */
        public final SeekPoint f16129b;

        public C2520a(SeekPoint nVar) {
            this(nVar, nVar);
        }

        public C2520a(SeekPoint nVar, SeekPoint nVar2) {
            this.f16128a = (SeekPoint) Assertions.m22991a(nVar);
            this.f16129b = (SeekPoint) Assertions.m22991a(nVar2);
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f16128a);
            if (this.f16128a.equals(this.f16129b)) {
                str = "";
            } else {
                str = ", " + this.f16129b;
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
            C2520a aVar = (C2520a) obj;
            return this.f16128a.equals(aVar.f16128a) && this.f16129b.equals(aVar.f16129b);
        }

        public int hashCode() {
            return (this.f16128a.hashCode() * 31) + this.f16129b.hashCode();
        }
    }
}
