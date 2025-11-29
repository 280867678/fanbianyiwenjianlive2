package com.google.android.exoplayer2.upstream.p323n0;

import java.io.File;
import java.util.ArrayList;
import java.util.TreeSet;
import p063c.p118i.p119a.p120a.p165p2.C2445f;
import p063c.p118i.p119a.p120a.p165p2.C2485u;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.upstream.n0.m */
/* loaded from: classes.dex */
public final class C4562m {

    /* renamed from: a */
    public final int f17484a;

    /* renamed from: b */
    public final String f17485b;

    /* renamed from: c */
    private final TreeSet<C4575u> f17486c;

    /* renamed from: d */
    private final ArrayList<C4563a> f17487d;

    /* renamed from: e */
    private C4571r f17488e;

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.upstream.n0.m$a */
    /* loaded from: classes.dex */
    public static final class C4563a {

        /* renamed from: a */
        public final long f17489a;

        /* renamed from: b */
        public final long f17490b;

        public C4563a(long j, long j2) {
            this.f17489a = j;
            this.f17490b = j2;
        }

        /* renamed from: a */
        public boolean m11137a(long j, long j2) {
            long j3 = this.f17490b;
            if (j3 == -1) {
                return j >= this.f17489a;
            } else if (j2 == -1) {
                return false;
            } else {
                long j4 = this.f17489a;
                return j4 <= j && j + j2 <= j4 + j3;
            }
        }

        /* renamed from: b */
        public boolean m11136b(long j, long j2) {
            long j3 = this.f17489a;
            if (j3 > j) {
                return j2 == -1 || j + j2 > j3;
            }
            long j4 = this.f17490b;
            return j4 == -1 || j3 + j4 > j;
        }
    }

    public C4562m(int i, String str) {
        this(i, str, C4571r.f17511a);
    }

    public C4562m(int i, String str, C4571r c4571r) {
        this.f17484a = i;
        this.f17485b = str;
        this.f17488e = c4571r;
        this.f17486c = new TreeSet<>();
        this.f17487d = new ArrayList<>();
    }

    /* renamed from: a */
    public void m11150a(C4575u c4575u) {
        this.f17486c.add(c4575u);
    }

    /* renamed from: b */
    public boolean m11149b(C4570q c4570q) {
        C4571r c4571r = this.f17488e;
        C4571r m11080e = c4571r.m11080e(c4570q);
        this.f17488e = m11080e;
        return !m11080e.equals(c4571r);
    }

    /* renamed from: c */
    public long m11148c(long j, long j2) {
        boolean z = true;
        C2445f.m17564a(j >= 0);
        if (j2 < 0) {
            z = false;
        }
        C2445f.m17564a(z);
        C4575u m11146e = m11146e(j, j2);
        long j3 = Long.MAX_VALUE;
        if (m11146e.m11152b()) {
            if (!m11146e.m11151c()) {
                j3 = m11146e.f17480c;
            }
            return -Math.min(j3, j2);
        }
        long j4 = j + j2;
        if (j4 >= 0) {
            j3 = j4;
        }
        long j5 = m11146e.f17479b + m11146e.f17480c;
        if (j5 < j3) {
            for (C4575u c4575u : this.f17486c.tailSet(m11146e, false)) {
                long j6 = c4575u.f17479b;
                if (j6 > j5) {
                    break;
                }
                j5 = Math.max(j5, j6 + c4575u.f17480c);
                if (j5 >= j3) {
                    break;
                }
            }
        }
        return Math.min(j5 - j, j2);
    }

    /* renamed from: d */
    public C4571r m11147d() {
        return this.f17488e;
    }

    /* renamed from: e */
    public C4575u m11146e(long j, long j2) {
        C4575u m11030h = C4575u.m11030h(this.f17485b, j);
        C4575u floor = this.f17486c.floor(m11030h);
        if (floor == null || floor.f17479b + floor.f17480c <= j) {
            C4575u ceiling = this.f17486c.ceiling(m11030h);
            if (ceiling != null) {
                long j3 = ceiling.f17479b - j;
                j2 = j2 == -1 ? j3 : Math.min(j3, j2);
            }
            return C4575u.m11031g(this.f17485b, j, j2);
        }
        return floor;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4562m.class != obj.getClass()) {
            return false;
        }
        C4562m c4562m = (C4562m) obj;
        return this.f17484a == c4562m.f17484a && this.f17485b.equals(c4562m.f17485b) && this.f17486c.equals(c4562m.f17486c) && this.f17488e.equals(c4562m.f17488e);
    }

    /* renamed from: f */
    public TreeSet<C4575u> m11145f() {
        return this.f17486c;
    }

    /* renamed from: g */
    public boolean m11144g() {
        return this.f17486c.isEmpty();
    }

    /* renamed from: h */
    public boolean m11143h(long j, long j2) {
        for (int i = 0; i < this.f17487d.size(); i++) {
            if (this.f17487d.get(i).m11137a(j, j2)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (((this.f17484a * 31) + this.f17485b.hashCode()) * 31) + this.f17488e.hashCode();
    }

    /* renamed from: i */
    public boolean m11142i() {
        return this.f17487d.isEmpty();
    }

    /* renamed from: j */
    public boolean m11141j(long j, long j2) {
        for (int i = 0; i < this.f17487d.size(); i++) {
            if (this.f17487d.get(i).m11136b(j, j2)) {
                return false;
            }
        }
        this.f17487d.add(new C4563a(j, j2));
        return true;
    }

    /* renamed from: k */
    public boolean m11140k(C4561l c4561l) {
        if (this.f17486c.remove(c4561l)) {
            File file = c4561l.f17482e;
            if (file == null) {
                return true;
            }
            file.delete();
            return true;
        }
        return false;
    }

    /* renamed from: l */
    public C4575u m11139l(C4575u c4575u, long j, boolean z) {
        C2445f.m17559f(this.f17486c.remove(c4575u));
        File file = (File) C2445f.m17560e(c4575u.f17482e);
        if (z) {
            File m11029i = C4575u.m11029i((File) C2445f.m17560e(file.getParentFile()), this.f17484a, c4575u.f17479b, j);
            if (file.renameTo(m11029i)) {
                file = m11029i;
            } else {
                String valueOf = String.valueOf(file);
                String valueOf2 = String.valueOf(m11029i);
                StringBuilder sb = new StringBuilder(valueOf.length() + 21 + valueOf2.length());
                sb.append("Failed to rename ");
                sb.append(valueOf);
                sb.append(" to ");
                sb.append(valueOf2);
                C2485u.m17296h("CachedContent", sb.toString());
            }
        }
        C4575u m11034d = c4575u.m11034d(file, j);
        this.f17486c.add(m11034d);
        return m11034d;
    }

    /* renamed from: m */
    public void m11138m(long j) {
        for (int i = 0; i < this.f17487d.size(); i++) {
            if (this.f17487d.get(i).f17489a == j) {
                this.f17487d.remove(i);
                return;
            }
        }
        throw new IllegalStateException();
    }
}
