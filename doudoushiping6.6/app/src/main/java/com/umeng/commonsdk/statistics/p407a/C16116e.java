package com.umeng.commonsdk.statistics.p407a;

import android.content.Context;
import com.umeng.commonsdk.framework.C15970a;
import com.umeng.commonsdk.framework.C15976e;
import com.umeng.commonsdk.statistics.p409c.C16166b;
import com.umeng.commonsdk.statistics.p410d.C16179b;

/* renamed from: com.umeng.commonsdk.statistics.a.e */
/* loaded from: classes5.dex */
public class C16116e {

    /* renamed from: a */
    public static final int f50148a = 0;

    /* renamed from: b */
    public static final int f50149b = 1;

    /* renamed from: c */
    static final int f50150c = 2;

    /* renamed from: d */
    static final int f50151d = 3;

    /* renamed from: e */
    public static final int f50152e = 4;

    /* renamed from: f */
    public static final int f50153f = 5;

    /* renamed from: g */
    public static final int f50154g = 6;

    /* renamed from: h */
    public static final int f50155h = 8;

    /* renamed from: com.umeng.commonsdk.statistics.a.e$d */
    /* loaded from: classes5.dex */
    public static class C16120d extends C16124h {
        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return z;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$g */
    /* loaded from: classes5.dex */
    public static class C16123g extends C16124h {
        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return true;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$h */
    /* loaded from: classes3.dex */
    public static class C16124h {
        /* renamed from: a */
        public boolean mo23938a() {
            return true;
        }

        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return true;
        }
    }

    /* renamed from: a */
    public static boolean m23942a(int i) {
        switch (i) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 8:
                return true;
            case 7:
            default:
                return false;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$e */
    /* loaded from: classes5.dex */
    public static class C16121e extends C16124h {

        /* renamed from: a */
        private static long f50162a = 90000;

        /* renamed from: b */
        private static long f50163b = 86400000;

        /* renamed from: c */
        private long f50164c;

        /* renamed from: d */
        private C16166b f50165d;

        public C16121e(C16166b bVar, long j) {
            this.f50165d = bVar;
            m23940a(j);
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return System.currentTimeMillis() - C15970a.m24683b(C15976e.m24655a()) >= this.f50164c;
        }

        /* renamed from: a */
        public void m23940a(long j) {
            if (j < f50162a || j > f50163b) {
                this.f50164c = f50162a;
            } else {
                this.f50164c = j;
            }
        }

        /* renamed from: b */
        public long m23939b() {
            return this.f50164c;
        }

        /* renamed from: a */
        public static boolean m23941a(int i) {
            return ((long) i) >= f50162a;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$f */
    /* loaded from: classes5.dex */
    public static class C16122f extends C16124h {

        /* renamed from: a */
        private long f50166a = 86400000;

        /* renamed from: b */
        private C16166b f50167b;

        public C16122f(C16166b bVar) {
            this.f50167b = bVar;
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return System.currentTimeMillis() - C15970a.m24683b(C15976e.m24655a()) >= this.f50166a;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$i */
    /* loaded from: classes5.dex */
    public static class C16125i extends C16124h {

        /* renamed from: a */
        private Context f50168a;

        public C16125i(Context context) {
            this.f50168a = null;
            this.f50168a = context;
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return C16113b.m23998n(this.f50168a);
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$b */
    /* loaded from: classes5.dex */
    public static class C16118b extends C16124h {

        /* renamed from: a */
        private C16179b f50158a;

        /* renamed from: b */
        private C16166b f50159b;

        public C16118b(C16166b bVar, C16179b bVar2) {
            this.f50159b = bVar;
            this.f50158a = bVar2;
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return System.currentTimeMillis() - C15970a.m24683b(C15976e.m24655a()) >= this.f50158a.m23750b();
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23938a() {
            return this.f50158a.m23748d();
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$c */
    /* loaded from: classes3.dex */
    public static class C16119c extends C16124h {

        /* renamed from: a */
        private long f50160a;

        /* renamed from: b */
        private long f50161b;

        public C16119c(int i) {
            this.f50161b = 0L;
            this.f50160a = i;
            this.f50161b = System.currentTimeMillis();
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return System.currentTimeMillis() - this.f50161b >= this.f50160a;
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23938a() {
            return System.currentTimeMillis() - this.f50161b < this.f50160a;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$j */
    /* loaded from: classes5.dex */
    public static class C16126j extends C16124h {

        /* renamed from: a */
        private final long f50169a = 10800000;

        /* renamed from: b */
        private C16166b f50170b;

        public C16126j(C16166b bVar) {
            this.f50170b = bVar;
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return System.currentTimeMillis() - C15970a.m24683b(C15976e.m24655a()) >= 10800000;
        }
    }

    /* renamed from: com.umeng.commonsdk.statistics.a.e$a */
    /* loaded from: classes5.dex */
    public static class C16117a extends C16124h {

        /* renamed from: a */
        private final long f50156a = 15000;

        /* renamed from: b */
        private C16166b f50157b;

        public C16117a(C16166b bVar) {
            this.f50157b = bVar;
        }

        @Override // com.umeng.commonsdk.statistics.p407a.C16116e.C16124h
        /* renamed from: a */
        public boolean mo23937a(boolean z) {
            return System.currentTimeMillis() - C15970a.m24683b(C15976e.m24655a()) >= 15000;
        }
    }
}
