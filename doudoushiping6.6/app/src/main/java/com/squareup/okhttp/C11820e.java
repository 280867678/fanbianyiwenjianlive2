package com.squareup.okhttp;

import com.squareup.okhttp.internal.AbstractRunnableC11885f;
import com.squareup.okhttp.internal.p331a.C11849f;
import com.squareup.okhttp.internal.p331a.C11853i;
import java.io.IOException;
import okio.AbstractC20178e;

/* renamed from: com.squareup.okhttp.e */
/* loaded from: classes5.dex */
public final class C11820e {

    /* renamed from: a */
    volatile boolean f40138a;

    /* renamed from: b */
    C11849f f40139b;

    /* renamed from: c */
    private final C11948q f40140c;

    /* renamed from: d */
    private final C11939k f40141d;

    /* renamed from: e */
    private int f40142e;

    /* renamed from: f */
    private boolean f40143f;

    /* renamed from: g */
    private C11952s f40144g;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C11820e(C11948q qVar, C11939k kVar, C11952s sVar) {
        this.f40140c = qVar;
        this.f40141d = kVar;
        this.f40144g = sVar;
    }

    /* renamed from: a */
    public C11958u m32703a() throws IOException {
        synchronized (this) {
            if (!this.f40143f) {
                this.f40143f = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        C11958u c = m32698c();
        this.f40139b.m32564m();
        if (c != null) {
            return c;
        }
        throw new IOException("Canceled");
    }

    /* renamed from: a */
    public void m32701a(AbstractC11824f fVar) {
        synchronized (this) {
            if (!this.f40143f) {
                this.f40143f = true;
            } else {
                throw new IllegalStateException("Already Executed");
            }
        }
        this.f40141d.m32097a(new C11822a(fVar));
    }

    /* renamed from: b */
    public void m32700b() {
        this.f40138a = true;
        C11849f fVar = this.f40139b;
        if (fVar != null) {
            fVar.m32563n();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.squareup.okhttp.e$a */
    /* loaded from: classes5.dex */
    public final class C11822a extends AbstractRunnableC11885f {

        /* renamed from: b */
        private final AbstractC11824f f40146b;

        private C11822a(AbstractC11824f fVar) {
            super("OkHttp %s", C11820e.this.f40144g.m31982c());
            this.f40146b = fVar;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: a */
        public String m32696a() {
            return C11820e.this.f40144g.m31988a().getHost();
        }

        /* renamed from: b */
        C11952s m32695b() {
            return C11820e.this.f40144g;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: c */
        public Object m32694c() {
            return C11820e.this.f40144g.m31974g();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: d */
        public C11820e m32693d() {
            return C11820e.this;
        }

        @Override // com.squareup.okhttp.internal.AbstractRunnableC11885f
        /* renamed from: e */
        protected void mo32146e() {
            IOException e;
            C11958u c;
            boolean z = true;
            try {
                try {
                    c = C11820e.this.m32698c();
                } finally {
                    C11820e.this.f40141d.m32093b(this);
                }
            } catch (IOException e2) {
                e = e2;
                z = false;
            }
            try {
                if (C11820e.this.f40138a) {
                    this.f40146b.m32692a(C11820e.this.f40144g, new IOException("Canceled"));
                } else {
                    C11820e.this.f40139b.m32564m();
                    this.f40146b.m32691a(c);
                }
            } catch (IOException e3) {
                e = e3;
                if (!z) {
                    this.f40146b.m32692a(C11820e.this.f40144g, e);
                }
                throw new RuntimeException(e);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.squareup.okhttp.C11958u m32698c() throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 292
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.squareup.okhttp.C11820e.m32698c():com.squareup.okhttp.u");
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: com.squareup.okhttp.e$b */
    /* loaded from: classes5.dex */
    public static class C11823b extends AbstractC11961v {

        /* renamed from: a */
        private final C11958u f40147a;

        /* renamed from: b */
        private final AbstractC20178e f40148b;

        C11823b(C11958u uVar, AbstractC20178e eVar) {
            this.f40147a = uVar;
            this.f40148b = eVar;
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: a */
        public C11945o mo31889a() {
            String b = this.f40147a.m31937b("Content-Type");
            if (b != null) {
                return C11945o.m32061a(b);
            }
            return null;
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: b */
        public long mo31888b() {
            return C11853i.m32550a(this.f40147a);
        }

        @Override // com.squareup.okhttp.AbstractC11961v
        /* renamed from: c */
        public AbstractC20178e mo31887c() {
            return this.f40148b;
        }
    }
}
