package okio;

/* loaded from: classes3.dex */
public final class Segment {

    /* renamed from: a */
    public final byte[] f42243a;

    /* renamed from: b */
    public int f42244b;

    /* renamed from: c */
    public int f42245c;

    /* renamed from: d */
    public boolean f42246d;

    /* renamed from: e */
    public boolean f42247e;

    /* renamed from: f */
    public Segment f42248f;

    /* renamed from: g */
    public Segment f42249g;

    public Segment() {
        this.f42243a = new byte[8192];
        this.f42247e = true;
        this.f42246d = false;
    }

    /* renamed from: a */
    public final Segment m2453a(Segment segment) {
        segment.f42249g = this;
        segment.f42248f = this.f42248f;
        this.f42248f.f42249g = segment;
        this.f42248f = segment;
        return segment;
    }

    /* renamed from: b */
    public final Segment m2451b() {
        Segment segment = this.f42248f;
        if (segment == this) {
            segment = null;
        }
        Segment segment2 = this.f42249g;
        segment2.f42248f = this.f42248f;
        this.f42248f.f42249g = segment2;
        this.f42248f = null;
        this.f42249g = null;
        return segment;
    }

    /* renamed from: c */
    public final Segment m2450c() {
        this.f42246d = true;
        return new Segment(this.f42243a, this.f42244b, this.f42245c, true, false);
    }

    /* renamed from: d */
    public final Segment m2449d() {
        return new Segment((byte[]) this.f42243a.clone(), this.f42244b, this.f42245c, false, true);
    }

    public Segment(byte[] bArr, int i, int i2, boolean z, boolean z2) {
        this.f42243a = bArr;
        this.f42244b = i;
        this.f42245c = i2;
        this.f42246d = z;
        this.f42247e = z2;
    }

    /* renamed from: a */
    public final Segment m2454a(int i) {
        Segment segment;
        if (i <= 0 || i > this.f42245c - this.f42244b) {
            throw new IllegalArgumentException();
        }
        if (i >= 1024) {
            segment = m2450c();
        } else {
            segment = SegmentPool.m2448a();
            System.arraycopy(this.f42243a, this.f42244b, segment.f42243a, 0, i);
        }
        segment.f42245c = segment.f42244b + i;
        this.f42244b += i;
        this.f42249g.m2453a(segment);
        return segment;
    }

    /* renamed from: a */
    public final void m2455a() {
        Segment segment = this.f42249g;
        if (segment == this) {
            throw new IllegalStateException();
        } else if (segment.f42247e) {
            int i = this.f42245c - this.f42244b;
            if (i <= (8192 - segment.f42245c) + (segment.f42246d ? 0 : segment.f42244b)) {
                m2452a(this.f42249g, i);
                m2451b();
                SegmentPool.m2447a(this);
            }
        }
    }

    /* renamed from: a */
    public final void m2452a(Segment segment, int i) {
        if (segment.f42247e) {
            int i2 = segment.f42245c;
            if (i2 + i > 8192) {
                if (!segment.f42246d) {
                    int i3 = segment.f42244b;
                    if ((i2 + i) - i3 <= 8192) {
                        byte[] bArr = segment.f42243a;
                        System.arraycopy(bArr, i3, bArr, 0, i2 - i3);
                        segment.f42245c -= segment.f42244b;
                        segment.f42244b = 0;
                    } else {
                        throw new IllegalArgumentException();
                    }
                } else {
                    throw new IllegalArgumentException();
                }
            }
            System.arraycopy(this.f42243a, this.f42244b, segment.f42243a, segment.f42245c, i);
            segment.f42245c += i;
            this.f42244b += i;
            return;
        }
        throw new IllegalArgumentException();
    }
}
