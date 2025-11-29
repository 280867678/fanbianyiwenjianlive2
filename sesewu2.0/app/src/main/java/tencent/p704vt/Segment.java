package tencent.p704vt;

import androidx.recyclerview.widget.RecyclerView;
import javax.annotation.Nullable;

/* renamed from: tencent.vt.u */
/* loaded from: classes.dex */
public final class Segment {

    /* renamed from: a */
    public final byte[] f22823a;

    /* renamed from: b */
    public int f22824b;

    /* renamed from: c */
    public int f22825c;

    /* renamed from: d */
    public boolean f22826d;

    /* renamed from: e */
    public boolean f22827e;

    /* renamed from: f */
    public Segment f22828f;

    /* renamed from: g */
    public Segment f22829g;

    public Segment() {
        this.f22823a = new byte[RecyclerView.AbstractC0155d0.FLAG_BOUNCED_FROM_HIDDEN_LIST];
        this.f22827e = true;
        this.f22826d = false;
    }

    @Nullable
    /* renamed from: a */
    public final Segment m2062a() {
        Segment uVar = this.f22828f;
        Segment uVar2 = uVar != this ? uVar : null;
        Segment uVar3 = this.f22829g;
        uVar3.f22828f = uVar;
        this.f22828f.f22829g = uVar3;
        this.f22828f = null;
        this.f22829g = null;
        return uVar2;
    }

    /* renamed from: b */
    public final Segment m2061b(Segment uVar) {
        uVar.f22829g = this;
        uVar.f22828f = this.f22828f;
        this.f22828f.f22829g = uVar;
        this.f22828f = uVar;
        return uVar;
    }

    /* renamed from: c */
    public final Segment m2060c() {
        this.f22826d = true;
        return new Segment(this.f22823a, this.f22824b, this.f22825c, true, false);
    }

    /* renamed from: d */
    public final void m2059d(Segment uVar, int i) {
        if (uVar.f22827e) {
            int i2 = uVar.f22825c;
            if (i2 + i > 8192) {
                if (!uVar.f22826d) {
                    int i3 = uVar.f22824b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = uVar.f22823a;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        uVar.f22825c -= uVar.f22824b;
                        uVar.f22824b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f22823a, this.f22824b, uVar.f22823a, uVar.f22825c, i);
            uVar.f22825c += i;
            this.f22824b += i;
            return;
        }
        throw new IllegalArgumentException();
    }

    public Segment(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f22823a = bArr;
        this.f22824b = i;
        this.f22825c = i2;
        this.f22826d = z;
        this.f22827e = z2;
    }
}
