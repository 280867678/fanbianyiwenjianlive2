package tencent.p180f1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: OrientationHelper.java */
/* renamed from: tencent.f1.o */
/* loaded from: classes.dex */
public final class C1818o extends AbstractC1819p {
    public C1818o(RecyclerView.AbstractC0169o oVar) {
        super(oVar, null);
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: b */
    public int mo8788b(View view) {
        return this.f8719a.getDecoratedBottom(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0174p) view.getLayoutParams())).bottomMargin;
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: c */
    public int mo8787c(View view) {
        RecyclerView.C0174p pVar = (RecyclerView.C0174p) view.getLayoutParams();
        return this.f8719a.getDecoratedMeasuredHeight(view) + ((ViewGroup.MarginLayoutParams) pVar).topMargin + ((ViewGroup.MarginLayoutParams) pVar).bottomMargin;
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: d */
    public int mo8786d(View view) {
        RecyclerView.C0174p pVar = (RecyclerView.C0174p) view.getLayoutParams();
        return this.f8719a.getDecoratedMeasuredWidth(view) + ((ViewGroup.MarginLayoutParams) pVar).leftMargin + ((ViewGroup.MarginLayoutParams) pVar).rightMargin;
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: e */
    public int mo8785e(View view) {
        return this.f8719a.getDecoratedTop(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C0174p) view.getLayoutParams())).topMargin;
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: f */
    public int mo8784f() {
        return this.f8719a.getHeight();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: g */
    public int mo8783g() {
        return this.f8719a.getHeight() - this.f8719a.getPaddingBottom();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: h */
    public int mo8782h() {
        return this.f8719a.getPaddingBottom();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: i */
    public int mo8781i() {
        return this.f8719a.getHeightMode();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: j */
    public int mo8780j() {
        return this.f8719a.getWidthMode();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: k */
    public int mo8779k() {
        return this.f8719a.getPaddingTop();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: l */
    public int mo8778l() {
        return (this.f8719a.getHeight() - this.f8719a.getPaddingTop()) - this.f8719a.getPaddingBottom();
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: n */
    public int mo8776n(View view) {
        this.f8719a.getTransformedBoundingBox(view, true, this.f8721c);
        return this.f8721c.bottom;
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: o */
    public int mo8775o(View view) {
        this.f8719a.getTransformedBoundingBox(view, true, this.f8721c);
        return this.f8721c.top;
    }

    @Override // tencent.p180f1.AbstractC1819p
    /* renamed from: p */
    public void mo8774p(int i) {
        this.f8719a.offsetChildrenVertical(i);
    }
}
