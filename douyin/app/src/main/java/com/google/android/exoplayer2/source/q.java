package com.google.android.exoplayer2.source;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.a0;
import com.google.android.exoplayer2.g;
import com.google.android.exoplayer2.source.s;
import com.google.android.exoplayer2.source.z;

/* compiled from: LoopingMediaSource.java */
/* loaded from: classes.dex */
public final class q extends e<Void> {
    private final s w0;
    private final int x0;
    private int y0;

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoopingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class a extends p {
        public a(a0 a0Var) {
            super(a0Var);
        }

        @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
        public int a(int i, int i2, boolean z) {
            int a2 = this.f5280b.a(i, i2, z);
            return a2 == -1 ? a(z) : a2;
        }

        @Override // com.google.android.exoplayer2.source.p, com.google.android.exoplayer2.a0
        public int b(int i, int i2, boolean z) {
            int b2 = this.f5280b.b(i, i2, z);
            return b2 == -1 ? b(z) : b2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: LoopingMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b extends com.google.android.exoplayer2.source.a {
        private final a0 e;
        private final int f;
        private final int g;
        private final int h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(a0 a0Var, int i) {
            super(false, new z.b(i));
            boolean z = false;
            this.e = a0Var;
            this.f = a0Var.a();
            this.g = a0Var.b();
            this.h = i;
            int i2 = this.f;
            if (i2 > 0) {
                com.google.android.exoplayer2.util.a.b(i <= Integer.MAX_VALUE / i2 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.google.android.exoplayer2.a0
        public int a() {
            return this.f * this.h;
        }

        @Override // com.google.android.exoplayer2.a0
        public int b() {
            return this.g * this.h;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected Object c(int i) {
            return Integer.valueOf(i);
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int d(int i) {
            return i * this.f;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int e(int i) {
            return i * this.g;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected a0 f(int i) {
            return this.e;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int a(int i) {
            return i / this.f;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int b(int i) {
            return i / this.g;
        }

        @Override // com.google.android.exoplayer2.source.a
        protected int b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }
    }

    public q(s sVar) {
        this(sVar, Integer.MAX_VALUE);
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void c() {
        super.c();
        this.y0 = 0;
    }

    public q(s sVar, int i) {
        com.google.android.exoplayer2.util.a.a(i > 0);
        this.w0 = sVar;
        this.x0 = i;
    }

    @Override // com.google.android.exoplayer2.source.e, com.google.android.exoplayer2.source.c
    public void a(g gVar, boolean z) {
        super.a(gVar, z);
        a((q) null, this.w0);
    }

    @Override // com.google.android.exoplayer2.source.s
    public r a(s.a aVar, com.google.android.exoplayer2.upstream.b bVar) {
        if (this.x0 != Integer.MAX_VALUE) {
            return this.w0.a(aVar.a(aVar.f5281a % this.y0), bVar);
        }
        return this.w0.a(aVar, bVar);
    }

    @Override // com.google.android.exoplayer2.source.s
    public void a(r rVar) {
        this.w0.a(rVar);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void a(Void r1, s sVar, a0 a0Var, @Nullable Object obj) {
        this.y0 = a0Var.a();
        int i = this.x0;
        a(i != Integer.MAX_VALUE ? new b(a0Var, i) : new a(a0Var), obj);
    }
}
