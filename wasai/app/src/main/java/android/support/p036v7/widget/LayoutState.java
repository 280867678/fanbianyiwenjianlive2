package android.support.p036v7.widget;

import android.support.p036v7.widget.RecyclerView;
import android.view.View;

/* renamed from: android.support.v7.widget.ar */
/* loaded from: classes.dex */
class LayoutState {

    /* renamed from: b */
    int f3933b;

    /* renamed from: c */
    int f3934c;

    /* renamed from: d */
    int f3935d;

    /* renamed from: e */
    int f3936e;

    /* renamed from: h */
    boolean f3939h;

    /* renamed from: i */
    boolean f3940i;

    /* renamed from: a */
    boolean f3932a = true;

    /* renamed from: f */
    int f3937f = 0;

    /* renamed from: g */
    int f3938g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m22242a(RecyclerView.C0678u uVar) {
        int i = this.f3934c;
        return i >= 0 && i < uVar.m22652e();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m22243a(RecyclerView.C0670p pVar) {
        View c = pVar.m22703c(this.f3934c);
        this.f3934c += this.f3935d;
        return c;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3933b + ", mCurrentPosition=" + this.f3934c + ", mItemDirection=" + this.f3935d + ", mLayoutDirection=" + this.f3936e + ", mStartLine=" + this.f3937f + ", mEndLine=" + this.f3938g + '}';
    }
}
