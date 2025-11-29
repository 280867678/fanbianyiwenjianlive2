package e.j.a.a.m0;

import android.support.annotation.Nullable;
import e.j.a.a.w0.e;

/* compiled from: SeekMap.java */
/* loaded from: classes.dex */
public interface o {

    /* compiled from: SeekMap.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        public final p f9240a;

        /* renamed from: b  reason: collision with root package name */
        public final p f9241b;

        public a(p pVar) {
            this(pVar, pVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f9240a.equals(aVar.f9240a) && this.f9241b.equals(aVar.f9241b);
        }

        public int hashCode() {
            return (this.f9240a.hashCode() * 31) + this.f9241b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.f9240a);
            if (this.f9240a.equals(this.f9241b)) {
                str = "";
            } else {
                str = ", " + this.f9241b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(p pVar, p pVar2) {
            e.a(pVar);
            this.f9240a = pVar;
            e.a(pVar2);
            this.f9241b = pVar2;
        }
    }

    /* compiled from: SeekMap.java */
    /* loaded from: classes.dex */
    public static final class b implements o {

        /* renamed from: a  reason: collision with root package name */
        public final long f9242a;

        /* renamed from: b  reason: collision with root package name */
        public final a f9243b;

        public b(long j) {
            this(j, 0L);
        }

        @Override // e.j.a.a.m0.o
        public a b(long j) {
            return this.f9243b;
        }

        @Override // e.j.a.a.m0.o
        public boolean b() {
            return false;
        }

        @Override // e.j.a.a.m0.o
        public long c() {
            return this.f9242a;
        }

        public b(long j, long j2) {
            this.f9242a = j;
            this.f9243b = new a(j2 == 0 ? p.f9244c : new p(0L, j2));
        }
    }

    a b(long j);

    boolean b();

    long c();
}
