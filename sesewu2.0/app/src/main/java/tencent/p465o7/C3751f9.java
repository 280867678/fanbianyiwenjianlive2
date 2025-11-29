package tencent.p465o7;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.f9 */
/* loaded from: classes.dex */
public final class C3751f9 implements AbstractC3960t8 {

    /* renamed from: a */
    public final AbstractC4005w8 f15652a;

    /* renamed from: b */
    public final String f15653b;

    /* renamed from: c */
    public final Object[] f15654c;

    /* renamed from: d */
    public final int f15655d;

    public C3751f9(AbstractC4005w8 w8Var, String str, Object[] objArr) {
        this.f15652a = w8Var;
        this.f15653b = str;
        this.f15654c = objArr;
        char charAt = str.charAt(0);
        if (charAt < 55296) {
            this.f15655d = charAt;
            return;
        }
        int i = charAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            i3++;
            char charAt2 = str.charAt(i3);
            if (charAt2 >= 55296) {
                i |= (charAt2 & 8191) << i2;
                i2 += 13;
            } else {
                this.f15655d = i | (charAt2 << i2);
                return;
            }
        }
    }

    @Override // tencent.p465o7.AbstractC3960t8
    /* renamed from: c */
    public final AbstractC4005w8 mo5686c() {
        return this.f15652a;
    }

    @Override // tencent.p465o7.AbstractC3960t8
    /* renamed from: d */
    public final boolean mo5685d() {
        return (this.f15655d & 2) == 2;
    }

    @Override // tencent.p465o7.AbstractC3960t8
    /* renamed from: e */
    public final int mo5684e() {
        return (this.f15655d & 1) == 1 ? 1 : 2;
    }
}
