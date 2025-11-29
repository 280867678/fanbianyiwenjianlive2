package com.google.android.exoplayer2.source.hls;

import android.util.Pair;
import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.AbstractC6138e;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.C6091b;
import com.google.android.exoplayer2.extractor.C6198l;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.C6287a;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.hls.playlist.C6507b;
import com.google.android.exoplayer2.source.p204a.AbstractC6371l;
import com.google.android.exoplayer2.upstream.AbstractC6782h;
import com.google.android.exoplayer2.upstream.C6785j;
import com.google.android.exoplayer2.util.C6809aa;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.google.android.exoplayer2.source.hls.i */
/* loaded from: classes4.dex */
public final class C6490i extends AbstractC6371l {

    /* renamed from: m */
    private static final String f20465m = "com.apple.streaming.transportStreamTimestamp";

    /* renamed from: n */
    private static final AtomicInteger f20466n = new AtomicInteger();

    /* renamed from: A */
    private C6496m f20467A;

    /* renamed from: B */
    private int f20468B;

    /* renamed from: C */
    private int f20469C;

    /* renamed from: D */
    private boolean f20470D;

    /* renamed from: E */
    private boolean f20471E;

    /* renamed from: F */
    private volatile boolean f20472F;

    /* renamed from: G */
    private volatile boolean f20473G;

    /* renamed from: a */
    public final int f20474a;

    /* renamed from: k */
    public final int f20475k;

    /* renamed from: l */
    public final C6507b.C6508a f20476l;

    /* renamed from: o */
    private final AbstractC6782h f20477o;

    /* renamed from: p */
    private final C6785j f20478p;

    /* renamed from: q */
    private final boolean f20479q = this.f19923i instanceof C6475a;

    /* renamed from: r */
    private final boolean f20480r;

    /* renamed from: s */
    private final boolean f20481s;

    /* renamed from: t */
    private final C6809aa f20482t;

    /* renamed from: u */
    private final boolean f20483u;

    /* renamed from: v */
    private final AbstractC6138e f20484v;

    /* renamed from: w */
    private final boolean f20485w;

    /* renamed from: x */
    private final boolean f20486x;

    /* renamed from: y */
    private final C6287a f20487y;

    /* renamed from: z */
    private final C6836r f20488z;

    public C6490i(AbstractC6488g gVar, AbstractC6782h hVar, C6785j jVar, C6785j jVar2, C6507b.C6508a aVar, List<Format> list, int i, Object obj, long j, long j2, long j3, int i2, boolean z, boolean z2, C6809aa aaVar, C6490i iVar, DrmInitData drmInitData, byte[] bArr, byte[] bArr2) {
        super(m49199a(hVar, bArr, bArr2), jVar, aVar.f20618b, i, obj, j, j2, j3);
        AbstractC6138e eVar;
        C6785j jVar3;
        C6836r rVar;
        this.f20475k = i2;
        this.f20478p = jVar2;
        this.f20476l = aVar;
        this.f20480r = z2;
        this.f20482t = aaVar;
        this.f20481s = z;
        boolean z3 = true;
        if (iVar != null) {
            this.f20483u = iVar.f20476l != aVar;
            eVar = (iVar.f20475k != i2 || this.f20483u) ? null : iVar.f20484v;
            jVar3 = jVar;
        } else {
            this.f20483u = false;
            jVar3 = jVar;
            eVar = null;
        }
        Pair<AbstractC6138e, Boolean> a = gVar.mo49202a(eVar, jVar3.f22351c, this.f19918d, list, drmInitData, aaVar);
        this.f20484v = (AbstractC6138e) a.first;
        this.f20485w = ((Boolean) a.second).booleanValue();
        this.f20486x = this.f20484v == eVar;
        this.f20471E = (!this.f20486x || jVar2 == null) ? false : z3;
        if (!this.f20485w) {
            this.f20487y = null;
            this.f20488z = null;
        } else if (iVar == null || (rVar = iVar.f20488z) == null) {
            this.f20487y = new C6287a();
            this.f20488z = new C6836r(10);
        } else {
            this.f20487y = iVar.f20487y;
            this.f20488z = rVar;
        }
        this.f20477o = hVar;
        this.f20474a = f20466n.getAndIncrement();
    }

