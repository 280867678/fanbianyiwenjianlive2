package tencent.p120d5;

import tencent.p583s1.outline;

/* renamed from: tencent.d5.r */
/* loaded from: classes.dex */
public interface SeekMap {

    /* compiled from: SeekMap.java */
    /* renamed from: tencent.d5.r$b */
    /* loaded from: classes.dex */
    public static class C1491b implements SeekMap {

        /* renamed from: a */
        public final long f7292a;

        /* renamed from: b */
        public final C1490a f7293b;

        public C1491b(long j, long j2) {
            this.f7292a = j;
            this.f7293b = new C1490a(j2 == 0 ? SeekPoint.f7294c : new SeekPoint(0L, j2));
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: f */
        public boolean mo6414f() {
            return false;
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: g */
        public C1490a mo6413g(long j) {
            return this.f7293b;
        }

        @Override // tencent.p120d5.SeekMap
        /* renamed from: i */
        public long mo6412i() {
            return this.f7292a;
        }
    }

    /* renamed from: f */
    boolean mo6414f();

    /* renamed from: g */
    C1490a mo6413g(long j);

    /* renamed from: i */
    long mo6412i();

    /* compiled from: SeekMap.java */
    /* renamed from: tencent.d5.r$a */
    /* loaded from: classes.dex */
    public static final class C1490a {

        /* renamed from: a */
        public final SeekPoint f7290a;

        /* renamed from: b */
        public final SeekPoint f7291b;

        public C1490a(SeekPoint sVar) {
            this.f7290a = sVar;
            this.f7291b = sVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || C1490a.class != obj.getClass()) {
                return false;
            }
            C1490a aVar = (C1490a) obj;
            return this.f7290a.equals(aVar.f7290a) && this.f7291b.equals(aVar.f7291b);
        }

        public int hashCode() {
            return this.f7291b.hashCode() + (this.f7290a.hashCode() * 31);
        }

        public String toString() {
            String str;
            String valueOf = String.valueOf(this.f7290a);
            if (this.f7290a.equals(this.f7291b)) {
                str = "";
            } else {
                String valueOf2 = String.valueOf(this.f7291b);
                StringBuilder sb = new StringBuilder(valueOf2.length() + 2);
                sb.append(", ");
                sb.append(valueOf2);
                str = sb.toString();
            }
            StringBuilder sb2 = new StringBuilder(outline.m3657I(str, valueOf.length() + 2));
            sb2.append("[");
            sb2.append(valueOf);
            sb2.append(str);
            sb2.append("]");
            return sb2.toString();
        }

        public C1490a(SeekPoint sVar, SeekPoint sVar2) {
            this.f7290a = sVar;
            this.f7291b = sVar2;
        }
    }
}
