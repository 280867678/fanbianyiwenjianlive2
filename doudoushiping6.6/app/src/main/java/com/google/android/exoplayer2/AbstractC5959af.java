package com.google.android.exoplayer2;

import android.support.annotation.AbstractC0209ag;
import android.util.Pair;
import com.google.android.exoplayer2.source.ads.C6395a;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.af */
/* loaded from: classes4.dex */
public abstract class AbstractC5959af {

    /* renamed from: a */
    public static final AbstractC5959af f17295a = new AbstractC5959af() { // from class: com.google.android.exoplayer2.af.1
        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public int mo48992a(Object obj) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: b */
        public int mo48984b() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: c */
        public int mo48981c() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public C5962b mo48993a(int i, C5962b bVar, boolean z, long j) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public C5961a mo48994a(int i, C5961a aVar, boolean z) {
            throw new IndexOutOfBoundsException();
        }
    };

    /* renamed from: a */
    public abstract int mo48992a(Object obj);

    /* renamed from: a */
    public abstract C5961a mo48994a(int i, C5961a aVar, boolean z);

    /* renamed from: a */
    public abstract C5962b mo48993a(int i, C5962b bVar, boolean z, long j);

    /* renamed from: b */
    public abstract int mo48984b();

    /* renamed from: c */
    public abstract int mo48981c();

    /* renamed from: com.google.android.exoplayer2.af$b */
    /* loaded from: classes4.dex */
    public static final class C5962b {
        @AbstractC0209ag

        /* renamed from: a */
        public Object f17302a;

        /* renamed from: b */
        public long f17303b;

        /* renamed from: c */
        public long f17304c;

        /* renamed from: d */
        public boolean f17305d;

        /* renamed from: e */
        public boolean f17306e;

        /* renamed from: f */
        public int f17307f;

        /* renamed from: g */
        public int f17308g;

        /* renamed from: h */
        public long f17309h;

        /* renamed from: i */
        public long f17310i;

        /* renamed from: j */
        public long f17311j;

        /* renamed from: a */
        public C5962b m51005a(@AbstractC0209ag Object obj, long j, long j2, boolean z, boolean z2, long j3, long j4, int i, int i2, long j5) {
            this.f17302a = obj;
            this.f17303b = j;
            this.f17304c = j2;
            this.f17305d = z;
            this.f17306e = z2;
            this.f17309h = j3;
            this.f17310i = j4;
            this.f17307f = i;
            this.f17308g = i2;
            this.f17311j = j5;
            return this;
        }

        /* renamed from: a */
        public long m51006a() {
            return C6011c.m50783a(this.f17309h);
        }

        /* renamed from: b */
        public long m51004b() {
            return this.f17309h;
        }

        /* renamed from: c */
        public long m51003c() {
            return C6011c.m50783a(this.f17310i);
        }

        /* renamed from: d */
        public long m51002d() {
            return this.f17310i;
        }

        /* renamed from: e */
        public long m51001e() {
            return C6011c.m50783a(this.f17311j);
        }

        /* renamed from: f */
        public long m51000f() {
            return this.f17311j;
        }
    }

    /* renamed from: com.google.android.exoplayer2.af$a */
    /* loaded from: classes4.dex */
    public static final class C5961a {

        /* renamed from: a */
        public Object f17296a;

        /* renamed from: b */
        public Object f17297b;

        /* renamed from: c */
        public int f17298c;

        /* renamed from: d */
        public long f17299d;

        /* renamed from: e */
        private long f17300e;

        /* renamed from: f */
        private C6395a f17301f;

        /* renamed from: a */
        public C5961a m51019a(Object obj, Object obj2, int i, long j, long j2) {
            return m51018a(obj, obj2, i, j, j2, C6395a.f20078f);
        }

        /* renamed from: a */
        public C5961a m51018a(Object obj, Object obj2, int i, long j, long j2, C6395a aVar) {
            this.f17296a = obj;
            this.f17297b = obj2;
            this.f17298c = i;
            this.f17299d = j;
            this.f17300e = j2;
            this.f17301f = aVar;
            return this;
        }

        /* renamed from: a */
        public long m51023a() {
            return C6011c.m50783a(this.f17299d);
        }

        /* renamed from: b */
        public long m51017b() {
            return this.f17299d;
        }

        /* renamed from: c */
        public long m51013c() {
            return C6011c.m50783a(this.f17300e);
        }

        /* renamed from: d */
        public long m51010d() {
            return this.f17300e;
        }

        /* renamed from: e */
        public int m51008e() {
            return this.f17301f.f20079g;
        }

