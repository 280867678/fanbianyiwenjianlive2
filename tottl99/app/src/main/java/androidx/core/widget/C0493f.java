package androidx.core.widget;

import android.widget.ListView;

/* renamed from: androidx.core.widget.f */
/* loaded from: classes.dex */
public class C0493f extends AbstractView$OnTouchListenerC0486a {

    /* renamed from: s */
    private final ListView f2907s;

    public C0493f(ListView listView) {
        super(listView);
        this.f2907s = listView;
    }

    @Override // androidx.core.widget.AbstractView$OnTouchListenerC0486a
    /* renamed from: a */
    public boolean mo2831a(int i) {
        return false;
    }

    @Override // androidx.core.widget.AbstractView$OnTouchListenerC0486a
    /* renamed from: b */
    public boolean mo2832b(int i) {
        ListView listView = this.f2907s;
        int count = listView.getCount();
        if (count == 0) {
            return false;
        }
        int childCount = listView.getChildCount();
        int firstVisiblePosition = listView.getFirstVisiblePosition();
        int i2 = firstVisiblePosition + childCount;
        if (i > 0) {
            if (i2 >= count && listView.getChildAt(childCount - 1).getBottom() <= listView.getHeight()) {
                return false;
            }
        } else if (i >= 0) {
            return false;
        } else {
            if (firstVisiblePosition <= 0 && listView.getChildAt(0).getTop() >= 0) {
                return false;
            }
        }
        return true;
    }

    @Override // androidx.core.widget.AbstractView$OnTouchListenerC0486a
    /* renamed from: j */
    public void mo2834j(int i, int i2) {
        C0494g.m2688b(this.f2907s, i2);
    }
}
