package tencent.p028a8;

import android.view.View;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import tencent.p342k8.AbstractC2872r;
import tencent.p342k8.C2873s;
import tencent.p458o0.WindowInsetsCompat;
import tencent.p682v7.AnimatorSetCompat;

/* compiled from: BottomSheetBehavior.java */
/* renamed from: tencent.a8.b */
/* loaded from: classes.dex */
public class C0856b implements AbstractC2872r {

    /* renamed from: a */
    public final /* synthetic */ boolean f5420a;
    public final /* synthetic */ BottomSheetBehavior this$0;

    public C0856b(BottomSheetBehavior bottomSheetBehavior, boolean z) {
        this.this$0 = bottomSheetBehavior;
        this.f5420a = z;
    }

    @Override // tencent.p342k8.AbstractC2872r
    /* renamed from: a */
    public WindowInsetsCompat mo7194a(View view, WindowInsetsCompat b0Var, C2873s sVar) {
        this.this$0.f2088r = b0Var.m6588e();
        boolean c0 = AnimatorSetCompat.m2349c0(view);
        int paddingBottom = view.getPaddingBottom();
        int paddingLeft = view.getPaddingLeft();
        int paddingRight = view.getPaddingRight();
        BottomSheetBehavior bottomSheetBehavior = this.this$0;
        if (bottomSheetBehavior.f2083m) {
            bottomSheetBehavior.f2087q = b0Var.m6591b();
            paddingBottom = sVar.f12733d + this.this$0.f2087q;
        }
        if (this.this$0.f2084n) {
            paddingLeft = (c0 ? sVar.f12732c : sVar.f12730a) + b0Var.m6590c();
        }
        if (this.this$0.f2085o) {
            paddingRight = b0Var.m6589d() + (c0 ? sVar.f12730a : sVar.f12732c);
        }
        view.setPadding(paddingLeft, view.getPaddingTop(), paddingRight, paddingBottom);
        if (this.f5420a) {
            this.this$0.f2081k = b0Var.f15234a.mo6573f().f10033d;
        }
        BottomSheetBehavior bottomSheetBehavior2 = this.this$0;
        if (bottomSheetBehavior2.f2083m || this.f5420a) {
            bottomSheetBehavior2.m11830V(false);
        }
        return b0Var;
    }
}
