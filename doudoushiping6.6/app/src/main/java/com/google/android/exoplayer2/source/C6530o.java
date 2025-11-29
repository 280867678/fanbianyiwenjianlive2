package com.google.android.exoplayer2.source;

import android.net.Uri;
import android.os.Handler;
import android.support.annotation.AbstractC0209ag;
import com.google.android.exoplayer2.AbstractC6242i;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.extractor.AbstractC6193h;
import com.google.android.exoplayer2.extractor.C6106c;
import com.google.android.exoplayer2.source.AbstractC6541s;
import com.google.android.exoplayer2.source.AbstractC6568t;
import com.google.android.exoplayer2.source.C6523n;
import com.google.android.exoplayer2.source.ads.AdsMediaSource;
import com.google.android.exoplayer2.upstream.AbstractC6750b;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.util.C6808a;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.o */
/* loaded from: classes4.dex */
public final class C6530o extends AbstractC6402c implements C6523n.AbstractC6528c {

    /* renamed from: a */
    public static final int f20783a = 3;

    /* renamed from: b */
    public static final int f20784b = 6;

    /* renamed from: c */
    public static final int f20785c = -1;

    /* renamed from: d */
    public static final int f20786d = 1048576;

    /* renamed from: e */
    private final Uri f20787e;

    /* renamed from: f */
    private final AbstractC6782h.AbstractC6783a f20788f;

    /* renamed from: g */
    private final AbstractC6193h f20789g;

    /* renamed from: h */
    private final int f20790h;

    /* renamed from: i */
    private final String f20791i;

    /* renamed from: j */
    private final int f20792j;
    @AbstractC0209ag

    /* renamed from: k */
    private final Object f20793k;

    /* renamed from: l */
    private long f20794l;

    /* renamed from: m */
    private boolean f20795m;

