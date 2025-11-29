package tencent.p342k8;

import android.view.View;
import java.util.concurrent.atomic.AtomicInteger;
import tencent.p458o0.ViewCompat;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p682v7.AnimatorSetCompat;

/* renamed from: tencent.k8.o */
/* loaded from: classes.dex */
public final class ViewUtils implements AbstractC2872r {

    /* renamed from: a */
    public final /* synthetic */ boolean f12724a;

    /* renamed from: b */
    public final /* synthetic */ boolean f12725b;

    /* renamed from: c */
    public final /* synthetic */ boolean f12726c;

    /* renamed from: d */
    public final /* synthetic */ AbstractC2872r f12727d;

    public ViewUtils(boolean z, boolean z2, boolean z3, AbstractC2872r rVar) {
        this.f12724a = z;
        this.f12725b = z2;
        this.f12726c = z3;
        this.f12727d = rVar;
    }

    @Override // tencent.p342k8.AbstractC2872r
    /* renamed from: a */
    public WindowInsetsCompat mo7194a(View view, WindowInsetsCompat b0Var, C2873s sVar) {
        if (this.f12724a) {
            sVar.f12733d = b0Var.m6591b() + sVar.f12733d;
        }
        boolean c0 = AnimatorSetCompat.m2349c0(view);
        if (this.f12725b) {
            if (c0) {
                sVar.f12732c = b0Var.m6590c() + sVar.f12732c;
            } else {
                sVar.f12730a = b0Var.m6590c() + sVar.f12730a;
            }
        }
        if (this.f12726c) {
            if (c0) {
                sVar.f12730a = b0Var.m6589d() + sVar.f12730a;
            } else {
                sVar.f12732c = b0Var.m6589d() + sVar.f12732c;
            }
        }
        int i = sVar.f12730a;
        int i2 = sVar.f12731b;
        int i3 = sVar.f12732c;
        int i4 = sVar.f12733d;
        AtomicInteger atomicInteger = ViewCompat.f15283a;
        view.setPaddingRelative(i, i2, i3, i4);
        AbstractC2872r rVar = this.f12727d;
        return rVar != null ? rVar.mo7194a(view, b0Var, sVar) : b0Var;
    }
}
