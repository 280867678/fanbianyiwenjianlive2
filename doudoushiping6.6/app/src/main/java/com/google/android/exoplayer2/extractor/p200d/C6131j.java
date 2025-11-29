package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.p200d.AbstractC6126h;
import com.google.android.exoplayer2.extractor.p200d.C6133k;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.ArrayList;

/* renamed from: com.google.android.exoplayer2.extractor.d.j */
/* loaded from: classes4.dex */
final class C6131j extends AbstractC6126h {

    /* renamed from: a */
    private C6132a f18412a;

    /* renamed from: b */
    private int f18413b;

    /* renamed from: c */
    private boolean f18414c;

    /* renamed from: d */
    private C6133k.C6137d f18415d;

    /* renamed from: e */
    private C6133k.C6135b f18416e;

    /* renamed from: a */
    static int m50471a(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    /* renamed from: a */
    public static boolean m50469a(C6836r rVar) {
        try {
            return C6133k.m50460a(1, rVar, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: a */
    public void mo50466a(boolean z) {
        super.mo50466a(z);
        if (z) {
            this.f18412a = null;
            this.f18415d = null;
            this.f18416e = null;
        }
        this.f18413b = 0;
        this.f18414c = false;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: c */
    public void mo50464c(long j) {
        super.mo50464c(j);
        int i = 0;
        this.f18414c = j != 0;
        C6133k.C6137d dVar = this.f18415d;
        if (dVar != null) {
            i = dVar.f18441g;
        }
        this.f18413b = i;
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: b */
    protected long mo50465b(C6836r rVar) {
        int i = 0;
        if ((rVar.f22633a[0] & 1) == 1) {
            return -1L;
        }
        int a = m50470a(rVar.f22633a[0], this.f18412a);
        if (this.f18414c) {
            i = (this.f18413b + a) / 4;
        }
        long j = i;
        m50468a(rVar, j);
        this.f18414c = true;
        this.f18413b = a;
        return j;
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: a */
    protected boolean mo50467a(C6836r rVar, long j, AbstractC6126h.C6128a aVar) throws IOException, InterruptedException {
        if (this.f18412a != null) {
            return false;
        }
        this.f18412a = m50463c(rVar);
        if (this.f18412a == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f18412a.f18417a.f18444j);
        arrayList.add(this.f18412a.f18419c);
        aVar.f18406a = Format.m51130a(null, C6828n.f22540G, null, this.f18412a.f18417a.f18439e, -1, this.f18412a.f18417a.f18436b, (int) this.f18412a.f18417a.f18437c, arrayList, null, 0, null);
        return true;
    }

    /* renamed from: c */
    C6132a m50463c(C6836r rVar) throws IOException {
        if (this.f18415d == null) {
            this.f18415d = C6133k.m50457a(rVar);
            return null;
        } else if (this.f18416e == null) {
            this.f18416e = C6133k.m50454b(rVar);
            return null;
        } else {
            byte[] bArr = new byte[rVar.m47597c()];
            System.arraycopy(rVar.f22633a, 0, bArr, 0, rVar.m47597c());
            C6133k.C6136c[] a = C6133k.m50456a(rVar, this.f18415d.f18436b);
            return new C6132a(this.f18415d, this.f18416e, bArr, a, C6133k.m50462a(a.length - 1));
        }
    }

    /* renamed from: a */
    static void m50468a(C6836r rVar, long j) {
        rVar.m47598b(rVar.m47597c() + 4);
        rVar.f22633a[rVar.m47597c() - 4] = (byte) (j & 255);
        rVar.f22633a[rVar.m47597c() - 3] = (byte) ((j >>> 8) & 255);
        rVar.f22633a[rVar.m47597c() - 2] = (byte) ((j >>> 16) & 255);
        rVar.f22633a[rVar.m47597c() - 1] = (byte) ((j >>> 24) & 255);
    }

    /* renamed from: a */
    private static int m50470a(byte b, C6132a aVar) {
        if (!aVar.f18420d[m50471a(b, aVar.f18421e, 1)].f18431a) {
            return aVar.f18417a.f18441g;
        }
        return aVar.f18417a.f18442h;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.google.android.exoplayer2.extractor.d.j$a */
    /* loaded from: classes4.dex */
    public static final class C6132a {

        /* renamed from: a */
        public final C6133k.C6137d f18417a;

        /* renamed from: b */
        public final C6133k.C6135b f18418b;

        /* renamed from: c */
        public final byte[] f18419c;

        /* renamed from: d */
        public final C6133k.C6136c[] f18420d;

        /* renamed from: e */
        public final int f18421e;

        public C6132a(C6133k.C6137d dVar, C6133k.C6135b bVar, byte[] bArr, C6133k.C6136c[] cVarArr, int i) {
            this.f18417a = dVar;
            this.f18418b = bVar;
            this.f18419c = bArr;
            this.f18420d = cVarArr;
            this.f18421e = i;
        }
    }
}
