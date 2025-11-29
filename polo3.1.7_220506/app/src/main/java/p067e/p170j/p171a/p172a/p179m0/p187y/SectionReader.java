package p067e.p170j.p171a.p172a.p179m0.p187y;

import android.support.p001v4.view.InputDeviceCompat;
import p067e.p170j.p171a.p172a.p179m0.ExtractorOutput;
import p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader;
import p067e.p170j.p171a.p172a.p219w0.C4643i0;
import p067e.p170j.p171a.p172a.p219w0.ParsableByteArray;
import p067e.p170j.p171a.p172a.p219w0.TimestampAdjuster;

/* renamed from: e.j.a.a.m0.y.y */
/* loaded from: classes.dex */
public final class SectionReader implements TsPayloadReader {

    /* renamed from: a */
    public final SectionPayloadReader f14782a;

    /* renamed from: b */
    public final ParsableByteArray f14783b = new ParsableByteArray(32);

    /* renamed from: c */
    public int f14784c;

    /* renamed from: d */
    public int f14785d;

    /* renamed from: e */
    public boolean f14786e;

    /* renamed from: f */
    public boolean f14787f;

    public SectionReader(SectionPayloadReader xVar) {
        this.f14782a = xVar;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader
    /* renamed from: a */
    public void mo7810a(TimestampAdjuster f0Var, ExtractorOutput iVar, TsPayloadReader.C4463d dVar) {
        this.f14782a.mo7813a(f0Var, iVar, dVar);
        this.f14787f = true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader
    /* renamed from: a */
    public void mo7811a() {
        this.f14787f = true;
    }

    @Override // p067e.p170j.p171a.p172a.p179m0.p187y.TsPayloadReader
    /* renamed from: a */
    public void mo7809a(ParsableByteArray vVar, int i) {
        boolean z = (i & 1) != 0;
        int u = z ? vVar.m6098u() + vVar.m6120c() : -1;
        if (this.f14787f) {
            if (z) {
                this.f14787f = false;
                vVar.m6115e(u);
                this.f14785d = 0;
            } else {
                return;
            }
        }
        while (vVar.m6129a() > 0) {
            int i2 = this.f14785d;
            if (i2 < 3) {
                if (i2 == 0) {
                    int u2 = vVar.m6098u();
                    vVar.m6115e(vVar.m6120c() - 1);
                    if (u2 == 255) {
                        this.f14787f = true;
                        return;
                    }
                }
                int min = Math.min(vVar.m6129a(), 3 - this.f14785d);
                vVar.m6123a(this.f14783b.f16474a, this.f14785d, min);
                this.f14785d += min;
                if (this.f14785d == 3) {
                    this.f14783b.m6119c(3);
                    this.f14783b.m6113f(1);
                    int u3 = this.f14783b.m6098u();
                    int u4 = this.f14783b.m6098u();
                    this.f14786e = (u3 & 128) != 0;
                    this.f14784c = (((u3 & 15) << 8) | u4) + 3;
                    int b = this.f14783b.m6122b();
                    int i3 = this.f14784c;
                    if (b < i3) {
                        ParsableByteArray vVar2 = this.f14783b;
                        byte[] bArr = vVar2.f16474a;
                        vVar2.m6119c(Math.min((int) InputDeviceCompat.SOURCE_TOUCHSCREEN, Math.max(i3, bArr.length * 2)));
                        System.arraycopy(bArr, 0, this.f14783b.f16474a, 0, 3);
                    }
                }
            } else {
                int min2 = Math.min(vVar.m6129a(), this.f14784c - this.f14785d);
                vVar.m6123a(this.f14783b.f16474a, this.f14785d, min2);
                this.f14785d += min2;
                int i4 = this.f14785d;
                int i5 = this.f14784c;
                if (i4 != i5) {
                    continue;
                } else {
                    if (!this.f14786e) {
                        this.f14783b.m6119c(i5);
                    } else if (C4643i0.m6250a(this.f14783b.f16474a, 0, i5, -1) != 0) {
                        this.f14787f = true;
                        return;
                    } else {
                        this.f14783b.m6119c(this.f14784c - 4);
                    }
                    this.f14782a.mo7812a(this.f14783b);
                    this.f14785d = 0;
                }
            }
        }
    }
}
