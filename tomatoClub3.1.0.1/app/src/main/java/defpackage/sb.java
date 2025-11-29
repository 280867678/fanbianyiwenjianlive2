package defpackage;

import android.support.annotation.Nullable;

/* compiled from: SeekMap.java */
/* renamed from: sb  reason: default package */
/* loaded from: classes.dex */
public interface sb {

    /* compiled from: SeekMap.java */
    /* renamed from: sb$a */
    /* loaded from: classes.dex */
    public static final class a {
        public final tb a;
        public final tb b;

        public a(tb tbVar) {
            this(tbVar, tbVar);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.b.equals(aVar.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            String str;
            StringBuilder sb = new StringBuilder();
            sb.append("[");
            sb.append(this.a);
            if (this.a.equals(this.b)) {
                str = "";
            } else {
                str = ", " + this.b;
            }
            sb.append(str);
            sb.append("]");
            return sb.toString();
        }

        public a(tb tbVar, tb tbVar2) {
            com.google.android.exoplayer2.util.a.a(tbVar);
            this.a = tbVar;
            com.google.android.exoplayer2.util.a.a(tbVar2);
            this.b = tbVar2;
        }
    }

    /* compiled from: SeekMap.java */
    /* renamed from: sb$b */
    /* loaded from: classes.dex */
    public static final class b implements sb {
        private final long a;
        private final a b;

        public b(long j) {
            this(j, 0L);
        }

        @Override // defpackage.sb
        public boolean a() {
            return false;
        }

        @Override // defpackage.sb
        public long b() {
            return this.a;
        }

        public b(long j, long j2) {
            this.a = j;
            this.b = new a(j2 == 0 ? tb.c : new tb(0L, j2));
        }

        @Override // defpackage.sb
        public a b(long j) {
            return this.b;
        }
    }

    boolean a();

    long b();

    a b(long j);
}
