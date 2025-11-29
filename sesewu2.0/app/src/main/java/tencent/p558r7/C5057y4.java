package tencent.p558r7;

import java.util.List;

/* compiled from: com.google.android.gms:play-services-measurement@@20.1.2 */
/* renamed from: tencent.r7.y4 */
/* loaded from: classes.dex */
public final class C5057y4 {

    /* renamed from: a */
    public final /* synthetic */ C4769a5 f19549a;

    public C5057y4(C4769a5 a5Var) {
        this.f19549a = a5Var;
    }

    /* renamed from: a */
    public final void m3904a(int i, String str, List list, boolean z, boolean z2) {
        C5044x3 x3Var;
        int i2 = i - 1;
        if (i2 == 0) {
            x3Var = this.f19549a.f18755a.mo4174d().f19585m;
        } else if (i2 != 1) {
            if (i2 == 3) {
                x3Var = this.f19549a.f18755a.mo4174d().f19586n;
            } else if (i2 != 4) {
                x3Var = this.f19549a.f18755a.mo4174d().f19584l;
            } else if (z) {
                x3Var = this.f19549a.f18755a.mo4174d().f19582j;
            } else if (!z2) {
                x3Var = this.f19549a.f18755a.mo4174d().f19583k;
            } else {
                x3Var = this.f19549a.f18755a.mo4174d().f19581i;
            }
        } else if (z) {
            x3Var = this.f19549a.f18755a.mo4174d().f19579g;
        } else if (!z2) {
            x3Var = this.f19549a.f18755a.mo4174d().f19580h;
        } else {
            x3Var = this.f19549a.f18755a.mo4174d().f19578f;
        }
        int size = list.size();
        if (size == 1) {
            x3Var.m3908b(str, list.get(0));
        } else if (size == 2) {
            x3Var.m3907c(str, list.get(0), list.get(1));
        } else if (size != 3) {
            x3Var.m3909a(str);
        } else {
            x3Var.m3906d(str, list.get(0), list.get(1), list.get(2));
        }
    }
}
