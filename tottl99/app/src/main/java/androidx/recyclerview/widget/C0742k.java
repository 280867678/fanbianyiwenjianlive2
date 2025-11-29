package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
class C0742k {

    /* renamed from: b */
    int f3829b;

    /* renamed from: c */
    int f3830c;

    /* renamed from: d */
    int f3831d;

    /* renamed from: e */
    int f3832e;

    /* renamed from: h */
    boolean f3835h;

    /* renamed from: i */
    boolean f3836i;

    /* renamed from: a */
    boolean f3828a = true;

    /* renamed from: f */
    int f3833f = 0;

    /* renamed from: g */
    int f3834g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean mo4517a(RecyclerView.C0652a0 c0652a0) {
        int i = this.f3830c;
        return i >= 0 && i < c0652a0.mo4027b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public View mo4518b(RecyclerView.C0681v c0681v) {
        View mo4237o = c0681v.mo4237o(this.f3830c);
        this.f3830c += this.f3831d;
        return mo4237o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3829b + ", mCurrentPosition=" + this.f3830c + ", mItemDirection=" + this.f3831d + ", mLayoutDirection=" + this.f3832e + ", mStartLine=" + this.f3833f + ", mEndLine=" + this.f3834g + '}';
    }
}
