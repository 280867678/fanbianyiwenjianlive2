package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.extractor.AbstractC6199m;
import com.google.android.exoplayer2.extractor.C6233n;
import com.google.android.exoplayer2.extractor.p200d.AbstractC6126h;
import com.google.android.exoplayer2.util.C6812ad;
import com.google.android.exoplayer2.util.C6823i;
import com.google.android.exoplayer2.util.C6828n;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import kotlin.jvm.internal.C19592n;

/* renamed from: com.google.android.exoplayer2.extractor.d.b */
/* loaded from: classes4.dex */
final class C6118b extends AbstractC6126h {

    /* renamed from: a */
    private static final byte f18346a = -1;

    /* renamed from: b */
    private static final byte f18347b = 3;

    /* renamed from: c */
    private static final int f18348c = 4;

    /* renamed from: d */
    private C6823i f18349d;

    /* renamed from: e */
    private C6119a f18350e;

    /* renamed from: a */
    public static boolean m50507a(C6836r rVar) {
        return rVar.m47599b() >= 5 && rVar.m47588h() == 127 && rVar.m47579q() == 1179402563;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: a */
    public void mo50466a(boolean z) {
        super.mo50466a(z);
        if (z) {
            this.f18349d = null;
            this.f18350e = null;
        }
    }

    /* renamed from: a */
    private static boolean m50506a(byte[] bArr) {
        return bArr[0] == -1;
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: b */
    protected long mo50465b(C6836r rVar) {
        if (!m50506a(rVar.f22633a)) {
            return -1L;
        }
        return m50505c(rVar);
    }

    @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6126h
    /* renamed from: a */
    protected boolean mo50467a(C6836r rVar, long j, AbstractC6126h.C6128a aVar) throws IOException, InterruptedException {
        byte[] bArr = rVar.f22633a;
        if (this.f18349d == null) {
            this.f18349d = new C6823i(bArr, 17);
            byte[] copyOfRange = Arrays.copyOfRange(bArr, 9, rVar.m47597c());
            copyOfRange[4] = C19592n.f60139a;
            aVar.f18406a = Format.m51130a(null, C6828n.f22544K, null, -1, this.f18349d.m47666b(), this.f18349d.f22525f, this.f18349d.f22524e, Collections.singletonList(copyOfRange), null, 0, null);
            return true;
        } else if ((bArr[0] & C19592n.f60140b) == 3) {
            this.f18350e = new C6119a();
            this.f18350e.m50504a(rVar);
            return true;
        } else if (!m50506a(bArr)) {
            return true;
        } else {
            C6119a aVar2 = this.f18350e;
            if (aVar2 != null) {
                aVar2.m50503c(j);
                aVar.f18407b = this.f18350e;
            }
            return false;
        }
    }

    /* renamed from: c */
    private int m50505c(C6836r rVar) {
        int i;
        int i2;
        int i3 = (rVar.f22633a[2] & 255) >> 4;
        switch (i3) {
            case 1:
                return 192;
            case 2:
            case 3:
            case 4:
            case 5:
                i = 576;
                i2 = i3 - 2;
                break;
            case 6:
            case 7:
                rVar.m47594d(4);
                rVar.m47607F();
                int h = i3 == 6 ? rVar.m47588h() : rVar.m47587i();
                rVar.m47596c(0);
                return h + 1;
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                i = 256;
                i2 = i3 - 8;
                break;
            default:
                return -1;
        }
        return i << i2;
    }

    /* renamed from: com.google.android.exoplayer2.extractor.d.b$a */
    /* loaded from: classes4.dex */
    private class C6119a implements AbstractC6124f, AbstractC6199m {

        /* renamed from: b */
        private static final int f18351b = 1;

        /* renamed from: c */
        private static final int f18352c = 18;

        /* renamed from: d */
        private long[] f18354d;

        /* renamed from: e */
        private long[] f18355e;

        /* renamed from: f */
        private long f18356f = -1;

        /* renamed from: g */
        private long f18357g = -1;

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: a */
        public boolean mo50192a() {
            return true;
        }

        @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
        /* renamed from: c */
        public AbstractC6199m mo50480c() {
            return this;
        }

        public C6119a() {
        }

        /* renamed from: c */
        public void m50503c(long j) {
            this.f18356f = j;
        }

        /* renamed from: a */
        public void m50504a(C6836r rVar) {
            rVar.m47594d(1);
            int m = rVar.m47583m() / 18;
            this.f18354d = new long[m];
            this.f18355e = new long[m];
            for (int i = 0; i < m; i++) {
                this.f18354d[i] = rVar.m47575u();
                this.f18355e[i] = rVar.m47575u();
                rVar.m47594d(2);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
        /* renamed from: a */
        public long mo50481a(AbstractC6140f fVar) throws IOException, InterruptedException {
            long j = this.f18357g;
            if (j < 0) {
                return -1L;
            }
            long j2 = -(j + 2);
            this.f18357g = -1L;
            return j2;
        }

        @Override // com.google.android.exoplayer2.extractor.p200d.AbstractC6124f
        /* renamed from: a */
        public long mo50482a(long j) {
            long b = C6118b.this.m50484b(j);
            this.f18357g = this.f18354d[C6812ad.m47762a(this.f18354d, b, true, true)];
            return b;
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: b */
        public AbstractC6199m.C6200a mo50181b(long j) {
            int a = C6812ad.m47762a(this.f18354d, C6118b.this.m50484b(j), true, true);
            long a2 = C6118b.this.m50489a(this.f18354d[a]);
            C6233n nVar = new C6233n(a2, this.f18356f + this.f18355e[a]);
            if (a2 < j) {
                long[] jArr = this.f18354d;
                if (a != jArr.length - 1) {
                    int i = a + 1;
                    return new AbstractC6199m.C6200a(nVar, new C6233n(C6118b.this.m50489a(jArr[i]), this.f18356f + this.f18355e[i]));
                }
            }
            return new AbstractC6199m.C6200a(nVar);
        }

        @Override // com.google.android.exoplayer2.extractor.AbstractC6199m
        /* renamed from: b */
        public long mo50183b() {
            return C6118b.this.f18349d.m47665c();
        }
    }
}
