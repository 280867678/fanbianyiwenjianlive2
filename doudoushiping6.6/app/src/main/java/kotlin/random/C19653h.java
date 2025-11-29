package kotlin.random;

import kotlin.AbstractC19741t;

@AbstractC19741t(m10024a = 1, m10023b = {1, 1, 15}, m10022c = {1, 0, 3}, m10021d = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\b\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0010\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B7\b\u0000\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\r\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u0003H\u0016J\b\u0010\u000f\u001a\u00020\u0003H\u0016R\u000e\u0010\u000b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0003X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m10020e = {"Lkotlin/random/XorWowRandom;", "Lkotlin/random/Random;", "seed1", "", "seed2", "(II)V", "x", "y", "z", "w", "v", "addend", "(IIIIII)V", "nextBits", "bitCount", "nextInt", "kotlin-stdlib"})
/* renamed from: kotlin.random.h */
/* loaded from: classes.dex */
public final class C19653h extends AbstractC19648e {

    /* renamed from: c */
    private int f60212c;

    /* renamed from: d */
    private int f60213d;

    /* renamed from: e */
    private int f60214e;

    /* renamed from: f */
    private int f60215f;

    /* renamed from: g */
    private int f60216g;

    /* renamed from: h */
    private int f60217h;

    public C19653h(int i, int i2, int i3, int i4, int i5, int i6) {
        this.f60212c = i;
        this.f60213d = i2;
        this.f60214e = i3;
        this.f60215f = i4;
        this.f60216g = i5;
        this.f60217h = i6;
        if (((((this.f60212c | this.f60213d) | this.f60214e) | this.f60215f) | this.f60216g) != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                mo10355b();
            }
            return;
        }
        throw new IllegalArgumentException("Initial state must have at least one non-zero element.".toString());
    }

    public C19653h(int i, int i2) {
        this(i, i2, 0, 0, i ^ (-1), (i << 10) ^ (i2 >>> 4));
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: b */
    public int mo10355b() {
        int i = this.f60212c;
        int i2 = i ^ (i >>> 2);
        this.f60212c = this.f60213d;
        this.f60213d = this.f60214e;
        this.f60214e = this.f60215f;
        int i3 = this.f60216g;
        this.f60215f = i3;
        int i4 = ((i2 ^ (i2 << 1)) ^ i3) ^ (i3 << 4);
        this.f60216g = i4;
        this.f60217h += 362437;
        return i4 + this.f60217h;
    }

    @Override // kotlin.random.AbstractC19648e
    /* renamed from: a */
    public int mo10356a(int i) {
        return C19651f.m10378a(mo10355b(), i);
    }
}
