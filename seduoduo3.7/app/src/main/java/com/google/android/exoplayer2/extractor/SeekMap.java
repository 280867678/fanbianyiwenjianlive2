package com.google.android.exoplayer2.extractor;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.util.Assertions;

/* loaded from: classes.dex */
public interface SeekMap {

    /* loaded from: classes.dex */
    public static final class SeekPoints {

        /* renamed from: a */
        public final SeekPoint f15089a;

        /* renamed from: b */
        public final SeekPoint f15090b;

        public SeekPoints(SeekPoint seekPoint) {
            this(seekPoint, seekPoint);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || SeekPoints.class != obj.getClass()) {
                return false;
            }
            SeekPoints seekPoints = (SeekPoints) obj;
            return this.f15089a.equals(seekPoints.f15089a) && this.f15090b.equals(seekPoints.f15090b);
        }

        public int hashCode() {
            return (this.f15089a.hashCode() * 31) + this.f15090b.hashCode();
        }

        public String toString() {
            String str;
            String valueOf = String.valueOf(this.f15089a);
            if (this.f15089a.equals(this.f15090b)) {
                str = "";
            } else {
                String valueOf2 = String.valueOf(this.f15090b);
                StringBuilder sb = new StringBuilder(String.valueOf(valueOf2).length() + 2);
                sb.append(", ");
                sb.append(valueOf2);
                str = sb.toString();
            }
            StringBuilder sb2 = new StringBuilder(String.valueOf(valueOf).length() + 2 + String.valueOf(str).length());
            sb2.append("[");
            sb2.append(valueOf);
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public SeekPoints(SeekPoint seekPoint, SeekPoint seekPoint2) {
            Assertions.m25717a(seekPoint);
            this.f15089a = seekPoint;
            Assertions.m25717a(seekPoint2);
            this.f15090b = seekPoint2;
        }
    }

    /* loaded from: classes.dex */
    public static class Unseekable implements SeekMap {

        /* renamed from: a */
        public final long f15091a;

        /* renamed from: b */
        public final SeekPoints f15092b;

        public Unseekable(long j) {
            this(j, 0L);
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public SeekPoints mo27344b(long j) {
            return this.f15092b;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: b */
        public boolean mo27345b() {
            return false;
        }

        @Override // com.google.android.exoplayer2.extractor.SeekMap
        /* renamed from: c */
        public long mo27343c() {
            return this.f15091a;
        }

        public Unseekable(long j, long j2) {
            this.f15091a = j;
            this.f15092b = new SeekPoints(j2 == 0 ? SeekPoint.f15093a : new SeekPoint(0L, j2));
        }
    }

    /* renamed from: b */
    SeekPoints mo27344b(long j);

    /* renamed from: b */
    boolean mo27345b();

    /* renamed from: c */
    long mo27343c();
}
