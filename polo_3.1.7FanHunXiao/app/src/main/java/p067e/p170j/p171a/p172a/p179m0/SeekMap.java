package p067e.p170j.p171a.p172a.p179m0;

import android.support.annotation.Nullable;
import p067e.p170j.p171a.p172a.p219w0.Assertions;

/* renamed from: e.j.a.a.m0.o */
/* loaded from: classes.dex */
public interface SeekMap {

    /* compiled from: SeekMap.java */
    /* renamed from: e.j.a.a.m0.o$a */
    /* loaded from: classes.dex */
    public static final class C4409a {

        /* renamed from: a */
        public final SeekPoint f13874a;

        /* renamed from: b */
        public final SeekPoint f13875b;

        public C4409a(SeekPoint pVar) {
            this(pVar, pVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C4409a.class != obj.getClass()) {
                return false;
            }
            C4409a aVar = (C4409a) obj;
            return this.f13874a.equals(aVar.f13874a) && this.f13875b.equals(aVar.f13875b);
        }

        public int hashCode() {
            return (this.f13874a.hashCode() * 31) + this.f13875b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f13874a);
            if (this.f13874a.equals(this.f13875b)) {
                str = "";
            } else {
                str = ", " + this.f13875b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public C4409a(SeekPoint pVar, SeekPoint pVar2) {
            Assertions.m6345a(pVar);
            this.f13874a = pVar;
            Assertions.m6345a(pVar2);
            this.f13875b = pVar2;
        }
    }

    /* compiled from: SeekMap.java */
    /* renamed from: e.j.a.a.m0.o$b */
    /* loaded from: classes.dex */
    public static final class C4410b implements SeekMap {

        /* renamed from: a */
        public final long f13876a;

        /* renamed from: b */
        public final C4409a f13877b;

        public C4410b(long j) {
            this(j, 0L);
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public C4409a mo7801b(long j) {
            return this.f13877b;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: b */
        public boolean mo7802b() {
            return false;
        }

        @Override // p067e.p170j.p171a.p172a.p179m0.SeekMap
        /* renamed from: c */
        public long mo7800c() {
            return this.f13876a;
        }

        public C4410b(long j, long j2) {
            this.f13876a = j;
            this.f13877b = new C4409a(j2 == 0 ? SeekPoint.f13878c : new SeekPoint(0L, j2));
        }
    }

    /* renamed from: b */
    C4409a mo7801b(long j);

    /* renamed from: b */
    boolean mo7802b();

    /* renamed from: c */
    long mo7800c();
}
