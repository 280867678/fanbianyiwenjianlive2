package com.google.android.exoplayer2.upstream.p328n0;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p063c.p120j.p121a.p122a.p167p2.C2469f;
import p063c.p120j.p121a.p122a.p167p2.C2509u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.n0.m */
/* loaded from: classes.dex */
public final class C4635m {

    /* renamed from: a */
    public final int f17657a;

    /* renamed from: b */
    public final String f17658b;

    /* renamed from: c */
    private final TreeSet<C4648u> f17659c;

    /* renamed from: d */
    private final ArrayList<C4636a> f17660d;

    /* renamed from: e */
    private C4644r f17661e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.m$a */
    /* loaded from: classes.dex */
    public static final class C4636a {

        /* renamed from: a */
        public final long f17662a;

        /* renamed from: b */
        public final long f17663b;

        public C4636a(long j, long j2) {
            this.f17662a = j;
            this.f17663b = j2;
        }

        /* renamed from: a */
        public boolean m12047a(long j, long j2) {
            long j3 = this.f17663b;
            if (j3 == -1) {
                return j >= this.f17662a;
            } else if (j2 == -1) {
                return false;
            } else {
                long j4 = this.f17662a;
                return j4 <= j && j + j2 <= j4 + j3;
            }
        }

        /* renamed from: b */
        public boolean m12046b(long j, long j2) {
            long j3 = this.f17662a;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f17663b;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public C4635m(int i, String str) {
        this(i, str, C4644r.f17684a);
    }

    public C4635m(int i, String str, C4644r c4644r) {
        this.f17657a = i;
        this.f17658b = str;
        this.f17661e = c4644r;
        this.f17659c = new TreeSet<>();
        this.f17660d = new ArrayList<>();
    }

    /* renamed from: a */
    public void m12060a(C4648u c4648u) {
        this.f17659c.add(c4648u);
    }

    /* renamed from: b */
    public boolean m12059b(C4643q c4643q) {
        C4644r c4644r = this.f17661e;
        C4644r m11990e = c4644r.m11990e(c4643q);
        this.f17661e = m11990e;
        return !m11990e.equals(c4644r);
    }

    /* renamed from: c */
    public long m12058c(long j, long j2) {
        boolean z = true;
        C2469f.m18571a(j >= 0);
        if (j2 < 0) {
            z = false;
        }
        C2469f.m18571a(z);
        C4648u m12056e = m12056e(j, j2);
        long j3 = Long.MAX_VALUE;
        if (m12056e.m12062b()) {
            if (!m12056e.m12061c()) {
                j3 = m12056e.f17653c;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        if (j4 >= 0) {
            j3 = j4;
        }
        long j5 = m12056e.f17652b + m12056e.f17653c;
        if (j5 < j3) {
            for (C4648u c4648u : this.f17659c.tailSet(m12056e, false)) {
                long j6 = c4648u.f17652b;
                if (j6 > j5) {
                    break;
                }
                j5 = Math.max(j5, j6 + c4648u.f17653c);
                if (j5 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j5 - j, j2);
    }

    /* renamed from: d */
    public C4644r m12057d() {
        return this.f17661e;
    }

    /* renamed from: e */
    public C4648u m12056e(long j, long j2) {
        C4648u m11940h = C4648u.m11940h(this.f17658b, j);
        C4648u floor = this.f17659c.floor(m11940h);
        if (floor == null || floor.f17652b + floor.f17653c <= j) {
            C4648u ceiling = this.f17659c.ceiling(m11940h);
            if (ceiling != null) {
                long j3 = ceiling.f17652b - j;
                j2 = j2 == -1 ? j3 : Math.min(j3, j2);
            }
            return C4648u.m11941g(this.f17658b, j, j2);
        }
        return floor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4635m.class != obj.getClass()) {
            return false;
        }
        C4635m c4635m = (C4635m) obj;
        return this.f17657a == c4635m.f17657a && this.f17658b.equals(c4635m.f17658b) && this.f17659c.equals(c4635m.f17659c) && this.f17661e.equals(c4635m.f17661e);
    }

    /* renamed from: f */
    public TreeSet<C4648u> m12055f() {
        return this.f17659c;
    }

    /* renamed from: g */
    public boolean m12054g() {
        return this.f17659c.isEmpty();
    }

    /* renamed from: h */
    public boolean m12053h(long j, long j2) {
        for (int i = 0; i < this.f17660d.size(); i++) {
            if (this.f17660d.get(i).m12047a(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f17657a * 31) + this.f17658b.hashCode()) * 31) + this.f17661e.hashCode();
    }

    /* renamed from: i */
    public boolean m12052i() {
        return this.f17660d.isEmpty();
    }

    /* renamed from: j */
    public boolean m12051j(long j, long j2) {
        for (int i = 0; i < this.f17660d.size(); i++) {
            if (this.f17660d.get(i).m12046b(j, j2)) {
                return false;
            }
        }
        this.f17660d.add(new C4636a(j, j2));
        return true;
    }

    /* renamed from: k */
    public boolean m12050k(C4634l c4634l) {
        if (this.f17659c.remove(c4634l)) {
            File file = c4634l.f17655e;
            if (file == null) {
                return true;
            }
            file.delete();
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public C4648u m12049l(C4648u c4648u, long j, boolean z) {
        C2469f.m18566f(this.f17659c.remove(c4648u));
        File file = (File) C2469f.m18567e(c4648u.f17655e);
        if (z) {
            File m11939i = C4648u.m11939i((File) C2469f.m18567e(file.getParentFile()), this.f17657a, c4648u.f17652b, j);
            if (file.renameTo(m11939i)) {
                file = m11939i;
            } else {
                String valueOf = String.valueOf(file);
                String valueOf2 = String.valueOf(m11939i);
                StringBuilder sb = new StringBuilder(valueOf.length() + 21 + valueOf2.length());
                sb.append("Failed to rename ");
                sb.append(valueOf);
                sb.append(" to ");
                sb.append(valueOf2);
                C2509u.m18303h("CachedContent", sb.toString());
            }
        }
        C4648u m11944d = c4648u.m11944d(file, j);
        this.f17659c.add(m11944d);
        return m11944d;
    }

    /* renamed from: m */
    public void m12048m(long j) {
        for (int i = 0; i < this.f17660d.size(); i++) {
            if (this.f17660d.get(i).f17662a == j) {
                this.f17660d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
