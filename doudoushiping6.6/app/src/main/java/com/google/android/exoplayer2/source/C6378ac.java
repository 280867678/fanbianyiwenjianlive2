package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC5959af;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.ac */
/* loaded from: classes4.dex */
public final class C6378ac extends AbstractC6402c {

    /* renamed from: a */
    public static final int f20023a = 3;

    /* renamed from: b */
    private final C6785j f20024b;

    /* renamed from: c */
    private final AbstractC6782h.AbstractC6783a f20025c;

    /* renamed from: d */
    private final Format f20026d;

    /* renamed from: e */
    private final long f20027e;

    /* renamed from: f */
    private final int f20028f;

    /* renamed from: g */
    private final boolean f20029g;

    /* renamed from: h */
    private final AbstractC5959af f20030h;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.ac$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6380a {
        /* renamed from: a */
        void m49575a(int i, IOException iOException);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
    }

    /* renamed from: com.google.android.exoplayer2.source.ac$c */
    /* loaded from: classes4.dex */
    public static final class C6382c {

        /* renamed from: a */
        private final AbstractC6782h.AbstractC6783a f20033a;

        /* renamed from: b */
        private int f20034b = 3;

        /* renamed from: c */
        private boolean f20035c;

        /* renamed from: d */
        private boolean f20036d;
        @AbstractC0209ag

        /* renamed from: e */
        private Object f20037e;

        public C6382c(AbstractC6782h.AbstractC6783a aVar) {
            this.f20033a = (AbstractC6782h.AbstractC6783a) C6808a.m47828a(aVar);
        }

        /* renamed from: a */
        public C6382c m49571a(Object obj) {
            C6808a.m47822b(!this.f20036d);
            this.f20037e = obj;
            return this;
        }

        /* renamed from: a */
        public C6382c m49574a(int i) {
            C6808a.m47822b(!this.f20036d);
            this.f20034b = i;
            return this;
        }

        /* renamed from: a */
        public C6382c m49570a(boolean z) {
            C6808a.m47822b(!this.f20036d);
            this.f20035c = z;
            return this;
        }

        /* renamed from: a */
        public C6378ac m49573a(Uri uri, Format format, long j) {
            this.f20036d = true;
            return new C6378ac(uri, this.f20033a, format, j, this.f20034b, this.f20035c, this.f20037e);
        }

        @Deprecated
        /* renamed from: a */
        public C6378ac m49572a(Uri uri, Format format, long j, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6378ac a = m49573a(uri, format, j);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }
    }

    @Deprecated
    public C6378ac(Uri uri, AbstractC6782h.AbstractC6783a aVar, Format format, long j) {
        this(uri, aVar, format, j, 3);
    }

    @Deprecated
    public C6378ac(Uri uri, AbstractC6782h.AbstractC6783a aVar, Format format, long j, int i) {
        this(uri, aVar, format, j, i, false, null);
    }

    @Deprecated
    public C6378ac(Uri uri, AbstractC6782h.AbstractC6783a aVar, Format format, long j, int i, Handler handler, AbstractC6380a aVar2, int i2, boolean z) {
        this(uri, aVar, format, j, i, z, null);
        if (handler != null && aVar2 != null) {
            mo48976a(handler, new C6381b(aVar2, i2));
        }
    }

    private C6378ac(Uri uri, AbstractC6782h.AbstractC6783a aVar, Format format, long j, int i, boolean z, @AbstractC0209ag Object obj) {
        this.f20025c = aVar;
        this.f20026d = format;
        this.f20027e = j;
        this.f20028f = i;
        this.f20029g = z;
        this.f20024b = new C6785j(uri);
        this.f20030h = new C6373aa(j, true, false, obj);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        m49516a(this.f20030h, (Object) null);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        C6808a.m47824a(aVar.f20812a == 0);
        return new C6374ab(this.f20024b, this.f20025c, this.f20026d, this.f20027e, this.f20028f, m49515a(aVar), this.f20029g);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        ((C6374ab) rVar).m49580f();
    }

    /* renamed from: com.google.android.exoplayer2.source.ac$b */
    /* loaded from: classes4.dex */
    private static final class C6381b extends AbstractC6518j {

        /* renamed from: a */
        private final AbstractC6380a f20031a;

        /* renamed from: b */
        private final int f20032b;

        public C6381b(AbstractC6380a aVar, int i) {
            this.f20031a = (AbstractC6380a) C6808a.m47828a(aVar);
            this.f20032b = i;
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6518j, com.google.android.exoplayer2.source.AbstractC6568t
        public void onLoadError(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
            this.f20031a.m49575a(this.f20032b, iOException);
        }
    }
}
