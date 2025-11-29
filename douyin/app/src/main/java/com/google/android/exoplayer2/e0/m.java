package com.google.android.exoplayer2.e0;

import androidx.annotation.Nullable;

/* compiled from: SeekMap.java */
/* loaded from: classes.dex */
public interface m {

    /* compiled from: SeekMap.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final n f4641a;

        /* renamed from: b  reason: collision with root package name */
        public final n f4642b;

        public a(n nVar) {
            this(nVar, nVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f4641a.equals(aVar.f4641a) && this.f4642b.equals(aVar.f4642b);
        }

        public int hashCode() {
            return (this.f4641a.hashCode() * 31) + this.f4642b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f4641a);
            if (this.f4641a.equals(this.f4642b)) {
                str = "";
            } else {
                str = ", " + this.f4642b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(n nVar, n nVar2) {
            this.f4641a = (n) com.google.android.exoplayer2.util.a.a(nVar);
            this.f4642b = (n) com.google.android.exoplayer2.util.a.a(nVar2);
        }
    }

    /* compiled from: SeekMap.java */
    /* loaded from: classes.dex */
    public static final class b implements m {

        /* renamed from: d  reason: collision with root package name */
        private final long f4643d;
        private final a e;

        public b(long j) {
            this(j, 0L);
        }

        @Override // com.google.android.exoplayer2.e0.m
        public boolean a() {
            return false;
        }

        @Override // com.google.android.exoplayer2.e0.m
        public long b() {
            return this.f4643d;
        }

        public b(long j, long j2) {
            this.f4643d = j;
            this.e = new a(j2 == 0 ? n.f4644c : new n(0L, j2));
        }

        @Override // com.google.android.exoplayer2.e0.m
        public a b(long j) {
            return this.e;
        }
    }

    boolean a();

    long b();

    a b(long j);
}
