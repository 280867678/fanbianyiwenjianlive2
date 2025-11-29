package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* compiled from: LayoutState.java */
/* loaded from: classes.dex */
class p {
    static final int j = -1;
    static final int k = 1;
    static final int l = Integer.MIN_VALUE;
    static final int m = -1;
    static final int n = 1;

    /* renamed from: b  reason: collision with root package name */
    int f1750b;

    /* renamed from: c  reason: collision with root package name */
    int f1751c;

    /* renamed from: d  reason: collision with root package name */
    int f1752d;
    int e;
    boolean h;
    boolean i;

    /* renamed from: a  reason: collision with root package name */
    boolean f1749a = true;
    int f = 0;
    int g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean a(RecyclerView.x xVar) {
        int i = this.f1751c;
        return i >= 0 && i < xVar.b();
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f1750b + ", mCurrentPosition=" + this.f1751c + ", mItemDirection=" + this.f1752d + ", mLayoutDirection=" + this.e + ", mStartLine=" + this.f + ", mEndLine=" + this.g + '}';
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public View a(RecyclerView.s sVar) {
        View d2 = sVar.d(this.f1751c);
        this.f1751c += this.f1752d;
        return d2;
    }
}
