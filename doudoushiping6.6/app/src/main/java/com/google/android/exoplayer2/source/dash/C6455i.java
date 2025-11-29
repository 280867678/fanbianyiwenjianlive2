package com.google.android.exoplayer2.source.dash;

import com.google.android.exoplayer2.C6011c;
import com.google.android.exoplayer2.C6300n;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.emsg.C6276b;
import com.google.android.exoplayer2.p194c.C6033e;
import com.google.android.exoplayer2.source.AbstractC6588x;
import com.google.android.exoplayer2.source.dash.p205a.C6411e;
import com.google.android.exoplayer2.util.C6812ad;
import java.io.IOException;

/* renamed from: com.google.android.exoplayer2.source.dash.i */
/* loaded from: classes4.dex */
final class C6455i implements AbstractC6588x {

    /* renamed from: a */
    private final Format f20325a;

    /* renamed from: c */
    private long[] f20327c;

    /* renamed from: d */
    private boolean f20328d;

    /* renamed from: e */
    private C6411e f20329e;

    /* renamed from: f */
    private boolean f20330f;

    /* renamed from: g */
    private int f20331g;

    /* renamed from: b */
    private final C6276b f20326b = new C6276b();

    /* renamed from: h */
    private long f20332h = C6011c.f17743b;

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: b */
    public boolean mo48773b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: c */
    public void mo48772c() throws IOException {
    }

    public C6455i(C6411e eVar, Format format, boolean z) {
        this.f20325a = format;
        this.f20329e = eVar;
        this.f20327c = eVar.f20143b;
        m49309a(eVar, z);
    }

    /* renamed from: a */
    public String m49310a() {
        return this.f20329e.m49448a();
    }

    /* renamed from: a */
    public void m49309a(C6411e eVar, boolean z) {
        int i = this.f20331g;
        long j = i == 0 ? -9223372036854775807L : this.f20327c[i - 1];
        this.f20328d = z;
        this.f20329e = eVar;
        this.f20327c = eVar.f20143b;
        long j2 = this.f20332h;
        if (j2 != C6011c.f17743b) {
            m49308b(j2);
        } else if (j != C6011c.f17743b) {
            this.f20331g = C6812ad.m47746b(this.f20327c, j, false, false);
        }
    }

    /* renamed from: b */
    public void m49308b(long j) {
        boolean z = false;
        this.f20331g = C6812ad.m47746b(this.f20327c, j, true, false);
        if (this.f20328d && this.f20331g == this.f20327c.length) {
            z = true;
        }
        if (!z) {
            j = C6011c.f17743b;
        }
        this.f20332h = j;
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: a */
    public int mo48775a(C6300n nVar, C6033e eVar, boolean z) {
        if (z || !this.f20330f) {
            nVar.f19675a = this.f20325a;
            this.f20330f = true;
            return -5;
        }
        int i = this.f20331g;
        if (i != this.f20327c.length) {
            this.f20331g = i + 1;
            byte[] a = this.f20326b.m49932a(this.f20329e.f20142a[i], this.f20329e.f20146e);
            if (a == null) {
                return -3;
            }
            eVar.m50764e(a.length);
            eVar.m50775d_(1);
            eVar.f17825e.put(a);
            eVar.f17826f = this.f20327c[i];
            return -4;
        } else if (this.f20328d) {
            return -3;
        } else {
            eVar.m50775d_(4);
            return -4;
        }
    }

    @Override // com.google.android.exoplayer2.source.AbstractC6588x
    /* renamed from: a_ */
    public int mo48774a_(long j) {
        int max = Math.max(this.f20331g, C6812ad.m47746b(this.f20327c, j, true, false));
        int i = max - this.f20331g;
        this.f20331g = max;
        return i;
    }
}
