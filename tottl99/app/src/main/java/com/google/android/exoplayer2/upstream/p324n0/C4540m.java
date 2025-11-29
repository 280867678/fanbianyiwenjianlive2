package com.google.android.exoplayer2.upstream.p324n0;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p063c.p118i.p119a.p120a.p165p2.C2427f;
import p063c.p118i.p119a.p120a.p165p2.C2467u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.n0.m */
/* loaded from: classes.dex */
public final class C4540m {

    /* renamed from: a */
    public final int f17471a;

    /* renamed from: b */
    public final String f17472b;

    /* renamed from: c */
    private final TreeSet<C4553u> f17473c;

    /* renamed from: d */
    private final ArrayList<C4541a> f17474d;

    /* renamed from: e */
    private C4549r f17475e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.m$a */
    /* loaded from: classes.dex */
    public static final class C4541a {

        /* renamed from: a */
        public final long f17476a;

        /* renamed from: b */
        public final long f17477b;

        public C4541a(long j, long j2) {
            this.f17476a = j;
            this.f17477b = j2;
        }

        /* renamed from: a */
        public boolean mo15819a(long j, long j2) {
            long j3 = this.f17477b;
            if (j3 == -1) {
                return j >= this.f17476a;
            } else if (j2 == -1) {
                return false;
            } else {
                long j4 = this.f17476a;
                return j4 <= j && j + j2 <= j4 + j3;
            }
        }

        /* renamed from: b */
        public boolean mo15820b(long j, long j2) {
            long j3 = this.f17476a;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f17477b;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public C4540m(int i, String str) {
        this(i, str, C4549r.f17498a);
    }

    public C4540m(int i, String str, C4549r c4549r) {
        this.f17471a = i;
        this.f17472b = str;
        this.f17475e = c4549r;
        this.f17473c = new TreeSet<>();
        this.f17474d = new ArrayList<>();
    }

    /* renamed from: a */
    public void mo15804a(C4553u c4553u) {
        this.f17473c.add(c4553u);
    }

    /* renamed from: b */
    public boolean mo15805b(C4548q c4548q) {
        C4549r c4549r = this.f17475e;
        C4549r mo15848e = c4549r.mo15848e(c4548q);
        this.f17475e = mo15848e;
        return !mo15848e.equals(c4549r);
    }

    /* renamed from: c */
    public long mo15806c(long j, long j2) {
        boolean z = true;
        C2427f.m11762a(j >= 0);
        if (j2 < 0) {
            z = false;
        }
        C2427f.m11762a(z);
        C4553u mo15808e = mo15808e(j, j2);
        long j3 = Long.MAX_VALUE;
        if (mo15808e.mo15800b()) {
            if (!mo15808e.mo15801c()) {
                j3 = mo15808e.f17467c;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        if (j4 >= 0) {
            j3 = j4;
        }
        long j5 = mo15808e.f17466b + mo15808e.f17467c;
        if (j5 < j3) {
            for (C4553u c4553u : this.f17473c.tailSet(mo15808e, false)) {
                long j6 = c4553u.f17466b;
                if (j6 > j5) {
                    break;
                }
                j5 = Math.max(j5, j6 + c4553u.f17467c);
                if (j5 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j5 - j, j2);
    }

    /* renamed from: d */
    public C4549r mo15807d() {
        return this.f17475e;
    }

    /* renamed from: e */
    public C4553u mo15808e(long j, long j2) {
        C4553u m19734h = C4553u.m19734h(this.f17472b, j);
        C4553u floor = this.f17473c.floor(m19734h);
        if (floor == null || floor.f17466b + floor.f17467c <= j) {
            C4553u ceiling = this.f17473c.ceiling(m19734h);
            if (ceiling != null) {
                long j3 = ceiling.f17466b - j;
                j2 = j2 == -1 ? j3 : Math.min(j3, j2);
            }
            return C4553u.m19733g(this.f17472b, j, j2);
        }
        return floor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4540m.class != obj.getClass()) {
            return false;
        }
        C4540m c4540m = (C4540m) obj;
        return this.f17471a == c4540m.f17471a && this.f17472b.equals(c4540m.f17472b) && this.f17473c.equals(c4540m.f17473c) && this.f17475e.equals(c4540m.f17475e);
    }

    /* renamed from: f */
    public TreeSet<C4553u> mo15810f() {
        return this.f17473c;
    }

    /* renamed from: g */
    public boolean mo15811g() {
        return this.f17473c.isEmpty();
    }

    /* renamed from: h */
    public boolean mo15812h(long j, long j2) {
        for (int i = 0; i < this.f17474d.size(); i++) {
            if (this.f17474d.get(i).mo15819a(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f17471a * 31) + this.f17472b.hashCode()) * 31) + this.f17475e.hashCode();
    }

    /* renamed from: i */
    public boolean mo15814i() {
        return this.f17474d.isEmpty();
    }

    /* renamed from: j */
    public boolean mo15815j(long j, long j2) {
        for (int i = 0; i < this.f17474d.size(); i++) {
            if (this.f17474d.get(i).mo15820b(j, j2)) {
                return false;
            }
        }
        this.f17474d.add(new C4541a(j, j2));
        return true;
    }

    /* renamed from: k */
    public boolean mo15816k(C4539l c4539l) {
        if (this.f17473c.remove(c4539l)) {
            File file = c4539l.f17469e;
            if (file == null) {
                return true;
            }
            file.delete();
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public C4553u mo15817l(C4553u c4553u, long j, boolean z) {
        C2427f.m11767f(this.f17473c.remove(c4553u));
        File file = (File) C2427f.m11766e(c4553u.f17469e);
        if (z) {
            File m19735i = C4553u.m19735i((File) C2427f.m11766e(file.getParentFile()), this.f17471a, c4553u.f17466b, j);
            if (file.renameTo(m19735i)) {
                file = m19735i;
            } else {
                String valueOf = String.valueOf(file);
                String valueOf2 = String.valueOf(m19735i);
                StringBuilder sb = new StringBuilder(valueOf.length() + 21 + valueOf2.length());
                sb.append("Failed to rename ");
                sb.append(valueOf);
                sb.append(" to ");
                sb.append(valueOf2);
                C2467u.m12054h("CachedContent", sb.toString());
            }
        }
        C4553u mo15854d = c4553u.mo15854d(file, j);
        this.f17473c.add(mo15854d);
        return mo15854d;
    }

    /* renamed from: m */
    public void mo15818m(long j) {
        for (int i = 0; i < this.f17474d.size(); i++) {
            if (this.f17474d.get(i).f17476a == j) {
                this.f17474d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
