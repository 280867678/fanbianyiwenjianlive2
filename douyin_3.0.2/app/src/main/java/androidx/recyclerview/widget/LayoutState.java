package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
class LayoutState {

    /* renamed from: a */
    static final String f6732a = "LayoutState";

    /* renamed from: b */
    static final int f6733b = -1;

    /* renamed from: c */
    static final int f6734c = 1;

    /* renamed from: d */
    static final int f6735d = Integer.MIN_VALUE;

    /* renamed from: e */
    static final int f6736e = -1;

    /* renamed from: f */
    static final int f6737f = 1;

    /* renamed from: h */
    int f6739h;

    /* renamed from: i */
    int f6740i;

    /* renamed from: j */
    int f6741j;

    /* renamed from: k */
    int f6742k;

    /* renamed from: n */
    boolean f6745n;

    /* renamed from: o */
    boolean f6746o;

    /* renamed from: g */
    boolean f6738g = true;

    /* renamed from: l */
    int f6743l = 0;

    /* renamed from: m */
    int f6744m = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m32035a(RecyclerView.C0829r rVar) {
        int i = this.f6740i;
        return i >= 0 && i < rVar.m32613i();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m32036a(RecyclerView.C0822m mVar) {
        View c = mVar.m32677c(this.f6740i);
        this.f6740i += this.f6741j;
        return c;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f6739h + ", mCurrentPosition=" + this.f6740i + ", mItemDirection=" + this.f6741j + ", mLayoutDirection=" + this.f6742k + ", mStartLine=" + this.f6743l + ", mEndLine=" + this.f6744m + '}';
    }
}
