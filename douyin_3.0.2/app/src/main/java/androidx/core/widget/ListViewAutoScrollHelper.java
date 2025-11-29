package androidx.core.widget;

import android.widget.ListView;
import androidx.annotation.NonNull;

/* renamed from: androidx.core.widget.g */
/* loaded from: classes.dex */
public class ListViewAutoScrollHelper extends AutoScrollHelper {

    /* renamed from: l */
    private final ListView f4310l;

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: e */
    public boolean mo34468e(int i) {
        return false;
    }

    public ListViewAutoScrollHelper(@NonNull ListView listView) {
        super(listView);
        this.f4310l = listView;
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: a */
    public void mo34469a(int i, int i2) {
        ListViewCompat.m34466a(this.f4310l, i2);
    }

    @Override // androidx.core.widget.AutoScrollHelper
    /* renamed from: f */
    public boolean mo34467f(int i) {
        ListView listView = this.f4310l;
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
