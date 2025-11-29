package androidx.recyclerview.widget;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* renamed from: androidx.recyclerview.widget.k */
/* loaded from: classes.dex */
class C0766k {

    /* renamed from: b */
    int f3880b;

    /* renamed from: c */
    int f3881c;

    /* renamed from: d */
    int f3882d;

    /* renamed from: e */
    int f3883e;

    /* renamed from: h */
    boolean f3886h;

    /* renamed from: i */
    boolean f3887i;

    /* renamed from: a */
    boolean f3879a = true;

    /* renamed from: f */
    int f3884f = 0;

    /* renamed from: g */
    int f3885g = 0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: a */
    public boolean m24177a(RecyclerView.C0669a0 c0669a0) {
        int i = this.f3881c;
        return i >= 0 && i < c0669a0.m24610b();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public View m24176b(RecyclerView.C0698v c0698v) {
        View m24525o = c0698v.m24525o(this.f3881c);
        this.f3881c += this.f3882d;
        return m24525o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f3880b + ", mCurrentPosition=" + this.f3881c + ", mItemDirection=" + this.f3882d + ", mLayoutDirection=" + this.f3883e + ", mStartLine=" + this.f3884f + ", mEndLine=" + this.f3885g + '}';
    }
}
