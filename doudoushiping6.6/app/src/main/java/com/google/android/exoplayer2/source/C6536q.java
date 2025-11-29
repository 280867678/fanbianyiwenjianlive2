package com.google.android.exoplayer2.source;

import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6591z;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.util.C6808a;

/* renamed from: com.google.android.exoplayer2.source.q */
/* loaded from: classes4.dex */
public final class C6536q extends AbstractC6461e<Void> {

    /* renamed from: a */
    private final AbstractC6541s f20805a;

    /* renamed from: b */
    private final int f20806b;

    /* renamed from: c */
    private int f20807c;

    public C6536q(AbstractC6541s sVar) {
        this(sVar, Integer.MAX_VALUE);
    }

    public C6536q(AbstractC6541s sVar, int i) {
        C6808a.m47824a(i > 0);
        this.f20805a = sVar;
        this.f20806b = i;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        super.mo48930a(iVar, z);
        m49273a((C6536q) null, this.f20805a);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        if (this.f20806b != Integer.MAX_VALUE) {
            return this.f20805a.mo48928a(aVar.m48971a(aVar.f20812a % this.f20807c), bVar);
        }
        return this.f20805a.mo48928a(aVar, bVar);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        this.f20805a.mo48929a(rVar);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6461e, com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
        super.mo48931a();
        this.f20807c = 0;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo48989a(Void r1, AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj) {
        this.f20807c = afVar.mo48981c();
        int i = this.f20806b;
        m49516a(i != Integer.MAX_VALUE ? new C6538b(afVar, i) : new C6537a(afVar), obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.q$b */
    /* loaded from: classes4.dex */
    public static final class C6538b extends AbstractC6355a {

        /* renamed from: b */
        private final AbstractC5959af f20808b;

        /* renamed from: c */
        private final int f20809c;

        /* renamed from: d */
        private final int f20810d;

        /* renamed from: e */
        private final int f20811e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6538b(AbstractC5959af afVar, int i) {
            super(false, new AbstractC6591z.C6593b(i));
            boolean z = false;
            this.f20808b = afVar;
            this.f20809c = afVar.mo48981c();
            this.f20810d = afVar.mo48984b();
            this.f20811e = i;
            int i2 = this.f20809c;
            if (i2 > 0) {
                C6808a.m47821b(i <= Integer.MAX_VALUE / i2 ? true : z, "LoopingMediaSource contains too many periods");
            }
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: b */
        public int mo48984b() {
            return this.f20810d * this.f20811e;
        }

        @Override // com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: c */
        public int mo48981c() {
            return this.f20809c * this.f20811e;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: a */
        protected int mo48985a(int i) {
            return i / this.f20809c;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: b */
        protected int mo48983b(int i) {
            return i / this.f20810d;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: b */
        protected int mo48982b(Object obj) {
            if (!(obj instanceof Integer)) {
                return -1;
            }
            return ((Integer) obj).intValue();
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: c */
        protected AbstractC5959af mo48980c(int i) {
            return this.f20808b;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: d */
        protected int mo48979d(int i) {
            return i * this.f20809c;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: e */
        protected int mo48978e(int i) {
            return i * this.f20810d;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6355a
        /* renamed from: f */
        protected Object mo48977f(int i) {
            return Integer.valueOf(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.google.android.exoplayer2.source.q$a */
    /* loaded from: classes4.dex */
    public static final class C6537a extends AbstractC6535p {
        public C6537a(AbstractC5959af afVar) {
            super(afVar);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: a */
        public int mo48987a(int i, int i2, boolean z) {
            int a = this.f20804b.mo48987a(i, i2, z);
            return a == -1 ? mo48990b(z) : a;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6535p, com.google.android.exoplayer2.AbstractC5959af
        /* renamed from: b */
        public int mo48986b(int i, int i2, boolean z) {
            int b = this.f20804b.mo48986b(i, i2, z);
            return b == -1 ? mo48991a(z) : b;
        }
    }
}
