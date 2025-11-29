package tencent.p465o7;

import java.util.NoSuchElementException;

/* compiled from: com.google.android.gms:play-services-measurement-base@@20.1.2 */
/* renamed from: tencent.o7.r6 */
/* loaded from: classes.dex */
public final class C3928r6 extends AbstractC3943s6 {

    /* renamed from: a */
    public int f16044a = 0;

    /* renamed from: b */
    public final int f16045b;

    /* renamed from: c */
    public final /* synthetic */ AbstractC4018x6 f16046c;

    public C3928r6(AbstractC4018x6 x6Var) {
        this.f16046c = x6Var;
        this.f16045b = x6Var.mo5563h();
    }

    @Override // tencent.p465o7.AbstractC3943s6
    /* renamed from: a */
    public final byte mo5727a() {
        int i = this.f16044a;
        if (i < this.f16045b) {
            this.f16044a = i + 1;
            return this.f16046c.mo5564g(i);
        }
        throw new NoSuchElementException();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f16044a < this.f16045b;
    }
}