        /* renamed from: a */
        public long m51022a(int i) {
            return this.f17301f.f20080h[i];
        }

        /* renamed from: b */
        public int m51016b(int i) {
            return this.f17301f.f20081i[i].m49536a();
        }

        /* renamed from: a */
        public int m51021a(int i, int i2) {
            return this.f17301f.f20081i[i].m49535a(i2);
        }

        /* renamed from: c */
        public boolean m51012c(int i) {
            return !this.f17301f.f20081i[i].m49529b();
        }

        /* renamed from: a */
        public int m51020a(long j) {
            return this.f17301f.m49544a(j);
        }

        /* renamed from: b */
        public int m51014b(long j) {
            return this.f17301f.m49541b(j);
        }

        /* renamed from: d */
        public int m51009d(int i) {
            return this.f17301f.f20081i[i].f20084a;
        }

        /* renamed from: b */
        public boolean m51015b(int i, int i2) {
            C6395a.C6396a aVar = this.f17301f.f20081i[i];
            return (aVar.f20084a == -1 || aVar.f20086c[i2] == 0) ? false : true;
        }

        /* renamed from: c */
        public long m51011c(int i, int i2) {
            C6395a.C6396a aVar = this.f17301f.f20081i[i];
            return aVar.f20084a != -1 ? aVar.f20087d[i2] : C6011c.f17743b;
        }

        /* renamed from: f */
        public long m51007f() {
            return this.f17301f.f20082j;
        }
    }

    /* renamed from: a */
    public final boolean m51031a() {
        return mo48984b() == 0;
    }

    /* renamed from: a */
    public int mo48987a(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo48991a(z)) {
                return mo48990b(z);
            } else {
                return i + 1;
            }
        } else if (i == mo48991a(z)) {
            return -1;
        } else {
            return i + 1;
        }
    }

    /* renamed from: b */
    public int mo48986b(int i, int i2, boolean z) {
        if (i2 != 0) {
            if (i2 == 1) {
                return i;
            }
            if (i2 != 2) {
                throw new IllegalStateException();
            } else if (i == mo48990b(z)) {
                return mo48991a(z);
            } else {
                return i - 1;
            }
        } else if (i == mo48990b(z)) {
            return -1;
        } else {
            return i - 1;
        }
    }

    /* renamed from: a */
    public int mo48991a(boolean z) {
        if (m51031a()) {
            return -1;
        }
        return mo48984b() - 1;
    }

    /* renamed from: b */
    public int mo48990b(boolean z) {
        return m51031a() ? -1 : 0;
    }

    /* renamed from: a */
    public final C5962b m51028a(int i, C5962b bVar) {
        return m51027a(i, bVar, false);
    }

    /* renamed from: a */
    public final C5962b m51027a(int i, C5962b bVar, boolean z) {
        return mo48993a(i, bVar, z, 0L);
    }

    /* renamed from: a */
    public final int m51029a(int i, C5961a aVar, C5962b bVar, int i2, boolean z) {
        int i3 = m51030a(i, aVar).f17298c;
        if (m51028a(i3, bVar).f17308g != i) {
            return i + 1;
        }
        int a = mo48987a(i3, i2, z);
        if (a == -1) {
            return -1;
        }
        return m51028a(a, bVar).f17307f;
    }

    /* renamed from: b */
    public final boolean m51024b(int i, C5961a aVar, C5962b bVar, int i2, boolean z) {
        return m51029a(i, aVar, bVar, i2, z) == -1;
    }

    /* renamed from: a */
    public final Pair<Integer, Long> m51026a(C5962b bVar, C5961a aVar, int i, long j) {
        return m51025a(bVar, aVar, i, j, 0L);
    }

    /* renamed from: a */
    public final Pair<Integer, Long> m51025a(C5962b bVar, C5961a aVar, int i, long j, long j2) {
        C6808a.m47829a(i, 0, mo48984b());
        mo48993a(i, bVar, false, j2);
        if (j == C6011c.f17743b) {
            j = bVar.m51004b();
            if (j == C6011c.f17743b) {
                return null;
            }
        }
        int i2 = bVar.f17307f;
        long f = bVar.m51000f() + j;
        long b = m51030a(i2, aVar).m51017b();
        while (b != C6011c.f17743b && f >= b && i2 < bVar.f17308g) {
            f -= b;
            i2++;
            b = m51030a(i2, aVar).m51017b();
        }
        return Pair.create(Integer.valueOf(i2), Long.valueOf(f));
    }

    /* renamed from: a */
    public final C5961a m51030a(int i, C5961a aVar) {
        return mo48994a(i, aVar, false);
    }
}