    /* renamed from: a */
    public void m49200a(C6496m mVar) {
        this.f20467A = mVar;
        mVar.m49172a(this.f20474a, this.f20483u, this.f20486x);
        if (!this.f20486x) {
            this.f20484v.mo49129a(mVar);
        }
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6371l
    /* renamed from: g */
    public boolean mo49196g() {
        return this.f20473G;
    }

    @Override // com.google.android.exoplayer2.source.p204a.AbstractC6358c
    /* renamed from: e */
    public long mo49197e() {
        return this.f20469C;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: a */
    public void mo47858a() {
        this.f20472F = true;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.AbstractC6741c
    /* renamed from: b */
    public void mo47856b() throws IOException, InterruptedException {
        m49198c();
        if (!this.f20472F) {
            if (!this.f20481s) {
                m49195h();
            }
            this.f20473G = true;
        }
    }

    /* JADX WARN: Finally extract failed */
    /* renamed from: c */
    private void m49198c() throws IOException, InterruptedException {
        C6785j jVar;
        if (!this.f20471E && (jVar = this.f20478p) != null) {
            C6785j a = jVar.m47904a(this.f20468B);
            try {
                C6091b bVar = new C6091b(this.f20477o, a.f22353e, this.f20477o.mo47849a(a));
                int i = 0;
                while (i == 0 && !this.f20472F) {
                    i = this.f20484v.mo49130a(bVar, (C6198l) null);
                }
                this.f20468B = (int) (bVar.mo50436c() - this.f20478p.f22353e);
                C6812ad.m47782a(this.f20477o);
                this.f20471E = true;
            } catch (Throwable th) {
                C6812ad.m47782a(this.f20477o);
                throw th;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0061 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0038, B:17:0x004c, B:19:0x0050, B:21:0x0061, B:22:0x0068, B:23:0x006a, B:25:0x006f, B:30:0x0090, B:27:0x0076, B:29:0x007a), top: B:36:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0068 A[Catch: all -> 0x00a2, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0038, B:17:0x004c, B:19:0x0050, B:21:0x0061, B:22:0x0068, B:23:0x006a, B:25:0x006f, B:30:0x0090, B:27:0x0076, B:29:0x007a), top: B:36:0x0038 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x006f A[Catch: all -> 0x00a2, TRY_LEAVE, TryCatch #1 {all -> 0x00a2, blocks: (B:15:0x0038, B:17:0x004c, B:19:0x0050, B:21:0x0061, B:22:0x0068, B:23:0x006a, B:25:0x006f, B:30:0x0090, B:27:0x0076, B:29:0x007a), top: B:36:0x0038 }] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void m49195h() throws java.io.IOException, java.lang.InterruptedException {
        /*
            r13 = this;
            boolean r0 = r13.f20479q
            r1 = 1
            r2 = 0
            if (r0 == 0) goto Le
            com.google.android.exoplayer2.upstream.j r0 = r13.f19916b
            int r3 = r13.f20469C
            if (r3 == 0) goto L17
            r3 = 1
            goto L18
        Le:
            com.google.android.exoplayer2.upstream.j r0 = r13.f19916b
            int r3 = r13.f20469C
            long r3 = (long) r3
            com.google.android.exoplayer2.upstream.j r0 = r0.m47904a(r3)
        L17:
            r3 = 0
        L18:
            boolean r4 = r13.f20480r
            if (r4 != 0) goto L22
            com.google.android.exoplayer2.util.aa r4 = r13.f20482t
            r4.m47812e()
            goto L38
        L22:
            com.google.android.exoplayer2.util.aa r4 = r13.f20482t
            long r4 = r4.m47820a()
            r6 = 9223372036854775807(0x7fffffffffffffff, double:NaN)
            int r8 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r8 != 0) goto L38
            com.google.android.exoplayer2.util.aa r4 = r13.f20482t
            long r5 = r13.f19921g
            r4.m47819a(r5)
        L38:
            com.google.android.exoplayer2.extractor.b r4 = new com.google.android.exoplayer2.extractor.b     // Catch: java.lang.Throwable -> La2
            com.google.android.exoplayer2.upstream.h r8 = r13.f19923i     // Catch: java.lang.Throwable -> La2
            long r9 = r0.f22353e     // Catch: java.lang.Throwable -> La2
            com.google.android.exoplayer2.upstream.h r5 = r13.f19923i     // Catch: java.lang.Throwable -> La2
            long r11 = r5.mo47849a(r0)     // Catch: java.lang.Throwable -> La2
            r7 = r4
            r7.<init>(r8, r9, r11)     // Catch: java.lang.Throwable -> La2
            boolean r0 = r13.f20485w     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L6d
            boolean r0 = r13.f20470D     // Catch: java.lang.Throwable -> La2
            if (r0 != 0) goto L6d
            long r5 = r13.m49201a(r4)     // Catch: java.lang.Throwable -> La2
            r13.f20470D = r1     // Catch: java.lang.Throwable -> La2
            com.google.android.exoplayer2.source.hls.m r0 = r13.f20467A     // Catch: java.lang.Throwable -> La2
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 == 0) goto L68
            com.google.android.exoplayer2.util.aa r1 = r13.f20482t     // Catch: java.lang.Throwable -> La2
            long r5 = r1.m47817b(r5)     // Catch: java.lang.Throwable -> La2
            goto L6a
        L68:
            long r5 = r13.f19921g     // Catch: java.lang.Throwable -> La2
        L6a:
            r0.m49154b(r5)     // Catch: java.lang.Throwable -> La2
        L6d:
            if (r3 == 0) goto L74
            int r0 = r13.f20469C     // Catch: java.lang.Throwable -> La2
            r4.mo50440b(r0)     // Catch: java.lang.Throwable -> La2
        L74:
            if (r2 != 0) goto L90
            boolean r0 = r13.f20472F     // Catch: java.lang.Throwable -> L82
            if (r0 != 0) goto L90
            com.google.android.exoplayer2.extractor.e r0 = r13.f20484v     // Catch: java.lang.Throwable -> L82
            r1 = 0
            int r2 = r0.mo49130a(r4, r1)     // Catch: java.lang.Throwable -> L82
            goto L74
        L82:
            r0 = move-exception
            long r1 = r4.mo50436c()     // Catch: java.lang.Throwable -> La2
            com.google.android.exoplayer2.upstream.j r3 = r13.f19916b     // Catch: java.lang.Throwable -> La2
            long r3 = r3.f22353e     // Catch: java.lang.Throwable -> La2
            long r1 = r1 - r3
            int r2 = (int) r1     // Catch: java.lang.Throwable -> La2
            r13.f20469C = r2     // Catch: java.lang.Throwable -> La2
            throw r0     // Catch: java.lang.Throwable -> La2
        L90:
            long r0 = r4.mo50436c()     // Catch: java.lang.Throwable -> La2
            com.google.android.exoplayer2.upstream.j r2 = r13.f19916b     // Catch: java.lang.Throwable -> La2
            long r2 = r2.f22353e     // Catch: java.lang.Throwable -> La2
            long r0 = r0 - r2
            int r1 = (int) r0     // Catch: java.lang.Throwable -> La2
            r13.f20469C = r1     // Catch: java.lang.Throwable -> La2
            com.google.android.exoplayer2.upstream.h r0 = r13.f19923i
            com.google.android.exoplayer2.util.C6812ad.m47782a(r0)
            return
        La2:
            r0 = move-exception
            com.google.android.exoplayer2.upstream.h r1 = r13.f19923i
            com.google.android.exoplayer2.util.C6812ad.m47782a(r1)
            goto Laa
        La9:
            throw r0
        Laa:
            goto La9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.C6490i.m49195h():void");
    }

    /* renamed from: a */
    private long m49201a(AbstractC6140f fVar) throws IOException, InterruptedException {
        Metadata a;
        fVar.mo50447a();
        if (!fVar.mo50437b(this.f20488z.f22633a, 0, 10, true)) {
            return C6011c.f17743b;
        }
        this.f20488z.m47605a(10);
        if (this.f20488z.m47583m() != C6287a.f19613b) {
            return C6011c.f17743b;
        }
        this.f20488z.m47594d(3);
        int x = this.f20488z.m47572x();
        int i = x + 10;
        if (i > this.f20488z.m47593e()) {
            byte[] bArr = this.f20488z.f22633a;
            this.f20488z.m47605a(i);
            System.arraycopy(bArr, 0, this.f20488z.f22633a, 0, 10);
        }
        if (!fVar.mo50437b(this.f20488z.f22633a, 10, x, true) || (a = this.f20487y.m49896a(this.f20488z.f22633a, x)) == null) {
            return C6011c.f17743b;
        }
        int a2 = a.m49943a();
        for (int i2 = 0; i2 < a2; i2++) {
            Metadata.Entry a3 = a.m49942a(i2);
            if (a3 instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) a3;
                if (f20465m.equals(privFrame.f19606b)) {
                    System.arraycopy(privFrame.f19607c, 0, this.f20488z.f22633a, 0, 8);
                    this.f20488z.m47605a(8);
                    return this.f20488z.m47575u() & 8589934591L;
                }
            }
        }
        return C6011c.f17743b;
    }

    /* renamed from: a */
    private static AbstractC6782h m49199a(AbstractC6782h hVar, byte[] bArr, byte[] bArr2) {
        return bArr != null ? new C6475a(hVar, bArr, bArr2) : hVar;
    }
}
