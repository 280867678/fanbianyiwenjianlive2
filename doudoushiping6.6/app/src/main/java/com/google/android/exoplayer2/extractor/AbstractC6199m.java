package com.google.android.exoplayer2.extractor;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.extractor.m */
/* loaded from: classes4.dex */
public interface AbstractC6199m {
    /* renamed from: a */
    boolean mo50192a();

    /* renamed from: b */
    long mo50183b();

    /* renamed from: b */
    C6200a mo50181b(long j);

    /* renamed from: com.google.android.exoplayer2.extractor.m$b */
    /* loaded from: classes4.dex */
    public static final class C6201b implements AbstractC6199m {

        /* renamed from: a */
        private final long f18967a;

        /* renamed from: b */
        private final C6200a f18968b;

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: a */
        public boolean mo50192a() {
            return false;
        }

        public C6201b(long j) {
            this(j, 0L);
        }

        public C6201b(long j, long j2) {
            this.f18967a = j;
            this.f18968b = new C6200a(j2 == 0 ? C6233n.f19292a : new C6233n(0L, j2));
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: b */
        public long mo50183b() {
            return this.f18967a;
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: b */
        public C6200a mo50181b(long j) {
            return this.f18968b;
        }
    }

    /* renamed from: com.google.android.exoplayer2.extractor.m$a */
    /* loaded from: classes4.dex */
    public static final class C6200a {

        /* renamed from: a */
        public final C6233n f18965a;

        /* renamed from: b */
        public final C6233n f18966b;

        public C6200a(C6233n nVar) {
            this(nVar, nVar);
        }

        public C6200a(C6233n nVar, C6233n nVar2) {
            this.f18965a = (C6233n) C6808a.m47828a(nVar);
            this.f18966b = (C6233n) C6808a.m47828a(nVar2);
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f18965a);
            if (this.f18965a.equals(this.f18966b)) {
                str = "";
            } else {
                str = ", " + this.f18966b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C6200a aVar = (C6200a) obj;
            return this.f18965a.equals(aVar.f18965a) && this.f18966b.equals(aVar.f18966b);
        }

        public int hashCode() {
            return (this.f18965a.hashCode() * 31) + this.f18966b.hashCode();
        }
    }
}
