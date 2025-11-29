package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes.dex */
public class LayoutState {

    /* renamed from: b */
    public int f5175b;

    /* renamed from: c */
    public int f5176c;

    /* renamed from: d */
    public int f5177d;

    /* renamed from: e */
    public int f5178e;

    /* renamed from: h */
    public boolean f5181h;

    /* renamed from: i */
    public boolean f5182i;

    /* renamed from: a */
    public boolean f5174a = true;

    /* renamed from: f */
    public int f5179f = 0;

    /* renamed from: g */
    public int f5180g = 0;

    /* renamed from: a */
    public boolean m37724a(RecyclerView.State state) {
        int i = this.f5176c;
        return i >= 0 && i < state.m37206a();
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f5175b + ", mCurrentPosition=" + this.f5176c + ", mItemDirection=" + this.f5177d + ", mLayoutDirection=" + this.f5178e + ", mStartLine=" + this.f5179f + ", mEndLine=" + this.f5180g + '}';
    }

    /* renamed from: a */
    public View m37725a(RecyclerView.Recycler recycler) {
        View d = recycler.m37246d(this.f5176c);
        this.f5176c += this.f5177d;
        return d;
    }
}
