package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.p */
/* loaded from: classes.dex */
class LayoutState {

    /* renamed from: a */
    static final int f8021a = -1;

    /* renamed from: b */
    static final int f8022b = 1;

    /* renamed from: c */
    static final int f8023c = Integer.MIN_VALUE;

    /* renamed from: d */
    static final int f8024d = -1;

    /* renamed from: e */
    static final int f8025e = 1;

    /* renamed from: g */
    int f8027g;

    /* renamed from: h */
    int f8028h;

    /* renamed from: i */
    int f8029i;

    /* renamed from: j */
    int f8030j;

    /* renamed from: m */
    boolean f8033m;

    /* renamed from: n */
    boolean f8034n;

    /* renamed from: f */
    boolean f8026f = true;

    /* renamed from: k */
    int f8031k = 0;

    /* renamed from: l */
    int f8032l = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m36103a(RecyclerView.C0956q qVar) {
        int i = this.f8028h;
        return i >= 0 && i < qVar.m36629h();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public View m36104a(RecyclerView.C0949l lVar) {
        View c = lVar.m36673c(this.f8028h);
        this.f8028h += this.f8029i;
        return c;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f8027g + ", mCurrentPosition=" + this.f8028h + ", mItemDirection=" + this.f8029i + ", mLayoutDirection=" + this.f8030j + ", mStartLine=" + this.f8031k + ", mEndLine=" + this.f8032l + '}';
    }
}
