package com.google.android.exoplayer2.source;

import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.s */
/* loaded from: classes4.dex */
public interface AbstractC6541s {

    /* renamed from: com.google.android.exoplayer2.source.s$b */
    /* loaded from: classes4.dex */
    public interface AbstractC6543b {
        /* renamed from: a */
        void mo48970a(AbstractC6541s sVar, AbstractC5959af afVar, @AbstractC0209ag Object obj);
    }

    /* renamed from: a */
    AbstractC6539r mo48928a(C6542a aVar, AbstractC6750b bVar);

    /* renamed from: a */
    void mo48976a(Handler handler, AbstractC6568t tVar);

    /* renamed from: a */
    void mo48975a(AbstractC6242i iVar, boolean z, AbstractC6543b bVar);

    /* renamed from: a */
    void mo48929a(AbstractC6539r rVar);

    /* renamed from: a */
    void mo48974a(AbstractC6543b bVar);

    /* renamed from: a */
    void mo48973a(AbstractC6568t tVar);

    /* renamed from: b */
    void mo48923b() throws IOException;

    /* renamed from: com.google.android.exoplayer2.source.s$a */
    /* loaded from: classes4.dex */
    public static final class C6542a {

        /* renamed from: a */
        public final int f20812a;

        /* renamed from: b */
        public final int f20813b;

        /* renamed from: c */
        public final int f20814c;

        /* renamed from: d */
        public final long f20815d;

        public C6542a(int i) {
            this(i, -1L);
        }

        public C6542a(int i, long j) {
            this(i, -1, -1, j);
        }

        public C6542a(int i, int i2, int i3, long j) {
            this.f20812a = i;
            this.f20813b = i2;
            this.f20814c = i3;
            this.f20815d = j;
        }

        /* renamed from: a */
        public C6542a m48971a(int i) {
            return this.f20812a == i ? this : new C6542a(i, this.f20813b, this.f20814c, this.f20815d);
        }

        /* renamed from: a */
        public boolean m48972a() {
            return this.f20813b != -1;
        }

        public boolean equals(@AbstractC0209ag Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            C6542a aVar = (C6542a) obj;
            return this.f20812a == aVar.f20812a && this.f20813b == aVar.f20813b && this.f20814c == aVar.f20814c && this.f20815d == aVar.f20815d;
        }

        public int hashCode() {
            return ((((((527 + this.f20812a) * 31) + this.f20813b) * 31) + this.f20814c) * 31) + ((int) this.f20815d);
        }
    }
}
