package com.google.android.exoplayer2.extractor.p200d;

import com.google.android.exoplayer2.extractor.AbstractC6140f;
import com.google.android.exoplayer2.util.C6808a;
import com.google.android.exoplayer2.util.C6836r;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: com.google.android.exoplayer2.extractor.d.d */
/* loaded from: classes4.dex */
final class C6122d {

    /* renamed from: a */
    private final C6123e f18363a = new C6123e();

    /* renamed from: b */
    private final C6836r f18364b = new C6836r(new byte[C6123e.f18370c], 0);

    /* renamed from: c */
    private int f18365c = -1;

    /* renamed from: d */
    private int f18366d;

    /* renamed from: e */
    private boolean f18367e;

    /* renamed from: a */
    public void m50500a() {
        this.f18363a.m50494a();
        this.f18364b.m47606a();
        this.f18365c = -1;
        this.f18367e = false;
    }

    /* renamed from: a */
    public boolean m50498a(AbstractC6140f fVar) throws IOException, InterruptedException {
        int i;
        C6808a.m47822b(fVar != null);
        if (this.f18367e) {
            this.f18367e = false;
            this.f18364b.m47606a();
        }
        while (!this.f18367e) {
            if (this.f18365c < 0) {
                if (!this.f18363a.m50493a(fVar, true)) {
                    return false;
                }
                int i2 = this.f18363a.f18380l;
                if ((this.f18363a.f18374f & 1) == 1 && this.f18364b.m47597c() == 0) {
                    i2 += m50499a(0);
                    i = this.f18366d + 0;
                } else {
                    i = 0;
                }
                fVar.mo50440b(i2);
                this.f18365c = i;
            }
            int a = m50499a(this.f18365c);
            int i3 = this.f18365c + this.f18366d;
            if (a > 0) {
                if (this.f18364b.m47593e() < this.f18364b.m47597c() + a) {
                    C6836r rVar = this.f18364b;
                    rVar.f22633a = Arrays.copyOf(rVar.f22633a, this.f18364b.m47597c() + a);
                }
                fVar.mo50438b(this.f18364b.f22633a, this.f18364b.m47597c(), a);
                C6836r rVar2 = this.f18364b;
                rVar2.m47598b(rVar2.m47597c() + a);
                this.f18367e = this.f18363a.f18382n[i3 + (-1)] != 255;
            }
            if (i3 == this.f18363a.f18379k) {
                i3 = -1;
            }
            this.f18365c = i3;
        }
        return true;
    }

    /* renamed from: b */
    public C6123e m50497b() {
        return this.f18363a;
    }

    /* renamed from: c */
    public C6836r m50496c() {
        return this.f18364b;
    }

    /* renamed from: d */
    public void m50495d() {
        if (this.f18364b.f22633a.length != 65025) {
            C6836r rVar = this.f18364b;
            rVar.f22633a = Arrays.copyOf(rVar.f22633a, Math.max((int) C6123e.f18370c, this.f18364b.m47597c()));
        }
    }

    /* renamed from: a */
    private int m50499a(int i) {
        int i2 = 0;
        this.f18366d = 0;
        while (this.f18366d + i < this.f18363a.f18379k) {
            int[] iArr = this.f18363a.f18382n;
            int i3 = this.f18366d;
            this.f18366d = i3 + 1;
            int i4 = iArr[i3 + i];
            i2 += i4;
            if (i4 != 255) {
                break;
            }
        }
        return i2;
    }
}