    @Deprecated
    /* renamed from: com.google.android.exoplayer2.source.o$a */
    /* loaded from: classes4.dex */
    public interface AbstractC6532a {
        void onLoadError(IOException iOException);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48931a() {
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: b */
    public void mo48923b() throws IOException {
    }

    /* renamed from: com.google.android.exoplayer2.source.o$c */
    /* loaded from: classes4.dex */
    public static final class C6534c implements AdsMediaSource.AbstractC6394d {

        /* renamed from: a */
        private final AbstractC6782h.AbstractC6783a f20797a;
        @AbstractC0209ag

        /* renamed from: b */
        private AbstractC6193h f20798b;
        @AbstractC0209ag

        /* renamed from: c */
        private String f20799c;
        @AbstractC0209ag

        /* renamed from: d */
        private Object f20800d;

        /* renamed from: e */
        private int f20801e = -1;

        /* renamed from: f */
        private int f20802f = 1048576;

        /* renamed from: g */
        private boolean f20803g;

        public C6534c(AbstractC6782h.AbstractC6783a aVar) {
            this.f20797a = aVar;
        }

        /* renamed from: a */
        public C6534c m48998a(AbstractC6193h hVar) {
            C6808a.m47822b(!this.f20803g);
            this.f20798b = hVar;
            return this;
        }

        /* renamed from: a */
        public C6534c m48996a(String str) {
            C6808a.m47822b(!this.f20803g);
            this.f20799c = str;
            return this;
        }

        /* renamed from: a */
        public C6534c m48997a(Object obj) {
            C6808a.m47822b(!this.f20803g);
            this.f20800d = obj;
            return this;
        }

        /* renamed from: a */
        public C6534c m49001a(int i) {
            C6808a.m47822b(!this.f20803g);
            this.f20801e = i;
            return this;
        }

        /* renamed from: b */
        public C6534c m48995b(int i) {
            C6808a.m47822b(!this.f20803g);
            this.f20802f = i;
            return this;
        }

        /* renamed from: a */
        public C6530o mo48909b(Uri uri) {
            this.f20803g = true;
            if (this.f20798b == null) {
                this.f20798b = new C6106c();
            }
            return new C6530o(uri, this.f20797a, this.f20798b, this.f20801e, this.f20799c, this.f20802f, this.f20800d);
        }

        @Deprecated
        /* renamed from: a */
        public C6530o m48999a(Uri uri, @AbstractC0209ag Handler handler, @AbstractC0209ag AbstractC6568t tVar) {
            C6530o a = mo48909b(uri);
            if (!(handler == null || tVar == null)) {
                a.mo48976a(handler, tVar);
            }
            return a;
        }

        @Override // com.google.android.exoplayer2.source.ads.AdsMediaSource.AbstractC6394d
        /* renamed from: a */
        public int[] mo48919a() {
            return new int[]{3};
        }
    }

    @Deprecated
    public C6530o(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6193h hVar, Handler handler, AbstractC6532a aVar2) {
        this(uri, aVar, hVar, handler, aVar2, null);
    }

    @Deprecated
    public C6530o(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6193h hVar, Handler handler, AbstractC6532a aVar2, String str) {
        this(uri, aVar, hVar, -1, handler, aVar2, str, 1048576);
    }

    @Deprecated
    public C6530o(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6193h hVar, int i, Handler handler, AbstractC6532a aVar2, String str, int i2) {
        this(uri, aVar, hVar, i, str, i2, null);
        if (aVar2 != null && handler != null) {
            mo48976a(handler, new C6533b(aVar2));
        }
    }

    private C6530o(Uri uri, AbstractC6782h.AbstractC6783a aVar, AbstractC6193h hVar, int i, @AbstractC0209ag String str, int i2, @AbstractC0209ag Object obj) {
        this.f20787e = uri;
        this.f20788f = aVar;
        this.f20789g = hVar;
        this.f20790h = i;
        this.f20791i = str;
        this.f20792j = i2;
        this.f20794l = C6011c.f17743b;
        this.f20793k = obj;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6402c
    /* renamed from: a */
    public void mo48930a(AbstractC6242i iVar, boolean z) {
        m49002b(this.f20794l, false);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public AbstractC6539r mo48928a(AbstractC6541s.C6542a aVar, AbstractC6750b bVar) {
        C6808a.m47824a(aVar.f20812a == 0);
        return new C6523n(this.f20787e, this.f20788f.mo47852a(), this.f20789g.mo50174a(), this.f20790h, m49515a(aVar), this, bVar, this.f20791i, this.f20792j);
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6541s
    /* renamed from: a */
    public void mo48929a(AbstractC6539r rVar) {
        ((C6523n) rVar).m49021f();
    }

    @Override // com.google.android.exoplayer2.source.C6523n.AbstractC6528c
    /* renamed from: a */
    public void mo49003a(long j, boolean z) {
        if (j == C6011c.f17743b) {
            j = this.f20794l;
        }
        if (this.f20794l != j || this.f20795m != z) {
            m49002b(j, z);
        }
    }

    /* renamed from: b */
    private void m49002b(long j, boolean z) {
        this.f20794l = j;
        this.f20795m = z;
        m49516a(new C6373aa(this.f20794l, this.f20795m, false, this.f20793k), (Object) null);
    }

    /* renamed from: com.google.android.exoplayer2.source.o$b */
    /* loaded from: classes4.dex */
    private static final class C6533b extends AbstractC6518j {

        /* renamed from: a */
        private final AbstractC6532a f20796a;

        public C6533b(AbstractC6532a aVar) {
            this.f20796a = (AbstractC6532a) C6808a.m47828a(aVar);
        }

        @Override // com.google.android.exoplayer2.source.AbstractC6518j, com.google.android.exoplayer2.source.AbstractC6568t
        public void onLoadError(int i, @AbstractC0209ag AbstractC6541s.C6542a aVar, AbstractC6568t.C6580b bVar, AbstractC6568t.C6581c cVar, IOException iOException, boolean z) {
            this.f20796a.onLoadError(iOException);
        }
    }
}
