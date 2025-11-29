package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
class C0759k {

    /* renamed from: b */
    int f3835b;

    /* renamed from: c */
    int f3836c;

    /* renamed from: d */
    int f3837d;

    /* renamed from: e */
    int f3838e;

    /* renamed from: h */
    boolean f3841h;

    /* renamed from: i */
    boolean f3842i;

    /* renamed from: a */
    boolean f3834a = true;

    /* renamed from: f */
    int f3839f = 0;

    /* renamed from: g */
    int f3840g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m23175a(RecyclerView.C0669a0 c0669a0) {
        int i = this.f3836c;
        return i >= 0 && i < c0669a0.m23576b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public View m23174b(RecyclerView.C0698v c0698v) {
        View m23491o = c0698v.m23491o(this.f3836c);
        this.f3836c += this.f3837d;
        return m23491o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3835b + ", mCurrentPosition=" + this.f3836c + ", mItemDirection=" + this.f3837d + ", mLayoutDirection=" + this.f3838e + ", mStartLine=" + this.f3839f + ", mEndLine=" + this.f3840g + '}';
    }
}
