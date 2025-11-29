package android.support.p025v4.widget;

import android.widget.ListView;

/* renamed from: android.support.v4.widget.j */
/* loaded from: classes.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {

    /* renamed from: f */
    private final ListView f2605f;

    @Override // android.support.p025v4.widget.AutoScrollHelper
    /* renamed from: e */
    public boolean mo23475e(int i) {
        return false;
    }

    public ListViewAutoScrollHelper(ListView listView) {
        super(listView);
        this.f2605f = listView;
    }

    @Override // android.support.p025v4.widget.AutoScrollHelper
    /* renamed from: a */
    public void mo23476a(int i, int i2) {
        ListViewCompat.m23473a(this.f2605f, i2);
    }

    @Override // android.support.p025v4.widget.AutoScrollHelper
    /* renamed from: f */
    public boolean mo23474f(int i) {
        ListView listView = this.f2605f;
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
}
